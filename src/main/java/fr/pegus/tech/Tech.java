package fr.pegus.tech;

import java.util.List;

public class Tech {

    private String name;
    private String displayName;
    private String description;
    private int researchTime;

    private List<String> parents;
    private List<Requisite> requisites;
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

    public int getResearchTime() {
        return researchTime;
    }

    public List<String> getParents() {
        return parents;
    }

    public List<Requisite> getRequisites() {
        return requisites;
    }

    public List<Reward> getRewards() {
        return rewards;
    }
}