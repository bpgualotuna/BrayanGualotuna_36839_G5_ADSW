package CRUD_Estudiante_Brayan.modelo;

public class Estudiante {
    private String id;
    private String apellidos;
    private String nombres;
    private String email;
    private double notaP1;
    private double notaP2;
    private double notaP3;

    public Estudiante(String id, String apellidos, String nombres, String email,
                      double notaP1, double notaP2, double notaP3) {
        this.id = id;
        this.apellidos = apellidos;
        this.nombres = nombres;
        this.email = email;
        this.notaP1 = notaP1;
        this.notaP2 = notaP2;
        this.notaP3 = notaP3;
    }

    public double getPromedio() {
        return Math.round(((notaP1 + notaP2 + notaP3) / 3.0) * 100.0) / 100.0;
    }

    public String getResultado() {
        return getPromedio() >= 14.0 ? "Aprobado" : "No aprobado";
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getApellidos() { return apellidos; }
    public void setApellidos(String apellidos) { this.apellidos = apellidos; }
    public String getNombres() { return nombres; }
    public void setNombres(String nombres) { this.nombres = nombres; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public double getNotaP1() { return notaP1; }
    public void setNotaP1(double notaP1) { this.notaP1 = notaP1; }
    public double getNotaP2() { return notaP2; }
    public void setNotaP2(double notaP2) { this.notaP2 = notaP2; }
    public double getNotaP3() { return notaP3; }
    public void setNotaP3(double notaP3) { this.notaP3 = notaP3; }

    @Override
    public String toString() {
        return String.format(
                "ID=%s | %s %s | Email=%s | P1=%.2f P2=%.2f P3=%.2f | Prom=%.2f | %s",
                id, apellidos, nombres, email, notaP1, notaP2, notaP3, getPromedio(), getResultado());
    }
}
