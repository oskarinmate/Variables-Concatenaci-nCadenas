public class TiendaEnLinea {
    public static void main(String[] args) {
        //Detalle del producto
        System.out.println("*** Tienda en linea (Detalle Producto)***");
        String nombreProducto = "Leche";
        double precio = 22.8;
        int cantidadDisponible = 8;
        boolean isDisponible = true;

        System.out.println("nombreProducto = " + nombreProducto);
        System.out.println("precio = " + precio);
        System.out.println("cantidadDisponible = " + cantidadDisponible);
        System.out.println("isDisponible = " + isDisponible);

        nombreProducto = "Leche Descremada";
        precio = 23.8;
        cantidadDisponible = 9;
        isDisponible = false;

        System.out.println();
        System.out.println("nombreProducto = " + nombreProducto);
        System.out.println("precio = " + precio);
        System.out.println("cantidadDisponible = " + cantidadDisponible);
        System.out.println("isDisponible = " + isDisponible);
    }
}
