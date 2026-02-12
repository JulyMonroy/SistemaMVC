package Default;

import Controller.Cejercicioclase01;
import Controller.Cejercicioclase02;
import Controller.Cprincipal;

public class Ejecutor {

    public static void main(String[] args) {
        try {
            //new Cejercicioclase01();
            //new Cejercicioclase02();
            new Cprincipal();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
