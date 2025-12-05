package com.example.demo.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.io.Serializable;

@Entity
public class Reserva {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDate date;
    private LocalTime startHour;
    private LocalTime endHour;
    private int classroomId;

    // añadir mínimo 3 atributos (ejemplo: fecha, horaInicio, horaFin, aulaId)
    // TODO: constructor con parámetros


    public long getId(){
        return this.id;
    }
    public void setId(long id){
        this.id = id;
    }

    public LocalDate getDate(){
        return this.date;
    }
    public void setDate(String date){
        this.date = LocalDate.parse(date); // I prefer to parse a string, because I believe that its easier to change the date like this. 
                                            // However, there should be controls to make sure the string has the right format.
    }

    public LocalTime getStartHour(){
        return this.startHour;
    }
    public void setStartHour(String startHour){
        this.startHour = LocalTime.parse(startHour); 
    }

    public LocalTime getEndHour(){
        return this.endHour;
    }
    public void setEndHour(String endtHour){
        this.endHour = LocalTime.parse(endHour); 
    }


    public long getClassroomId(){
        return this.classroomId;
    }
    public void setClassroomId(long id){
        this.classroomId = id;
    }

}
