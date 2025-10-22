import javax.swing.*;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");

        LocalDate fechaActual = LocalDate.now();

        DateTimeFormatter formato1 = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        DateTimeFormatter formato2 = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        DateTimeFormatter formato3 = DateTimeFormatter.ofPattern("MMM dd, yyyy", Locale.ENGLISH);


        System.out.println("Formato 1 (YYYY-MM-DD): " + fechaActual.format(formato1));
        System.out.println("Formato 2 (DD/MM/YYYY): " + fechaActual.format(formato2));
        System.out.println("Formato 3 (MMM dd, yyyy): " + fechaActual.format(formato3));



        ///////////////////////////////////////////////

        obtenerHora();

        ////////////////////////////
        String nombre = JOptionPane.showInputDialog("Introduzca su nombre");
        JOptionPane.showMessageDialog(null,"Su nombre es " + nombre );

    }

    public static void obtenerHora(){

        String zonaHoraria = JOptionPane.showInputDialog("Introduce la zona horaria (Continente/Ciudad)");


        ZonedDateTime hora = ZonedDateTime.now(ZoneId.of(zonaHoraria));
        System.out.println("La hora actual en " + zonaHoraria + "es" + hora);}

    ////////////////////////////////////NUEVOS CAMBIOS RAMA 2
}