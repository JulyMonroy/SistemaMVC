package View;

import javax.swing.*;
import java.awt.*;

public class Vpresupuestacion extends JInternalFrame {

    private JLabel lblNombre;
    private JTextField txtNombre;
    private JButton btnGuardar;

    public Vpresupuestacion() {
        super("Presupuestación", true, true, true, true);
        setSize(400, 250);
        setLayout(new FlowLayout());

        lblNombre = new JLabel("Nombre del presupuesto:");
        txtNombre = new JTextField(20);
        btnGuardar = new JButton("Guardar");

        add(lblNombre);
        add(txtNombre);
        add(btnGuardar);
    }

    public JButton getBtnGuardar() {
        return btnGuardar;
    }

    public JTextField getTxtNombre() {
        return txtNombre;
    }
}
