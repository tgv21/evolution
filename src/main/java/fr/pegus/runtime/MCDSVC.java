package fr.pegus.runtime;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.Socket;

import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scheduler.BukkitRunnable;

import fr.pegus.database.DatabaseException;
import fr.pegus.database.player.PlayerEntity;
import fr.pegus.database.player.services.GetPlayer;

public class MCDSVC extends BukkitRunnable{

    private final JavaPlugin plugin;
    private final int port;
    private boolean connected;
    private Socket socket;

    public MCDSVC(JavaPlugin plugin, int port){
        this.plugin = plugin;
        this.port = port;
        this.connected = false;
        this.socket = null;
    }

    private boolean establishConnection(){
        try{
            this.socket = new Socket("127.0.0.1", this.port);
            this.plugin.getLogger().info("Connected to MC-DS-VC programm");
        } catch (Exception e){
            return false;
        }
        return true;
    }

    private void send() throws IOException{

        StringBuilder sb = new StringBuilder();
        sb.append("UPDATE_POSITIONS ");

        for(Player player : this.plugin.getServer().getOnlinePlayers()){
            try{
                PlayerEntity entity = GetPlayer.getFromUuid(player.getUniqueId());
                if(entity != null){
                    sb.append(entity.getDiscordId());
                    sb.append(" ");
                    sb.append(player.getWorld().getName());
                    sb.append(" ");
                    sb.append(player.getX());
                    sb.append(" ");
                    sb.append(player.getY());
                    sb.append(" ");
                    sb.append(player.getZ());
                    sb.append(";");
                }
            }catch(DatabaseException e){
                this.plugin.getLogger().warning("Player " + player.getName() + " is not registered in the database");
            }
        }

        sb.deleteCharAt(sb.length() - 1);
        String cmd = sb.toString();
        PrintWriter out = new PrintWriter(this.socket.getOutputStream(), true);
        out.println(cmd);

        if(out.checkError()){
            this.connected = false;
            this.socket = null;
        }
    }
    
    @Override
    public void run(){
        
        if(!this.connected){
            this.connected = establishConnection();
            return;
        }

        try {
            this.send();
        } catch (IOException e) {
            this.connected = false;
            this.socket = null;
        }
    }
}
