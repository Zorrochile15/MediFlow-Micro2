package com.mediflow.labs.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mediflow.labs.model.ExamenLaboratorio;

@RestController
@RequestMapping("/api/laboratorios")
public class LaboratorioController {

    @GetMapping("/paciente/{idPaciente}")
    public ResponseEntity<ExamenLaboratorio> getUltimoExamen(@PathVariable String idPaciente) {
        
        // Usamos el Patrón Builder
        ExamenLaboratorio examen = new ExamenLaboratorio.Builder()
                .idExamen("LAB-999")
                .idPaciente(idPaciente)
                .tipoExamen("Hemograma Completo")
                .resultado("Glóbulos rojos normales, Leucocitos levemente elevados.")
                .build();

        return ResponseEntity.ok(examen);
    }
}