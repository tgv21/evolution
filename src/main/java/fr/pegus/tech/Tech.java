package fr.pegus.tech;

import java.util.List;

import org.bukkit.Material;

import fr.pegus.tech.requisite.Requisite;
import fr.pegus.tech.restriction.Restriction;

public class Tech {

    private String name;
    private String displayName;
    private String description;
    private String material;
    private int researchTime;

    private List<Requisite> requisites;
    private List<Restriction> restrictions;
    private List<Reward> rewards;


    public String getName() {
        return name;
    }

    public String getDisplayName(){
        return displayName;
    }

    public String getDescription(){
        return description;
    }

    public Material getMaterial(){
        try{
            return Material.valueOf(material);
        }catch(IllegalArgumentException e){
            System.err.println("WARNING: Tech " + name + " has an invalid material name and took dirt by default");
            return Material.DIRT;
        }
    }

    public int getResearchTime() {
        return researchTime;
    }

    public List<Requisite> getRequisites() {
        return requisites;
    }

    public List<Restriction> getRestrictions(){
        return restrictions;
    }

    public List<Reward> getRewards() {
        return rewards;
    }
}