package com.example.demo.service;

import java.util.List;
import com.example.demo.entity.Aula; // We need this import to use Aula objects

@Service
public interface AulaService {
private final AulaRepository aulaRepository;

// Recoger todas las reservas.
// recoger una reserva.
// Guardar una reserva --Se debe validar horas
// Cambiar una reserva.
// Borrar una reserva.
public AulaService(AulaRepository aulaRepository) {
        this.aulaRepository = aulaRepository;
}

    public List<Aula> getAll(){
        return aulaRepository.findAll();
    }
    

    public Aula getById(long id){
        if(aulaRepository.findById() == null){
            System.err.println("Classroom not found!");
            return null;
        }else{
            return aulaRepository.findById(); 
        }
        
    }
    // Find all the classrooms with the same name
    public List<Aula> getbyName(String name){
        return aulaRepository.findByName(name);
    }
    // Find by the building they are on
    public List<Aula> getbyBuilding(String building){
        return aulaRepository.findByBuilding(building);
    }

    // Adding a new Classroom
    public Aula create(Aula classroom) {
        return aulaRepository.save(classroom);
    }

    // Total update of a classroom (PUT)
    public Aula update(Long id, Aula newData) {
        Aula classroom = getById(id);

        classroom.setName(newData.getName());
        classroom.setCapacity(newData.getCapacity());
        classroom.setBuilding(newData.getBuilding());
        classroom.setWindowOrientation(newData.getWindowOrientation());


        return aulaRepository.save(classroom);
    }

    //Partial update of a classroom (PATCH)
    // Actualizar parcial (PATCH)
    public Aula patch(Long id, Map<String, Object> changes) {
        Aula classroom = getById(id);

        if (cambios.containsKey("name")) {
            classroom.setName((String) cambios.get("name"));
        }
        if (changes.containsKey("capacity")) {
            classroom.setCapacity((String) changes.get("capacity"));
        }
        if (changes.containsKey("building")) {
            classroom.setBuilding((String) changes.get("building"));
        }
        if (changes.containsKey("windowOrientation")) {
            classroom.setWindowOrientation((String) changes.get("windowOrientation"));
        }

        

        return aulaRepository.save(classroom);
    }


    

}
