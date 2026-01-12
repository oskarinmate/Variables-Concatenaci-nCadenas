public class ReservaHoteles {
    public static void main(String[] args) {
        System.out.println("*** Sistema de Reservacion de Hoteles *** ");
        var nombreCliente = "Oscar Gael";
        int diasEstancia = 5;
        final double tarifaDiaria = 1000.00;
        boolean hasVistaMar = true;

        System.out.println("Datos del cliente: ");
        System.out.println("nombreCliente = " + nombreCliente);
        System.out.println("diasEstancia = " + diasEstancia);
        System.out.println("tarifaDiaria = " + tarifaDiaria);
        System.out.println("hasVistaMar = " + hasVistaMar);

        nombreCliente = "Gael Oscar";
        diasEstancia = 6;
        hasVistaMar = false;

        System.out.println();
        System.out.println("Datos del cliente: ");
        System.out.println("nombreCliente = " + nombreCliente);
        System.out.println("diasEstancia = " + diasEstancia);
        System.out.println("tarifaDiaria = " + tarifaDiaria);
        System.out.println("hasVistaMar = " + hasVistaMar);
    }
}
