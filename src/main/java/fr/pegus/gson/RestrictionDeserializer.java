package fr.pegus.gson;

import java.lang.reflect.Type;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;

import fr.pegus.tech.restriction.BlockRestriction;
import fr.pegus.tech.restriction.Restriction;

public class RestrictionDeserializer implements JsonDeserializer<Restriction> {

    @Override
    public Restriction deserialize(
            JsonElement json,
            Type type,
            JsonDeserializationContext context
    ) throws JsonParseException {

        JsonObject obj = json.getAsJsonObject();

        String restrictionType = obj.get("type").getAsString();

        return switch (restrictionType) {

            case "block" ->
                context.deserialize(obj, BlockRestriction.class);

            default ->
                throw new JsonParseException(
                    "Unknown restriction type: " + restrictionType
                );
        };
    }
}