package com.example.demo.entity;

import jakarta.persistence.*;
import java.io.Serializable;

// This class is an entity, and it represents a table from our database.
// And the next annotation is used to indicate that:
@Entity // Annotation from jakarta.persistance
public class Aula {

    //The following anotations are used so SpringBoot understands that the next attribute is an ID, and it treats it like one.
   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String name;
    private int capacity;
    private String building;
    private String windowOrientation;

    // añadir mínimo 3 atributos (ejemplo: nombre, capacidad, edificio)

    // We need at least 2 constructors:
    // A normal one:
    public Aula(long id, String name, int capacity, String building, String windowOrientation){
        this.id = id;
        this.name = name;
        this.capacity = capacity;
        this.building = building;
        this.windowOrientation = windowOrientation;
    }
    // And a constructor by defect, that we need to make the class serializable
    public Aula(){
    }
    // We need GETTERS & SETTERS
    public long getId(){
        return this.id;
    }
    public vopid setId(long id){
        this.id = id;
    }

    public String getName(){
        return this.name;
    }
    public void setName(String newName){
        this.name = newName;
    }

    public int getCapacity(){
        return this.capacity;
    }
    public void setCapacity(int capacity){
        this.capacity = capacity;
    }

    public String getBuilding(){
        return this.building;
    }
    public void setBuilding(String building){
        this.building = building;
    }

    public String getWindowOrientation(){
        return this.windowOrientation;
    }
    public void setWindowOrientation(String windowOrientation){
        this.windowOrientation = windowOrientation;
    }

    // A toString Would be nice, but not sure if its necessary, so I'll leave it for later if I have time
  
}
