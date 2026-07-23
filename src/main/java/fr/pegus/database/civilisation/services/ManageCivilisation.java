package fr.pegus.database.civilisation.services;

import java.sql.SQLException;

import fr.pegus.database.Database;
import fr.pegus.database.DatabaseException;
import fr.pegus.database.civilisation.CivilisationEntity;
import fr.pegus.database.civilisation.CivilisationRepository;

public class ManageCivilisation {
    
    public static CivilisationEntity createCivilisation(String name){
        
        CivilisationRepository repo = new CivilisationRepository(Database.getInstance().getConnection());
        
        try {
            if(repo.existsByName(name)){
                throw new DatabaseException("A civilisation with this name already exists");
            }
        } catch (SQLException e) {
            throw new DatabaseException("Internal error");
        }

        try {
            repo.create(name);
        } catch (SQLException e) {
            throw new DatabaseException("Internal error");
        }

        CivilisationEntity entity;
        try{
            entity = repo.findByName(name).get();
        } catch (SQLException e){
            throw new DatabaseException("Internal error");
        }

        return entity;
    }

    public static void deleteCivilisation(CivilisationEntity entity){

        CivilisationRepository repo = new CivilisationRepository(Database.getInstance().getConnection());
        
        try {
            if(!repo.existsByName(entity.getName())){
                throw new DatabaseException("No civilisation with this name exists");
            }
        } catch (SQLException e) {
            throw new DatabaseException("Internal error");
        }

        try {
            repo.deleteFromId(entity.getId());;
        } catch (SQLException e) {
            throw new DatabaseException("Internal error");
        }
    }
}
