package com.example.demo.controller;
import org.springframework.web.bind.annotation.*;
import com.example.demo.entity.Aula; // We need this import to use Aula type objects
import java.util.List;

@RestController
@RequestMapping("/aula")
public class AulaController {

    private final AulaService aulaService;

    public AulaController(AulaService aulaService) {
        this.aulaService = aulaService;
    }

  // Devolver todas las aulas
  // Devolver un aula 
  // añadir aula -- no se debe repetir
  // modificar aula
  // borrar aula
  @GetMapping
    public List<Aula> getAll() {
        return aulaService.getAll();
    }
    // We get a classroom by an id
    @GetMapping("/{id}")
    public Aula getById(@PathVariable long id) {
       return aulaService.getById(id);
       
    }

    public Aula getByName(@PathVariable String name) {
       return aulaService.getByName(name);
       
    }

    public Aula getByBuilding(@PathVariable String building) {
       return aulaService.getByBuilding(building);
       
    }


    @PostMapping 
    public Aula addAula(RequestBody Aula classroom){
      if(getById(classroom.getId())==null){
        return aulaService.create(classroom);
      }else{
        System.err.println("This classroom already exists!");
        return null;
      }
      
    }
  
    @PutMapping("/{id}")
    public Aula update(@PathVariable long id, @RequestBody Aula classroom) {
        return aulaService.update(id, classroom);
    }
    // This would update, but only when passing as a parameter another Aula object. 
    // If we wanted to modify a determined classroom, we would do this, but with a Map, 
    // that would have String Keys, representing the name of the attribute to change, and then an object with the new value. 
    // To do this, the logic goes in the Service file.
    @PatchMapping("/{id}")
    public Aula patch(@PathVariable long id, @RequestBody Map<String, Object> changes) {
        return aulaService.patch(id, changes);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable long id) {
        aulaService.delete(id);
    }
      

  

}
