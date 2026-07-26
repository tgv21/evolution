package fr.pegus.tech.requisite;

import fr.pegus.database.civilisationtech.services.GetCivTech;

public class TechRequisite extends Requisite{

    private String techName;

    public String getTechName(){
        return techName;
    }

    @Override
    public boolean isMet(int civilisationId) {
        return GetCivTech.hasUnlocked(civilisationId, this.techName + ".json");
    }
}