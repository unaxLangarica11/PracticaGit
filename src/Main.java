import javax.swing.*;
import java.time.ZoneId;
import java.time.ZonedDateTime;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");
    }

    public static void obtenerHora(){

        String zonaHoraria = JOptionPane.showInputDialog("Introduce la zona horaria (Continente/Ciudad)");


        ZonedDateTime hora = ZonedDateTime.now(ZoneId.of(zonaHoraria));
        System.out.println("La hora actual en " + zonaHoraria + "es" + hora);}
}