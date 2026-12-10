package matricula;

public final class Estudiante {
    private final String codigo;
    private final String nombre;
    private final String correo;
    private final String tipo;

    private Estudiante(Builder builder) {
        this.codigo = builder.codigo;
        this.nombre = builder.nombre;
        this.correo = builder.correo;
        this.tipo = builder.tipo;
    }

    public static Builder builder() {
        return new Builder();
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public String getTipo() {
        return tipo;
    }

    public static final class Builder {
        private String codigo;
        private String nombre;
        private String correo;
        private String tipo = "Regular";

        public Builder codigo(String codigo) {
            this.codigo = codigo;
            return this;
        }

        public Builder nombre(String nombre) {
            this.nombre = nombre;
            return this;
        }

        public Builder correo(String correo) {
            this.correo = correo;
            return this;
        }

        public Builder tipo(String tipo) {
            this.tipo = tipo;
            return this;
        }

        public Estudiante build() {
            if (codigo == null || codigo.isBlank()) {
                throw new IllegalArgumentException("El codigo del estudiante es obligatorio");
            }
            if (nombre == null || nombre.isBlank()) {
                throw new IllegalArgumentException("El nombre del estudiante es obligatorio");
            }
            if (correo == null || correo.isBlank()) {
                throw new IllegalArgumentException("El correo del estudiante es obligatorio");
            }
            return new Estudiante(this);
        }
    }
}
