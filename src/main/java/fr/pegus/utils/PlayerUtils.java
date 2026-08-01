package fr.pegus.utils;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.UUID;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public class PlayerUtils {

    public static OfflinePlayer getUUIDFromUserName(String username) {
        try {
            // Connect to the Mojang API at the Player's page
            URL url = new URL("https://api.mojang.com/users/profiles/minecraft/" + username);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");

            int responseCode = connection.getResponseCode();
            // Check if the response is 200 (OK)
            if (responseCode == HttpURLConnection.HTTP_OK) {

                // Read the response
                BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()));
                StringBuilder response = new StringBuilder();
                String line;

                while ((line = in.readLine()) != null)
                    response.append(line);
                in.close();

                String json = response.toString();

                // Retrieve the brut UUID
                int idIndex = json.indexOf("\"id\" : \"");
                if (idIndex == -1)
                    return null;

                int start = idIndex + 8;
                int end = json.indexOf("\"", start);
                if (end == -1)
                    return null;

                String rawUUID = json.substring(start, end);

                // Format the UUID (xxxxxxxx-xxxx-xxxx-xxxx-xxxxxxxxxxxx)
                String formattedUUID = rawUUID.replaceFirst(
                    "(\\w{8})(\\w{4})(\\w{4})(\\w{4})(\\w{12})", 
                    "$1-$2-$3-$4-$5"
                );

                return Bukkit.getOfflinePlayer(UUID.fromString(formattedUUID));

            } else if (responseCode == HttpURLConnection.HTTP_NO_CONTENT) {
                System.out.println("Joueur non trouvé.");
                return null;
            } else {
                System.out.println("Erreur HTTP: " + responseCode);
                return null;
            }
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static void drop(Player player) {

        Location location = player.getLocation();

        for (ItemStack item : player.getInventory().getContents()) {
            if (item != null && !item.getType().isAir()) {
                player.getWorld().dropItemNaturally(location, item);
            }
        }

        for (ItemStack item : player.getInventory().getArmorContents()) {
            if (item != null && !item.getType().isAir()) {
                player.getWorld().dropItemNaturally(location, item);
            }
        }

        ItemStack offHand = player.getInventory().getItemInOffHand();
        if (offHand != null && !offHand.getType().isAir()) {
            player.getWorld().dropItemNaturally(location, offHand);
        }

        player.getInventory().clear();
        player.getInventory().setArmorContents(null);
        player.getInventory().setItemInOffHand(null);
    }
}