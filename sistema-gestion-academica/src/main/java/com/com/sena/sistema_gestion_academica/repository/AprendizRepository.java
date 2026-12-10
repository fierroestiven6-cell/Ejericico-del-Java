package com.com.sena.sistema_gestion_academica.repository;

import com.com.sena.sistema_gestion_academica.model.Aprendiz;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface AprendizRepository extends JpaRepository<Aprendiz, Long> {
    Optional<Aprendiz> findByDocumento(String documento);

    @Query("""
            SELECT a FROM Aprendiz a
            WHERE LOWER(a.nombres) LIKE LOWER(CONCAT('%', :texto, '%'))
               OR LOWER(a.apellidos) LIKE LOWER(CONCAT('%', :texto, '%'))
               OR LOWER(a.documento) LIKE LOWER(CONCAT('%', :texto, '%'))
            """)
    List<Aprendiz> buscarPorNombreApellidoDocumento(@Param("texto") String texto);
}
