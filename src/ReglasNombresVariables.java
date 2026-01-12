import java.util.Arrays;

public class ReglasNombresVariables {
    public static void main(String[] args) {
        // Reglas nombres variables
        String nombreCompleto = "Oscar Gael Mayen Tello";// correcto y buenas practicas
        System.out.println("nombreCompleto = " + nombreCompleto);
        String NombreCompleto = "gael mayen 2";// No aplica las buenas practicas
        System.out.println("NombreCompleto = " + NombreCompleto);
        //String nombre-Cliente = "Gael"; // Incorrecto
        String nombre_Cliente = "Gael";// Mala practica buenas practicas
        String _apellido = "Mayen";// Correcto y aceptable
        String $apellido = "Tello";// Correcto y aceptable
        int totPzs = 10; // Correcto, pero no aplica buenas practicas
        int totalPiezas = 10; // correcto, aplica buenas practicas
        boolean casado = true; //correcto, pero puede mejorar
        boolean esCasado = true; // correcto, y aplica buenas practicas
        boolean isCasado = true; // correcto, y aplica buenas practicas
        boolean tieneSaldo = true; // correcto, y aplica buenas practicas
        boolean hasSaldo = true; // correcto, y aplica buenas practicas
    }
}
