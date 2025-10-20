class Paciente {
    private long id;
    private String nombre;
    private String especie;
    private String raza;
    private int edadMeses;
    private double pesoKg;

    // Constructor completo
    public Paciente(long id, String nombre, String especie, String raza, int edadMeses, double pesoKg) {
        this.id = id;
        this.nombre = nombre;
        this.especie = especie;
        this.raza = raza;
        this.edadMeses = edadMeses;
        this.pesoKg = pesoKg;
    }

    // Constructor con valores por defecto
    public Paciente(long id, String nombre, String especie) {
        this.id = id;
        this.nombre = nombre;
        this.especie = especie;
        this.raza = "mestizo";
        this.edadMeses = 1;
        this.pesoKg = 1.0;
    }

    // Getters
    public long getId() { return id; }
    public String getNombre() { return nombre; }
    public String getEspecie() { return especie; }
    public String getRaza() { return raza; }
    public int getEdadMeses() { return edadMeses; }
    public double getPesoKg() { return pesoKg; }

    // Setters con validaciones
    public void setNombre(String nombre) {
        if (nombre != null && !nombre.trim().isEmpty()) {
            this.nombre = nombre;
        }
    }

    public void setEspecie(String especie) {
        if (especie != null && !especie.trim().isEmpty()) {
            this.especie = especie;
        }
    }

    public void setRaza(String raza) {
        if (raza != null && !raza.trim().isEmpty()) {
            this.raza = raza;
        }
    }

    public void setEdadMeses(int edadMeses) {
        if (edadMeses > 0) {
            this.edadMeses = edadMeses;
        }
    }

    public void setPesoKg(double pesoKg) {
        if (pesoKg > 0) {
            this.pesoKg = pesoKg;
        }
    }

    // Método para verificar si es cachorro
    public boolean esCachorro() {
        return edadMeses < 12;
    }

    // Método resumen
    public String resumen() {
        return "Paciente #" + id + ": " + nombre + " (" + especie + ", " + raza + ") - "
                + edadMeses + " meses, " + pesoKg + " kg";
    }
}