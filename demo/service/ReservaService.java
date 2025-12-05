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
            System.err.println("Booking not found!");
            return null;
        }else{
            return ReservaRepository.findById(); 
        }
        
    }
    // Find all the bookings with the same name
    public List<Reserva> getbyDate(String date){
        return ReservaRepository.findByDate(date);
    }
    // Find by the building they are on
    public List<Reserva> getbyBuilding(String building){
        return ReservaRepository.findByBuilding(building);
    }

    // Adding a new booking
    public Reserva create(Reserva booking) {
        return ReservaRepository.save(booking);
    }

    // Total update of a booking(PUT)
    public Reserva update(Long id, Reserva newData) {
        Reserva booking= getById(id);

        booking.setDate(newData.getDate());
        booking.setStartHour(newData.getStartHour());
        booking.setEndHour(newData.getEndHour());
        booking.setBuilding(newData.getBuilding());
        booking.setWindowOrientation(newData.getWindowOrientation());


        return ReservaRepository.save(booking);
    }

    //Partial update of a booking(PATCH)
    // Actualizar parcial (PATCH)
    public Reserva patch(Long id, Map<String, Object> changes) {
        Reserva booking= getById(id);

        if (cambios.containsKey("name")) {
            booking.setName((String) cambios.get("name"));
        }
        if (changes.containsKey("capacity")) {
            booking.setCapacity((String) changes.get("capacity"));
        }
        if (changes.containsKey("building")) {
            booking.setBuilding((String) changes.get("building"));
        }
        if (changes.containsKey("windowOrientation")) {
            booking.setWindowOrientation((String) changes.get("windowOrientation"));
        }

        

        return ReservaRepository.save(booking);
    }


    

}
