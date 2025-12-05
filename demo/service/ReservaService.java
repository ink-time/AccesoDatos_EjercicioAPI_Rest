package com.example.demo.service;

import java.util.List;
import com.example.demo.entity.Reserva; // We need this import to use Reserva objects
@Service
public interface ReservaService {
private final ReservaRepository ReservaRepository;

// Recoger todas las reservas.
// recoger una reserva.
// Guardar una reserva --Se debe validar horas
// Cambiar una reserva.
// Borrar una reserva.
public ReservaService(ReservaRepository ReservaRepository) {
        this.ReservaRepository = ReservaRepository;
}

    public List<Reserva> getAll(){
        return ReservaRepository.findAll();
    }
    

    public Reserva getById(long id){
        if(ReservaRepository.findById() == null){
            System.err.println("bookingnot found!");
        }else{
            return ReservaRepository.findById(); 
        }
        
    }
    // Find all the classrooms with the same name
    public List<Reserva> getbyName(String name){
        return ReservaRepository.findByName(name);
    }
    // Find by the building they are on
    public List<Reserva> getbyBuilding(String building){
        return ReservaRepository.findByBuilding(building);
    }

    // Adding a new Classroom
    public Reserva create(Reserva classroom) {
        return ReservaRepository.save(classroom);
    }

    // Total update of a booking(PUT)
    public Reserva update(Long id, Reserva newData) {
        Reserva booking= getById(id);

        classroom.setName(newData.getName());
        classroom.setCapacity(newData.getCapacity());
        classroom.setBuilding(newData.getBuilding());
        classroom.setWindowOrientation(newData.getWindowOrientation());


        return ReservaRepository.save(classroom);
    }

    //Partial update of a booking(PATCH)
    // Actualizar parcial (PATCH)
    public Reserva patch(Long id, Map<String, Object> changes) {
        Reserva booking= getById(id);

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

        

        return ReservaRepository.save(classroom);
    }


    

}
