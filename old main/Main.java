package org.example;
import java.util.Random;
import java.util.Scanner;

public class Main {
    /* INICIO: Seleccionar modo de juego
    |Jugadors vs Jugador| o  |Jugador vs Maquina|

    Jugador vs Jugador:

   -Solicitar nombre de ambos
   -Que CADA jugador ingrese su jugada
   -Determinar segun reglas de juego.
   -Mostrar ganador o empate
   Preguntar si quieren jugar again

   Jugador vs Maquina
   -Solicitar nombre de ambos
   -Jugador ingrese su jugada
   -Maquina haga jugada random
   -Determinar segun reglas de juego.
   -Mostrar ganador o empate
   Preguntar si quiere jugar again
     */

    static Scanner sc = new Scanner(System.in);
    static Random random = new Random();

    static String jugador1 = "";
    static String jugador2= "";
    static String jugada = "";


    public static void main(String[] args) {


        int opcion;
        do {
            System.out.println("\n-------------------------------");
            System.out.println("Bienvendio al juego de PIEDRA, PAPEL o TIJERA");
            System.out.println("Elige tu modo de juego: ");
            System.out.println("1. Jugador vs Jugador");
            System.out.println("2. Jugador vs Maquina");
            System.out.println("3. Salir");
            while (!sc.hasNextInt()) {
                System.out.println("⚠ Por favor, ingresar una opcion valida: 1, 2 o 3\n Intente nuevamente...");
                sc.next();
            }


            opcion = sc.nextInt();

            if (opcion == 1) {
                System.out.println("---------------------------------------");
                System.out.println("|      Jugador vs Jugador         |");
                System.out.println("Elige el nombre del Jugador1");
                jugador1 = sc.next();
                System.out.println("Elige el nombre del Jugador2");
                jugador2 = sc.next();

                do{
                    jugadorVsJugador();
                } while(jugarDeNuevo());
            } else if (opcion == 2) {
                System.out.println("---------------------------------------");
                System.out.println("|      Jugador vs Maquina        |");
                System.out.println("Elige el nombre del Jugador1");
                jugador1 = sc.next();

                do{
                    jugadorVsMaquina();
                }while(jugarDeNuevo());
            }
        }while (opcion != 3);
        System.out.println("Gracias por jugar!");



    }

    private static void jugadorVsJugador() {


        String resultado;



        do{
            String mov1 = verificacion(jugador1);
            String mov2 = verificacion(jugador2);
            System.out.println("---------------------------------------");
            resultado = hayGanador(mov1,mov2);

            if(resultado.equals("empate")){
                System.out.println("Hubo empate!");
                System.out.println("---------------------------------------");
            }
        } while (resultado.equals("empate"));
        System.out.println("El ganador es: " + resultado);

        //System.out.println(hayGanador(mov1, mov2));
        /*if (resultado.equals("empate")){
            System.out.println("Hubo empate!");
        } else {
            System.out.println("El ganador es: " + resultado);
        }*/



    }
    private static void jugadorVsMaquina() {
        String resultado;

        do{
            String mov1 = verificacion(jugador1);
            String mov2 = "";

            System.out.println("---------------------------------------");
            System.out.println("Es el turno del Sistema");
            System.out.println("La maquina esta pensando su gran jugada...");

            int numMaquina = random.nextInt(3);
            switch (numMaquina) {
                case 0 -> mov2 = "piedra";
                case 1 -> mov2 = "papel";
                default -> mov2 = "tijera";
            }
            System.out.println("\nLa Maquina eligio: " + mov2);
            System.out.println("-----------------------------------");

            resultado = hayGanador(mov1,mov2);

            if(resultado.equals("empate")){
                System.out.println("Hubo empate!");
                System.out.println("---------------------------------------");
            }
        } while (resultado.equals("empate"));

        System.out.println("El ganador es: " + resultado);

    }
    public static String verificacion(String jugador){
        System.out.println("Es el turno de " + " | " + jugador + " | ");
        System.out.println("Por favor, elige: PIEDRA, PAPEL o TIJERA");

        jugada = sc.next().toLowerCase();

        while (!jugada.equals("piedra") && !jugada.equals("tijera") && !jugada.equals("papel")){

            System.out.println("⚠ Opcion invalida, por favor escriba correctamente..\n Elige: PIEDRA, PAPEL o TIJERA");
            jugada = sc.next().toLowerCase();
        }
        return jugada;
    }
    public static String hayGanador(String mov1, String mov2) {
        if (mov1.equals(mov2)){
            return "empate";
        }

        return switch (mov1){
            case "piedra" -> (mov2.equals("tijera") ? jugador1 : jugador2);
            case "papel"  -> (mov2.equals("piedra") ? jugador1 : jugador2);
            case "tijera" -> (mov2.equals("papel") ? jugador1 : jugador2);
            default -> "jugador2";
        };
    }

    public static boolean jugarDeNuevo() {


        int seguirONo;
        System.out.println("-----------------------------------------");
        System.out.println("Deseas seguir jugando?");
        System.out.println("1. Si \n2. No, volver al menu principal ");
        while(!sc.hasNextInt()) {
            System.out.println("⚠ Por favor, ingresa 1 (Si) o 2 (No)...");
            sc.next();}
        seguirONo = sc.nextInt();

        while (seguirONo != 1 && seguirONo !=2) {
            System.out.println(" ⚠ Elige entre 1 (si) o 2 (no)..");

            while(!sc.hasNextInt()) {
                System.out.println("Ingresa un numero");
                sc.next();
            }
            seguirONo = sc.nextInt();
        }
        return seguirONo == 1;
    }
}
