package sv.edu.ues.dam135.parcialdosdam235;

public class Paciente {
    private String email;
    private String nombre;
    private String password;

    public Paciente() {} // Constructor vacío requerido por Firebase

    public Paciente(String email, String nombre, String password) {
        this.email = email;
        this.nombre = nombre;
        this.password = password;
    }

    public String getEmail() { return email; }
    public String getNombre() { return nombre; }
    public String getPassword() { return password; }
}
