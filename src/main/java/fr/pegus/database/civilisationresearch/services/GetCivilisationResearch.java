package fr.pegus.database.civilisationresearch.services;

import java.sql.SQLException;
import java.util.List;

import fr.pegus.database.Database;
import fr.pegus.database.DatabaseException;
import fr.pegus.database.civilisationresearch.CivilisationResearchEntity;
import fr.pegus.database.civilisationresearch.CivilisationResearchRepository;

public class GetCivilisationResearch {

    private static final CivilisationResearchRepository repo =
        new CivilisationResearchRepository(
            Database.getInstance().getConnection()
        );

    public static CivilisationResearchEntity getByCivilisation(int civilisationId) {

        try {
            return repo.findByCivilisation(civilisationId);
        } catch (SQLException e) {
            throw new DatabaseException("Internal error");
        }
    }

    public static List<CivilisationResearchEntity> getAll() {

        try {
            return repo.findAll();
        } catch (SQLException e) {
            throw new DatabaseException("Internal error");
        }
    }

    public static boolean exists(int civilisationId) {

        try {
            return repo.existsByCivilisation(civilisationId);
        } catch (SQLException e) {
            throw new DatabaseException("Internal error");
        }
    }
}