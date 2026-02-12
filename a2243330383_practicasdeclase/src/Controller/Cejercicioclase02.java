package Controller;

import View.Vejercicioclase02;
import Model.Mejercicio02;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JOptionPane;

public class Cejercicioclase02 implements ActionListener {

    private Vejercicioclase02 vista;
    private Mejercicio02 modelo;

    public Cejercicioclase02() {
        vista = new Vejercicioclase02();
        modelo = new Mejercicio02();

        vista.getComboBox().setModel(modelo.getListacombo());
        vista.getListadesplegable().setModel(modelo.getLista());

        vista.getBagregar().addActionListener(this);
        vista.getBeliminar().addActionListener(this);
        vista.getBsalir().addActionListener(this);

        vista.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == vista.getBagregar()) {

            String dato = vista.getTdato().getText().trim();

            if (dato.isEmpty()) {
                JOptionPane.showMessageDialog(
                        vista,
                        "Ingrese un dato",
                        "Advertencia",
                        JOptionPane.WARNING_MESSAGE
                );
                return;
            }

            modelo.agregar(dato);
            vista.limpiarText();
        }

        if (e.getSource() == vista.getBeliminar()) {

            int pos1 = vista.getComboBox().getSelectedIndex();
            int pos2 = vista.getListadesplegable().getSelectedIndex();

            if (pos1 < 0 && pos2 < 0) {
                JOptionPane.showMessageDialog(
                        vista,
                        "Seleccione un elemento para eliminar",
                        "Advertencia",
                        JOptionPane.WARNING_MESSAGE
                );
                return;
            }

            int pos = (pos1 >= 0) ? pos1 : pos2;
            modelo.eliminar(pos);
        }

        if (e.getSource() == vista.getBsalir()) {

            int opcion = JOptionPane.showConfirmDialog(
                    vista,
                    "¿Desea salir?",
                    "Confirmación",
                    JOptionPane.YES_NO_OPTION
            );

            if (opcion == 0) {
                vista.dispose();
            }
        }
    }
}
