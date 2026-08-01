package fr.pegus.database.civilisationresearch.services;

import java.sql.SQLException;

import fr.pegus.database.Database;
import fr.pegus.database.DatabaseException;
import fr.pegus.database.civilisation.CivilisationRepository;
import fr.pegus.database.civilisationresearch.CivilisationResearchEntity;
import fr.pegus.database.civilisationresearch.CivilisationResearchRepository;

public class ManageCivilisationResearch {

    private static final CivilisationResearchRepository repo =
        new CivilisationResearchRepository(
            Database.getInstance().getConnection()
        );

    private static final CivilisationRepository civRepo =
        new CivilisationRepository(
            Database.getInstance().getConnection()
        );

    public static void startResearch(
            int civilisationId,
            String techPath,
            int remainingMinutes
    ) {

        try {

            if (repo.existsByCivilisation(civilisationId)) {
                if(repo.findByCivilisation(civilisationId).getTechPath().equals(techPath)){
                    throw new DatabaseException("This tech is already in research");
                }
                repo.delete(civilisationId);
            }

            repo.create(
                civilisationId,
                techPath,
                remainingMinutes
            );

        } catch (SQLException e) {
            throw new DatabaseException("Internal error");
        }
    }

    public static void decrement(CivilisationResearchEntity entity) {

        try {

            if(!civRepo.existsById(entity.getCivilisationId())){
                throw new DatabaseException("There is no civilisation with this id");
            }
            
            repo.decrementRemainingMinutes(
                entity.getCivilisationId()
            );

            entity.setRemainingMinutes(
                entity.getRemainingMinutes() - 1
            );

        } catch (SQLException e) {
            throw new DatabaseException("Internal error");
        }
    }

    public static void finish(CivilisationResearchEntity entity) {

        try {

            repo.delete(
                entity.getCivilisationId()
            );

        } catch (SQLException e) {
            throw new DatabaseException("Internal error");
        }
    }
}