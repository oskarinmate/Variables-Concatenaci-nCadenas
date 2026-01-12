public class TipoVar {
    public static void main(String[] args) {
        System.out.println("*** Uso de Var en Java ***");
        // Sin uso del var
        String nombre1 = "Oscar";
        System.out.println("nombre1 = " + nombre1);
        // Con uso de var
        var nombre2 = "Gael";
        System.out.println("nombre2 = " + nombre2);
        //otras Variables usando var
        var edad = 30; // Se infiere el tipo int
        System.out.println("edad = " + edad);
        var sueldo = 5000.5F;
        System.out.println("sueldo = " + sueldo); // Se infiere el tipo float
        var isCasado = false; // Se infiere tipo boolean
        isCasado = true;
        // isCasado = "no"; // No se puede usar un tipo distinto

        // Se debe inferir el tipo
        // var apellido = null; // no se puede inferir el tipo de datos


    }
}
