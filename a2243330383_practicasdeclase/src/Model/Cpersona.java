package Model;

import java.util.Objects;

public class Cpersona {

    private String nombre;
    private String apellido;

    public Cpersona(String nombre, String apellido) {
        this.nombre = nombre;
        this.apellido = apellido;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    @Override
    public String toString() {
        return nombre + " " + apellido;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Cpersona)) return false;
        Cpersona other = (Cpersona) obj;
        return nombre.equalsIgnoreCase(other.nombre)
                && apellido.equalsIgnoreCase(other.apellido);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nombre.toLowerCase(), apellido.toLowerCase());
    }
}
