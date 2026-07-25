package fr.pegus.database.civilisation.services;

import java.sql.SQLException;

import fr.pegus.database.Database;
import fr.pegus.database.DatabaseException;
import fr.pegus.database.civilisation.CivilisationEntity;
import fr.pegus.database.civilisation.CivilisationRepository;
import fr.pegus.database.civilisationtech.services.ManageCivTech;

public class ManageCivilisation {
    
    public static CivilisationEntity createCivilisation(String name){
        
        CivilisationRepository civRepo = new CivilisationRepository(Database.getInstance().getConnection());
        CivilisationEntity entity;
        try {
            if(civRepo.existsByName(name)){
                throw new DatabaseException("A civilisation with this name already exists");
            }
            civRepo.create(name);
            entity = civRepo.findByName(name).get();
            ManageCivTech.createCivTechs(entity);
        } catch (SQLException e) {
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
