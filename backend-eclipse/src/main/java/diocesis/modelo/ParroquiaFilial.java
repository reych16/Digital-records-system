package diocesis.modelo;
public enum ParroquiaFilial {
    SANTO_CRISTO_ESQUIPULAS("Santo Cristo de Esquipulas", "El Guarco"),
    INMACULADA_CONCEPCION("Inmaculada Concepción de María (Basílica)", "El Tejar"),
    NUESTRA_SRA_CANDELARIA("Nuestra Señora de la Candelaria", "Corralillo"),
    SAN_CRISTOBAL_NORTE("San Cristóbal Norte", "Desamparados"),
    SAN_FRANCISCO_ASIS("San Francisco de Asís", "Agua Caliente"),
    SAN_ISIDRO_LABRADOR("San Isidro Labrador", "San Isidro"),
    SANTA_MARIA_GORETTI("Santa María Goretti", "La Pitahaya");

    private final String nombre;
    private final String filial;

    ParroquiaFilial(String nombre, String filial) {
        this.nombre = nombre;
        this.filial = filial;
    }

    public String getNombre() { return nombre; }
    public String getFilial() { return filial; }
}
