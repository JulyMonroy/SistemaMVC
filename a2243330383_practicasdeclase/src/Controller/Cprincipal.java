package Controller;

import View.Vobras;
import View.Vprincipal;
import View.Vpresupuestacion;


import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JOptionPane;

public class Cprincipal implements ActionListener {

    private Vprincipal ventana;

    public Cprincipal() {
        ventana = new Vprincipal();

        ventana.getMipresupuestacion().addActionListener(this);
        ventana.getMiobras().addActionListener(this);
        ventana.getMisalida().addActionListener(this);

        ventana.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        ventana.setEstadoMenus(false);

        if (e.getSource() == ventana.getMipresupuestacion()) {

            Vpresupuestacion vp = new Vpresupuestacion();
            ventana.getEscritorio().add(vp);
            vp.setVisible(true);
        }


        if (e.getSource() == ventana.getMiobras()) {

            Vobras vo = new Vobras();
            ventana.getEscritorio().add(vo);
            vo.setVisible(true);
        }


        if (e.getSource() == ventana.getMisalida()) {
            int opcion = JOptionPane.showConfirmDialog(
                    ventana,
                    "¿Desea salir del sistema?",
                    "Confirmación",
                    JOptionPane.YES_NO_OPTION
            );

            if (opcion == 0) {
                System.exit(0);
            }
        }

        ventana.setEstadoMenus(true);
    }
}
