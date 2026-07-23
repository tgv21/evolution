package fr.pegus.database.civilisation.services;

import java.sql.SQLException;
import java.util.List;

import fr.pegus.database.Database;
import fr.pegus.database.DatabaseException;
import fr.pegus.database.civilisation.CivilisationEntity;
import fr.pegus.database.civilisation.CivilisationRepository;

public class GetCivilisation {

    public static CivilisationEntity getById(int id){
        CivilisationRepository repo = new CivilisationRepository(Database.getInstance().getConnection());
        CivilisationEntity entity;

        try{
            if(!repo.existsById(id)){
                throw new DatabaseException("There is no civilisation with this id");
            }
        } catch(SQLException e){
            throw new DatabaseException("Internal error");
        }

        try{
            entity = repo.findById(id).get();
        } catch(SQLException e){
            throw new DatabaseException("Internal error");
        }

        return entity;
    }

    public static CivilisationEntity getByName(String name){
        CivilisationRepository repo = new CivilisationRepository(Database.getInstance().getConnection());
        CivilisationEntity entity;

        try{
            if(!repo.existsByName(name)){
                throw new DatabaseException("There is no civilisation with this name");
            }
        } catch(SQLException e){
            throw new DatabaseException("Internal error");
        }

        try{
            entity = repo.findByName(name).get();
        } catch(SQLException e){
            throw new DatabaseException("Internal error");
        }

        return entity;
    }
    
    public static List<CivilisationEntity> listCivilisations(){
        
        CivilisationRepository repo = new CivilisationRepository(Database.getInstance().getConnection());
        List<CivilisationEntity> list;

        try{
            list = repo.findAll();
        } catch (SQLException e){
            throw new DatabaseException("Internal error");
        }

        return list;
    }
}
