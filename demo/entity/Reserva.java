package com.example.demo.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.io.Serializable;
import com.example.demo.entity.Aula;

@Entity
public class Reserva {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private LocalDate date;
    private LocalTime startHour;
    private LocalTime endHour;
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "id_aula", referencedColumnName = "id")
    private Aula classroom;
    private long classroomId; // I have added this because of the attribute mentioned below, buut Idk if its necessary, when we already have the Aula object.

    // añadir mínimo 3 atributos (ejemplo: fecha, horaInicio, horaFin, aulaId)
    // TODO: constructor con parámetros


    public Reserva(long id, LocalDate date, LocalTime startHour, LocalTime endHour, Aula classroom){
        this.id = id;
        this.date = date;
        this.startHour = startHour; 
        this.endHour = endHour;
        this.clasroom = classroom;
        this.classroomId = this.classroom.getId(); // This way the id is easily accessile? Idk, this is pobably not necessary, and we simply use the Aula object on its own.
    }
    public Reserva(){
    }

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

    public Aula setClassroom(){
        return this.classroom;
    }
    public void setClassroom(Aula classroom){
        this.classroom = classroom;
    }

    public long getClassroomId(){
        return this.classroomId;
    }
    public void setClassroomId(long id){
        this.classroom.setId(id);
        this.classroomId = this.classroom.getId();
    }

}
