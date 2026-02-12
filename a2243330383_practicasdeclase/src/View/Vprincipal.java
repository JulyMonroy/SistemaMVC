package View;

import javax.swing.*;
import java.awt.*;

public class Vprincipal extends JFrame {

    private JMenuBar menuBar;
    private JMenu mGestionPresupuesto;
    private JMenu mGestionObra;
    private JMenu msalida;

    private JMenuItem mipresupuestacion;
    private JMenuItem miobras;
    private JMenuItem misalida;

    private JDesktopPane escritorio;

    public Vprincipal() {
        setTitle("Sistema de Presupuesto");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        menuBar = new JMenuBar();

        mGestionPresupuesto = new JMenu("Gestión de Presupuesto");
        mGestionObra = new JMenu("Gestión de Obra");
        msalida = new JMenu("Salida");

        mipresupuestacion = new JMenuItem("Presupuestación");
        miobras = new JMenuItem("Obras");
        misalida = new JMenuItem("Salir");

        mGestionPresupuesto.add(mipresupuestacion);
        mGestionObra.add(miobras);
        msalida.add(misalida);

        menuBar.add(mGestionPresupuesto);
        menuBar.add(mGestionObra);
        menuBar.add(msalida);

        setJMenuBar(menuBar);

        escritorio = new JDesktopPane();
        escritorio.setBackground(Color.LIGHT_GRAY);
        add(escritorio, BorderLayout.CENTER);
    }

    // ===== PUENTES AL CONTROLADOR =====

    public JMenuItem getMipresupuestacion() {
        return mipresupuestacion;
    }

    public JMenuItem getMiobras() {
        return miobras;
    }

    public JMenuItem getMisalida() {
        return misalida;
    }

    public JDesktopPane getEscritorio() {
        return escritorio;
    }

    public void setEstadoMenus(boolean estado) {
        mGestionPresupuesto.setEnabled(estado);
        mGestionObra.setEnabled(estado);
    }
}
