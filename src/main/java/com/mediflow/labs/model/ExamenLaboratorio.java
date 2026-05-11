package com.mediflow.labs.model;

public class ExamenLaboratorio {
    private String idExamen;
    private String idPaciente;
    private String tipoExamen;
    private String resultado;

    // El constructor es privado para forzar el uso del Patrón Builder
    private ExamenLaboratorio(Builder builder) {
        this.idExamen = builder.idExamen;
        this.idPaciente = builder.idPaciente;
        this.tipoExamen = builder.tipoExamen;
        this.resultado = builder.resultado;
    }

    public String getIdExamen() { return idExamen; }
    public String getIdPaciente() { return idPaciente; }
    public String getTipoExamen() { return tipoExamen; }
    public String getResultado() { return resultado; }

    // PATRÓN BUILDER 
    public static class Builder {
        private String idExamen;
        private String idPaciente;
        private String tipoExamen;
        private String resultado;

        public Builder idExamen(String idExamen) {
            this.idExamen = idExamen;
            return this;
        }

        public Builder idPaciente(String idPaciente) {
            this.idPaciente = idPaciente;
            return this;
        }

        public Builder tipoExamen(String tipoExamen) {
            this.tipoExamen = tipoExamen;
            return this;
        }

        public Builder resultado(String resultado) {
            this.resultado = resultado;
            return this;
        }

        public ExamenLaboratorio build() {
            return new ExamenLaboratorio(this);
        }
    }
}