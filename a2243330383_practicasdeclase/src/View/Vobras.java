package View;

import javax.swing.*;
import java.awt.*;

public class Vobras extends JInternalFrame {

    private JLabel lblObra;
    private JTextField txtObra;
    private JButton btnRegistrar;

    public Vobras() {
        super("Obras", true, true, true, true);
        setSize(400, 250);
        setLayout(new FlowLayout());

        lblObra = new JLabel("Nombre de la obra:");
        txtObra = new JTextField(20);
        btnRegistrar = new JButton("Registrar");

        add(lblObra);
        add(txtObra);
        add(btnRegistrar);
    }

    public JButton getBtnRegistrar() {
        return btnRegistrar;
    }

    public JTextField getTxtObra() {
        return txtObra;
    }
}
