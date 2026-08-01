package fr.pegus.gson;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import fr.pegus.tech.requisite.Requisite;
import fr.pegus.tech.restriction.Restriction;

public class GsonManager {

    public static final Gson INSTANCE = new GsonBuilder()
        .registerTypeAdapter(
            Requisite.class,
            new RequisiteDeserializer()
        )
        .registerTypeAdapter(
            Restriction.class,
            new RestrictionDeserializer())
        .create();
}