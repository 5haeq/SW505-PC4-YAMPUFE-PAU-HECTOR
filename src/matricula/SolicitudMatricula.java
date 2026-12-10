package matricula;

import java.util.Collections;
import java.util.List;

public final class SolicitudMatricula {
    private final Estudiante estudiante;
    private final List<String> cursos;
    private final double costoBase;
    private final String canalNotificacion;

    private SolicitudMatricula(Builder builder) {
        this.estudiante = builder.estudiante;
        this.cursos = List.copyOf(builder.cursos);
        this.costoBase = builder.costoBase;
        this.canalNotificacion = builder.canalNotificacion;
    }

    public static Builder builder() {
        return new Builder();
    }

    public Estudiante getEstudiante() {
        return estudiante;
    }

    public List<String> getCursos() {
        return Collections.unmodifiableList(cursos);
    }

    public double getCostoBase() {
        return costoBase;
    }

    public String getCanalNotificacion() {
        return canalNotificacion;
    }

    public static final class Builder {
        private Estudiante estudiante;
        private List<String> cursos = List.of();
        private double costoBase;
        private String canalNotificacion = "EMAIL";

        public Builder estudiante(Estudiante estudiante) {
            this.estudiante = estudiante;
            return this;
        }

        public Builder cursos(List<String> cursos) {
            this.cursos = cursos;
            return this;
        }

        public Builder costoBase(double costoBase) {
            this.costoBase = costoBase;
            return this;
        }

        public Builder canalNotificacion(String canalNotificacion) {
            this.canalNotificacion = canalNotificacion;
            return this;
        }

        public SolicitudMatricula build() {
            if (estudiante == null) {
                throw new IllegalArgumentException("El estudiante es obligatorio");
            }
            if (cursos == null || cursos.isEmpty()) {
                throw new IllegalArgumentException("Debe registrar al menos un curso");
            }
            if (costoBase <= 0) {
                throw new IllegalArgumentException("El costo base debe ser mayor que cero");
            }
            return new SolicitudMatricula(this);
        }
    }
}
