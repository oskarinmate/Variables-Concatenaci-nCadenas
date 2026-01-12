public class TiposDatos {
    public static void main(String[] args) {
        // Tipos de datos en Java
        //Enteros
        // valor default = 0
        byte tipoByte = 127; //ese es su valor maximo
        System.out.println("tipoByte = " + tipoByte);
        short tipoShort = (short)32000;
        System.out.println("tipoShort = " + tipoShort);
        int tipoInt = 2147483647;
        System.out.println("tipoInt = " + tipoInt);
        long tipoLong = 987654321012345654L;
        System.out.println("tipoLong = " + tipoLong);

        // Punto Flotante
        // valor default = 0.0
        float tipofloat = 3.14F;
        System.out.println("tipoFloat = " + tipofloat); //f o F para indicar tipo float
        double tipoDouble = 3.1315;
        System.out.println("tipoDouble = " + tipoDouble);

        // Caracter
        // valor default = '\u0000'
        char tipoChar = 'A'; // caracteres del juego unicode
        System.out.println("tipoChar = " + tipoChar);
        tipoChar = 65;
        System.out.println("tipoChar = " + tipoChar);
        tipoChar = '@';
        System.out.println("tipoChar = " + tipoChar);

        // Boolean
        // valor default = false
        boolean tipoBoolean = true;
        System.out.println("tipoBoolenan = " + tipoBoolean);
        tipoBoolean = false;
        System.out.println("tipoBoolenan = " + tipoBoolean);

        // Tipos object (Referencia)
        // valor default = null
        String nombre = null;
        System.out.println("nombre = " + nombre);
        nombre = "Gael Mayen";
        System.out.println("nombre = " + nombre);



    }
}
