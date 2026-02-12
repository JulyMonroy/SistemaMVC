package View;

import javax.swing.*;
import java.awt.*;

public class Vejercicioclase01 extends JFrame {

    private JPanel panelPrincipal;
    private JTextField T1;
    private JTextField T2;
    private JTextArea Tr;
    private JButton Bagregar;
    private JButton Bsalir;
    private JScrollPane scrollPane;

    public Vejercicioclase01() {
        setTitle("Ejercicio Clase 01");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(null);

        panelPrincipal = new JPanel();
        panelPrincipal.setLayout(null);
        panelPrincipal.setBounds(0, 0, 500, 400);
        add(panelPrincipal);

        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(20, 20, 80, 25);
        panelPrincipal.add(lblNombre);

        T1 = new JTextField();
        T1.setBounds(100, 20, 150, 25);
        panelPrincipal.add(T1);

        JLabel lblApellido = new JLabel("Apellido:");
        lblApellido.setBounds(20, 60, 80, 25);
        panelPrincipal.add(lblApellido);

        T2 = new JTextField();
        T2.setBounds(100, 60, 150, 25);
        panelPrincipal.add(T2);

        Bagregar = new JButton("Agregar");
        Bagregar.setBounds(280, 20, 120, 30);
        panelPrincipal.add(Bagregar);

        Bsalir = new JButton("Salir");
        Bsalir.setBounds(280, 60, 120, 30);
        panelPrincipal.add(Bsalir);

        Tr = new JTextArea();
        Tr.setEditable(false);

        scrollPane = new JScrollPane(Tr);
        scrollPane.setBounds(20, 110, 440, 220);
        panelPrincipal.add(scrollPane);
    }

    // ===== PUENTES AL CONTROLADOR =====

    public String getT1() {
        return T1.getText();
    }

    public String getT2() {
        return T2.getText();
    }

    public void setTr(String texto) {
        Tr.setText(texto);
    }

    public void limpiarText() {
        T1.setText("");
        T2.setText("");
    }

    public JButton bagregar() {
        return Bagregar;
    }

    public JButton bsalir() {
        return Bsalir;
    }
}
