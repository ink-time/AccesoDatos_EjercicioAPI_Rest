package com.example.demo.repository;

import com.example.demo.entity.Aula;
import org.springframework.data.jpa.repository.JpaRepository;
@Repository
public interface AulaRepository extends JpaRepository<Aula, String> {
    List<Aula> findByName(String name);

    Aula findById(long id);

    List<Aula> findByBuilding(String building);

    // Buscar por coincidencia parcial
    List<Usuario> findByNombreContaining(String texto);

    // Buscar por rol
    List<Usuario> findByRolesNombre(String nombreRol);
}
