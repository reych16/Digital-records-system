package diocesis.modelo;

public enum TipoAsistenciaEnum {
	ALIMENTOS("Alimentos"),
    HIGIENE_LIMPIEZA("Arts. higiene y limpieza"),
    INDUMENTARIA("Indumentaria"),
    ALQUILER("Alquiler"),
    SERVICIOS("Servicios (luz, agua, otros)"),
    MEDICAMENTOS("Medicamentos"),
    APARATOS_ORTOPEDICOS("Aparatos ortopédicos"),
    OTROS("Otros (especifique)");

    private final String descripcion;

    TipoAsistenciaEnum(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }
}

