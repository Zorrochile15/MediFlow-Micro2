package com.mediflow.labs;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.Test;

import com.mediflow.labs.model.ExamenLaboratorio;

public class LaboratorioTest {

    @Test
    public void testBuilderExamen() {
        ExamenLaboratorio examen = new ExamenLaboratorio.Builder()
                .idExamen("L-01")
                .idPaciente("PAC-01")
                .tipoExamen("Perfil Lipídico")
                .resultado("Colesterol Alto")
                .build();

        assertNotNull(examen);
        assertEquals("PAC-01", examen.getIdPaciente());
        assertEquals("Perfil Lipídico", examen.getTipoExamen());
    }
}