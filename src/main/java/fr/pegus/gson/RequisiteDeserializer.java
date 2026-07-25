package fr.pegus.gson;

import java.lang.reflect.Type;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;

import fr.pegus.tech.requisite.Requisite;
import fr.pegus.tech.requisite.TechRequisite;

public class RequisiteDeserializer implements JsonDeserializer<Requisite> {


    @Override
    public Requisite deserialize(
            JsonElement json,
            Type type,
            JsonDeserializationContext context
    ) throws JsonParseException {


        JsonObject obj = json.getAsJsonObject();

        String requisiteType = obj.get("type").getAsString();


        return switch (requisiteType) {

            case "tech" ->
                context.deserialize(obj, TechRequisite.class);

            default ->
                throw new JsonParseException(
                    "Unknown requisite type: " + requisiteType
                );
        };
    }
}