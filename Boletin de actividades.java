import java.util.Scanner;

class Actividad1 {
    public static void main (String[] args){
        System.out.println("Buenos días");

        //Ejercicio 2
        Scanner entrada = new Scanner(System.in);
        System.out.println("Introduce primer número: ");
        float x = entrada.nextFloat();
        System.out.println("Introduce segúndo número: ");
        float y = entrada.nextFloat();
        float suma= x + y;
        System.out.println("La suma de " + x + " y " + y + " es: " + suma);


        //Ejercicio 3

        System.out.println("Introduce el radio del circulo:");
        double a = entrada.nextFloat();
        final double pi= 3.14;
        double cuadrado= Math.pow(a, 2);
        double Area= (pi * cuadrado);
        System.out.println("El area del circulo es :" + Area);


        //Ejercicio 4
        System.out.println("Introduce primer número: ");
        int c = entrada.nextInt();
        System.out.println("Introduce segúndo número: ");
        int d = entrada.nextInt();
        int mayor = (c > d) ? c : d;
        int menor = (c < d) ? c : d;
            System.out.println(" El numero " + mayor + " es mayo que " + menor);


        //Ejercicio 5

        System.out.println("Introduce primer número: ");
        int e = entrada.nextInt();
        System.out.println("Introduce segúndo número: ");
        int f = entrada.nextInt();
        System.out.println("Introduce tercer número: ");
        int g = entrada.nextInt();
        int mas = (e > f & e >g) ? e : (f > e & f > g) ? f : g;
        int menos = (e < f & e < g) ? e : (f < e & f < g) ? f :g;
        int medio = (e != mas & e != menos) ? e : (f != mas & f != menos) ? f : g;
        System.out.println("Números ordenados de mayor a menor: " + mas + ", " + medio + ", " + menos);


        //Ejercicio 6

        System.out.println("Introduce la calificación: ");
        float h = entrada.nextFloat();
        String calificacion = (h < 5) ? "suspenso" : (h < 6) ? "suficiente" : (h < 7) ? "bien" : (h < 9) ? "notable" : (h <= 10) ? "sobresaliente" : "error";
        System.out.println("Tu calificación es " + calificacion);

        //Ejercicio 7
        System.out.println("Introduce un número del 0 al 10: ");
        int i = entrada.nextInt();
        String nota = (i ==0) ? "cero" : (i== 1) ? "uno" :  (i== 2) ? "dos" : (i== 3) ? "tres" : (i== 4 ) ? "cuatro" : (i== 5) ? "cinco" : (i== 6) ? "seis" : (i== 7) ? "siete" : (i== 8) ? "ocho" : (i== 9) ? "nueve" :  "diez";
        System.out.println("Tu número es " + nota );

        //Ejercicio 8
        System.out.println("Introduce un número del 0 al 9999: ");
        int j = entrada.nextInt();
        int contar = String.valueOf(j).length();
        System.out.println("Tu número tiene " + contar + " cifras." );

        //Ejercicio 9
        System.out.println("Introduce fecha 1");
        System.out.println("Día: ");
        int dia1= entrada.nextInt();
        System.out.println("Mes: ");
        int mes1= entrada.nextInt();
        System.out.println("Año: ");
        int ano1= entrada.nextInt();
        System.out.println("Introduce fecha 2");
        System.out.println("Día: ");
        int dia2= entrada.nextInt();
        System.out.println("Mes: ");
        int mes2= entrada.nextInt();
        System.out.println("Año: ");
        int ano2= entrada.nextInt();

        int totaldias1 = (ano1 * 360) + (mes1 * 30) + dia1;
        int totaldias2 = (ano2 * 360) + (mes2 * 30) + dia2;
        int totaldias= totaldias1 - totaldias2;
        System.out.println("La cantidad de días que hay entre tus dos fechas es " + totaldias);

        //Ejercicio 10
        System.out.println("Introduce fecha 1");
        System.out.println("Día: ");
        int dia3= entrada.nextInt();
        System.out.println("Mes: ");
        int mes3= entrada.nextInt();
        System.out.println("Año: ");
        int ano3= entrada.nextInt();
        System.out.println("Introduce fecha 2");
        System.out.println("Día: ");
        int dia4= entrada.nextInt();
        System.out.println("Mes: ");
        int mes4= entrada.nextInt();
        System.out.println("Año: ");
        int ano4= entrada.nextInt();
        int mesdif = (mes3 == 1) ? 31 : (mes3 == 2) ? 28 : (mes3 == 3) ? 31 : (mes3 == 4) ? 30 : (mes3 == 5) ? 31 : (mes3 == 6) ? 30 : (mes3 == 7) ? 31 : (mes3 == 8) ? 31 : (mes3 ==9) ? 30 : (mes3 == 10) ? 31: (mes3 ==11) ? 30 : 31;
        int mesdif2 = (mes4 == 1) ? 31 : (mes4 == 2) ? 28 : (mes4 == 3) ? 31 : (mes4 == 4) ? 30 : (mes4 == 5) ? 31 : (mes4 == 6) ? 30 : (mes4 == 7) ? 31 : (mes4 == 8) ? 31 : (mes4 ==9) ? 30 : (mes4 == 10) ? 31: (mes4 ==11) ? 30 : 31;
        int totaldias3 = (ano3 * 365) + (mesdif) + dia3;
        int totaldias4 = (ano4 * 365) + (mesdif2) + dia4;
        int totaldias5= totaldias3 - totaldias4;
        System.out.println("La cantidad de días que hay entre tus dos fechas es " + totaldias5);

        //Ejercicio 11
        System.out.println("Escribe una contraseña: ");
        Scanner sc = new Scanner(System.in);
        String texto = sc.nextLine();
        System.out.println("Escribe de nuevo la contraseña: ");
        String texto2 = sc.nextLine();
        String contrasena = (texto.equals(texto2)) ? "contraseña correcta" : "error en contraseña";
        System.out.println(contrasena);

        //Ejercicio 12
        System.out.println("Introduce una fecha ");
        System.out.println("Día: ");
        int dia5= entrada.nextInt();
        System.out.println("Mes: ");
        int mes5= entrada.nextInt();
        System.out.println("Año: ");
        int ano5= entrada.nextInt();
        int diamas = (dia5<30) ? dia5+1 : 1;
        int mesmas = (diamas==1) ? ((mes5<12) ? mes5+1 : 1) : mes5;
        int anomas = (diamas==1 & mesmas==1) ? ano5+1 : ano5;
        System.out.println ("el siguiente día a tu fecha es " + diamas + "/" + mesmas + "/" + anomas);

        //Ejercicio 13
        System.out.println("Introduce una fecha ");
        System.out.println("Día: ");
        int dia6= entrada.nextInt();
        System.out.println("Mes: ");
        int mes6= entrada.nextInt();
        System.out.println("Año: ");
        int ano6= entrada.nextInt();
        int diacomp= (dia6 == 28 & mes6 == 2) ? 1 : ((dia6 == 31) & (mes6 == 1 || mes6 == 3 || mes6 == 5 || mes6 == 7 || mes6 == 8 || mes6 == 10 || mes6 == 12)) ? 1 : ((dia6 == 30) & (mes6 == 4 || mes6 == 6 || mes6 == 9 || mes6 == 11)) ? 1 : dia6 + 1;
        int mescomp= (diacomp==1) ? ((mes6<12) ? mes6+1 : 1) : mes6;
        int anocomp = (diacomp==1 & mescomp==1) ? ano6+1 : ano6;
        System.out.println ("el siguiente día a tu fecha es " + diacomp + "/" + mescomp + "/" + anocomp);








    }
}