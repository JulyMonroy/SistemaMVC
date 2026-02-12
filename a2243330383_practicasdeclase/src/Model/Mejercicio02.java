package Model;

import javax.swing.DefaultComboBoxModel;
import javax.swing.DefaultListModel;

public class Mejercicio02 {

    private DefaultComboBoxModel<String> listacombo;
    private DefaultListModel<String> lista;
    private String[] equipos = {
        "América", "Chivas", "Cruz Azul", "Pumas"
    };

    public Mejercicio02() {
        listacombo = new DefaultComboBoxModel<>();
        lista = new DefaultListModel<>();

        inicializarcombo();
        inicializarlista();
    }

    private void inicializarcombo() {
        for (String e : equipos) {
            listacombo.addElement(e);
        }
    }

    private void inicializarlista() {
        for (String e : equipos) {
            lista.addElement(e);
        }
    }

    public void agregar(String info) {
        listacombo.addElement(info);
        lista.addElement(info);
    }

    public void eliminar(int pos) {
        if (pos >= 0) {
            listacombo.removeElementAt(pos);
            lista.removeElementAt(pos);
        }
    }

    public DefaultComboBoxModel<String> getListacombo() {
        return listacombo;
    }

    public DefaultListModel<String> getLista() {
        return lista;
    }
}
