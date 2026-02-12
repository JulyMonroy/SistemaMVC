package Model;

import java.util.ArrayList;

public class Lista {

    private ArrayList<Cpersona> personas;

    public Lista() {
        personas = new ArrayList<>();
    }

    public void insertar(Cpersona p) {
        personas.add(p);
    }

    public String info() {
        StringBuilder sb = new StringBuilder();
        for (Cpersona p : personas) {
            sb.append(p.toString()).append("\n");
        }
        return sb.toString();
    }
}
