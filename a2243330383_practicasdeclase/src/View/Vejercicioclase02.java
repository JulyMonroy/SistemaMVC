package View;

import javax.swing.*;

public class Vejercicioclase02 extends JFrame {

    private JPanel contentPane;
    private JTextField Tdato;
    private JComboBox<String> comboBox;
    private JList<String> listadesplegable;
    private JScrollPane scrollPane;

    private JButton Bagregar;
    private JButton Beliminar;
    private JButton Bsalir;

    public Vejercicioclase02() {
        setTitle("Ejercicio Clase 02");
        setSize(500, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(null);

        contentPane = new JPanel();
        contentPane.setLayout(null);
        contentPane.setBounds(0, 0, 500, 350);
        add(contentPane);

        JLabel lblDato = new JLabel("Dato:");
        lblDato.setBounds(20, 20, 50, 25);
        contentPane.add(lblDato);

        Tdato = new JTextField();
        Tdato.setBounds(70, 20, 200, 25);
        contentPane.add(Tdato);

        Bagregar = new JButton("Agregar");
        Bagregar.setBounds(300, 20, 120, 30);
        contentPane.add(Bagregar);

        Beliminar = new JButton("Eliminar");
        Beliminar.setBounds(300, 60, 120, 30);
        contentPane.add(Beliminar);

        Bsalir = new JButton("Salir");
        Bsalir.setBounds(300, 100, 120, 30);
        contentPane.add(Bsalir);

        comboBox = new JComboBox<>();
        comboBox.setBounds(20, 70, 250, 25);
        contentPane.add(comboBox);

        listadesplegable = new JList<>();
        scrollPane = new JScrollPane(listadesplegable);
        scrollPane.setBounds(20, 110, 250, 180);
        contentPane.add(scrollPane);
    }

    // ===== PUENTES AL CONTROLADOR =====

    public JTextField getTdato() {
        return Tdato;
    }

    public JComboBox<String> getComboBox() {
        return comboBox;
    }

    public JList<String> getListadesplegable() {
        return listadesplegable;
    }

    public JButton getBagregar() {
        return Bagregar;
    }

    public JButton getBeliminar() {
        return Beliminar;
    }

    public JButton getBsalir() {
        return Bsalir;
    }

    public void limpiarText() {
        Tdato.setText("");
    }
}
