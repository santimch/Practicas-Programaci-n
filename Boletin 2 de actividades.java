//TIP Para <b>ejecutar</b> el código, pulsar <shortcut actionId="Run"/> o
// Haz clic en el ícono <icon src="AllIcons.Actions.Execute"/> del margen.

import java.util.Scanner;

class Actividad2 {
    public static void main(String[] args) {

        //Ejercicio 1
        Scanner entrada = new Scanner(System.in);
        System.out.println("Introduce la longitud del radio: ");
        float v = entrada.nextFloat();
        final float pi= 3.14F;
        float longitud1= 2 * pi * v;
        float cuadrado = (float) Math.pow(v,2);
        float cubo = (float) Math.pow(v,3);
        float area = pi * cuadrado;
        float volumen = (4/3) * pi * cubo;
        System.out.println("La longitud del circulo es :" + longitud1);
        System.out.println("El area del circulo es :" + area);
        System.out.println("El volumen del circulo es :" + volumen);

        //Ejercicio 2
        System.out.println("Introduce precio de un articulo :");
        float y = entrada.nextFloat();
        System.out.println( "Introduce el precio de venta: ");
        float z = entrada.nextFloat();
        float descuento = ((y-z) / y) * 100;
        System.out.println("Tu descuento es de " + descuento + "%");

        //Ejercicio 3
        System.out.println("Introduce la cantidad de millas: ");
        float a = entrada.nextFloat();
        float metros = (float) ((a * 1.852) / 1);
        System.out.println( + a + " millas son " + metros + " metros");

        //Ejercicio 4
        enum Mes {
            ENERO, FEBRERO, MARZO, ABRIL, MAYO, JUNIO,
            JULIO, AGOSTO, SEPTIEMBRE, OCTUBRE, NOVIEMBRE, DICIEMBRE
        }
        Mes m = Mes.MARZO;
        System.out.println("El mes seleccionado es: " + m);

        //Ejercicio 5
        System.out.println("Introduce la Ecuacion C1x + C2 = 0");
        System.out.println("Introduce el valor de C1: ");
        float C1 = entrada.nextFloat();
        System.out.println("Introduce el valor de C2: ");
        float C2 = entrada.nextFloat();
        float x = 0 - C1 / C2;
        System.out.println("El valor de x es " + x);

        //Ejercicio 6
        System.out.println("Introduce primer número: ");
        float b = entrada.nextFloat();
        System.out.println("Introduce segundo número: ");
        float c = entrada.nextFloat();
        float suma = b + c;
        float resta = b - c;
        float multiplicacion = b * c;
        float division = b / c;
        double potencia = Math.pow(b,2);
        double raiz = Math.sqrt(b);
        System.out.println("Los resultados son: suma:  "+ suma + ", resta: "+ resta + ", multiplicación: " + multiplicacion + ", división: "+ division + ", cuadrado de " + b +": "+potencia + ", raiz cuadrada de "+b+": "+raiz );

        //Erjcicio 7
        System.out.println("Introduce primer lado: ");
        float l1= entrada.nextFloat();
        System.out.println("Introduce segundo lado: ");
        float l2= entrada.nextFloat();
        System.out.println("Introduce tercer lado: ");
        float l3= entrada.nextFloat();
        float sp= (l1+l2+l3)/2;
        double areatriangulo= Math.sqrt(sp*(sp-l1)*(sp-l2)*(sp-l3));
        System.out.println("El área del triangulo es: " + areatriangulo);

        //Ejercicio 8
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce un número entre 0 y 9999: ");
        String numero = sc.nextLine();
        int longitud = numero.length();
        String invertido = (longitud == 1) ? numero : (longitud == 2) ? numero.substring(1) + numero.substring(0,1) : (longitud == 3) ? numero.substring(2) + numero.substring(1,2) + numero.substring(0,1) : (longitud == 4) ? numero.substring(3) + numero.substring(2,3) + numero.substring(1,2) + numero.substring(0,1) : "Número fuera de rango";
        System.out.println("Número al revés: " + invertido);

    }
}