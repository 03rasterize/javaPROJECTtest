package org.example;
import javax.swing.*;

public class Main {
    /* A tener en cuenta
    |Jugadors vs Jugador| o  |Jugador vs Maquina|

    - Mostrar menú principal.
    - Leer y validar opciones.
    - Solicitar jugadas.
    - Generar jugada de la máquina.
    - Determinar el ganador.
    - Registrar la partida.
    - Mostrar historial.
    - Mostrar estadísticas.
    - Mostrar matriz de resultados.
    - Preguntar si desea continuar.
     */

    static String jugador1 = "";
    static String jugador2= "";
    static boolean esMaquina = false;
    //Para el historial
    static String[][] historial = new String[20][6];
    static String[][] resultados = new String[20][4];
    static int cantPartidas =0;


    public static void main(String[] args) {


        int opcion;


        do{
            opcion = mostrarMenuPrincipal();

            switch (opcion){
                case 1:
                    jugador1 = pedirNombre("Jugador1");
                    jugador2 = pedirNombre("Jugador2");
                    esMaquina = false;
                    jugarPartidas("Jugador vs Jugador");
                    break;
                case 2:
                    jugador1 = pedirNombre("Jugador1");
                    jugador2 = "Maquina";
                    esMaquina = true;
                    jugarPartidas("Jugador vs Maquina");
                    break;
                case 3:
                    mostrarResultados();
                    break;
                case 4:
                    JOptionPane.showMessageDialog(null,"Saliendo... Adios!!");
                    break;
            }

        }while (opcion != 4);

    }
    public static void jugarPartidas(String modo){
        if (cantPartidas > 0){
            int respuesta = JOptionPane.showConfirmDialog(
                    null, "OJO! Hay paritdas guardadas ya, queres iniciar una nueva sesion?", "Nueva Sesion",
                    JOptionPane.YES_NO_OPTION
            );
            if (respuesta == JOptionPane.YES_OPTION){
                reiniciarSesion();
            }else{
                return;
            }
        }
        do{
            if (cantPartidas >= 20){
                JOptionPane.showMessageDialog(null, "Limite alacanzado! 20 partidas jugadas");
                break;
            }
            jugarUnaPartida(modo);
        } while (cantPartidas < 20 && preguntarContinuar());

        if (cantPartidas > 0){
            mostrarEstadisticas();
            mostrarResultados();
        }

    }
    public static void jugarUnaPartida(String modo){
        String mov1, mov2, ganador;

        mov1 = pedirJugada(jugador1);

        if (esMaquina){
            mov2 = generarJugadaM();
            JOptionPane.showMessageDialog(null, "La Maquina eligio: " + mov2.toUpperCase());
        } else{
            mov2 = pedirJugada(jugador2);
        }

        ganador = hayGanador(mov1, mov2);

        registrarPartidaJugada(modo, mov1, mov2, ganador);

        String mensaje;

        if(ganador.equals("empate")){
            mensaje = "Empate! Los dos eligieron " + mov1.toUpperCase();
        } else {
            mensaje = "Ganador: " + ganador.toUpperCase();
        }
        JOptionPane.showMessageDialog(null, mensaje);
    }
    public static void reiniciarSesion(){
        for (int i =0; i < 20; i++){
            for (int j = 0; j < 6; j++){
                historial[i][j] = null;
            }
            for (int j = 0; j < 4; j++){
                resultados[i][j] = null;
            }
        } cantPartidas = 0;

        JOptionPane.showMessageDialog(null, "Sesion Reiniciada!");
    }
    public static int mostrarMenuPrincipal() {
        String entrada;
        int opcion = 0;

        String menu = """
                Bienvendio al juego de PIEDRA, PAPEL o TIJERA
                
                Elige tu modo de juego:
                
                1. Jugador vs Jugador
                2. Jugador vs Maquina
                3. Ver tabla de resultados
                4. Salir
                
                """;

        do {
            entrada = JOptionPane.showInputDialog(null,menu);
            if (entrada == null){
                return 4;
            }
            if (esNumero(entrada)){
                opcion = Integer.parseInt(entrada);
            } else {
                opcion = 0;
            }
            if (opcion < 1 || opcion > 4) {
                JOptionPane.showMessageDialog(null, "Opcion invalida, INGRESA 1, 2, 3 o 4");
            }

        } while (opcion < 1 || opcion > 4);

        return opcion;
    }


    public static String pedirNombre(String jugador) {
        String nombre;
        do{
            nombre = JOptionPane.showInputDialog(null, "Ingrese el nombre de " + jugador);

            if (nombre == null || nombre.trim().equals("")) {
                JOptionPane.showMessageDialog(null, "El nombre no puede estar vacio.");
            }
        } while (nombre == null || nombre.trim().equals(""));

        return nombre;
    }


    // Pedir la jygada al usuario
    public static String pedirJugada(String jugador){
        String jugada;
        boolean esValida;
        do{
            jugada = JOptionPane.showInputDialog(
                    null,
                    "Es el turno de " + jugador +  "\nElige PIEDRA, PAPEL o TIJERA:\n"
            );
            if (jugada == null){
                return null;


            }
            jugada = jugada.toLowerCase().trim();
            esValida = validarJugada(jugada);

            if (!esValida){
                JOptionPane.showMessageDialog(null, "Jugada INVALIDA! Escribe bien y elige entre PIEDRA, PAPEL o TIJERA");
            }
        }while (!esValida);


        return jugada;
    }



    public static boolean esNumero(String texto){
        if (texto == null || texto.equals("")){
            return false;
        }
        for (int i = 0; i < texto.length(); i++){
            if(!Character.isDigit(texto.charAt(i))){
                return false;
            }
        }
        return true;
    }

    public static boolean validarJugada(String jugada){
        if (jugada == null){
            return false;
        }
        return jugada.equals("piedra") || jugada.equals("papel") || jugada.equals("tijera");
    }


    public static String generarJugadaM(){
        int numMaquina = (int) (Math.random() * 3);

        return switch (numMaquina){
            case 0 -> "piedra";
            case 1 -> "papel";
            default -> "tijera";
        };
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


    public static boolean preguntarContinuar(){
        int respuesta = JOptionPane.showConfirmDialog(
                null,"Quieres jugar otra partida?","Continuar",
                JOptionPane.YES_NO_OPTION
        );
        return respuesta == JOptionPane.YES_OPTION;
    }

    //----------------------- parte 2

    public static void registrarPartidaJugada(String modo, String mov1, String mov2,
                                              String ganador){
        if(cantPartidas >= 20){
            return;}

        historial[cantPartidas][0] = modo;
        historial[cantPartidas][1] = jugador1;
        historial[cantPartidas][2] = jugador2;
        historial[cantPartidas][3] = mov1;
        historial[cantPartidas][4] = mov2;
        historial[cantPartidas][5] = ganador;

        resultados[cantPartidas][0] = String.valueOf(cantPartidas +1); //num de partidass
        resultados[cantPartidas][1] = mov1;
        resultados[cantPartidas][2] = mov2;
        resultados[cantPartidas][3] = ganador;

        cantPartidas++;

    }
    public static void mostrarEstadisticas(){

        if(cantPartidas == 0){
            JOptionPane.showMessageDialog(null, "No hay estadisticas porque todavia no se han jugado partidas");
            return;
        }

        int victoriasJugador1 = 0;
        int victoriasJugador2 = 0;
        int empates = 0;


        int contPiedra =0;
        int contPapel = 0;
        int contTijera = 0;

        for(int i =0; i < cantPartidas; i++){

            String ganador =  historial[i][5];

            if(ganador.equals("empate")){
                empates++;
            } else if (ganador.equals((jugador1))) {
                victoriasJugador1++;
            } else if (ganador.equals((jugador2))) {
                victoriasJugador2++;
            }
            //j1
            String jugada1 = historial[i][3];
            if (jugada1.equals("piedra")) contPiedra++;
            else if (jugada1.equals("papel")) contPapel++;
            else if (jugada1.equals("tijera")) contTijera++;
            //j2
            String jugada2 = historial[i][4];
            if (jugada2.equals("piedra")) contPiedra++;
            else if (jugada2.equals("papel")) contPapel++;
            else if (jugada2.equals("tijera")) contTijera++;
        }

        //CALCULO
        double porcentajeJ1 = Math.round((victoriasJugador1 * 100.0 / cantPartidas) * 100.0) / 100.0;
        double porcentajeJ2 = Math.round((victoriasJugador2 * 100.0 / cantPartidas) * 100.0) / 100.0;

        String jugadaMasUsada = jugadaMasUsada(contPiedra, contPapel, contTijera);

        // Representacion grafica no confundir:
        String mensaje = "ESTADÍSTICAS DEL JUEGO\n\n";

        mensaje += "Cantidad total de partidas: " + cantPartidas + "\n";
        mensaje += "Victorias de "+ jugador1 + ": " + victoriasJugador1 + "\n";
        mensaje += "Victorias de " +jugador2 + ": "+ victoriasJugador2 + "\n";
        mensaje += "Cantidad de empates: " + empates + "\n\n";

        mensaje += "Porcentaje de victorias del Jugador 1: " + porcentajeJ1+ "%\n";
        mensaje += "Porcentaje de victorias del Jugador 2 / Máquina: " + porcentajeJ2 + "%\n\n";

        mensaje += "Cantidad de veces que se usó piedra: " + contPiedra + "\n";
        mensaje += "Cantidad de veces que se usó papel: " + contPapel + "\n";
        mensaje += "Cantidad de veces que se usó tijera: " + contTijera + "\n\n";

        mensaje += "Jugada más utilizada: " + jugadaMasUsada.toUpperCase() + "\n\n";

        JOptionPane.showMessageDialog(null, mensaje,"Estadisticas", JOptionPane.INFORMATION_MESSAGE);
    }

    public static String jugadaMasUsada(int piedra, int papel, int tijera){
        int mayor = Math.max(piedra,  Math.max(papel, tijera));
        String resultado = "";

        if (piedra == mayor) resultado += "piedra";
        if (papel == mayor) resultado += "papel";
        if (tijera == mayor) resultado += "tijera";

        return resultado.trim();
    }

    public static void mostrarResultados() {
        if (cantPartidas == 0) {
            JOptionPane.showMessageDialog(null, "No se han jugado partidas aun :p");
            return;
        }

        String cuadro = "<html>" +
                "<h2>Tabla de resultados</h2>" +
                "<table border='1' cellpadding='6' cellspacing='0'>" +
                "<tr>" +
                "<th>Partida</th>" +
                "<th>Jugador 1</th>" +
                "<th>Jugada J1</th>" +
                "<th>Jugador 2 / Máquina</th>" +
                "<th>Jugada J2</th>" +
                "<th>Ganador</th>" +
                "</tr>";

        for (int i = 0; i < cantPartidas; i++) {
            cuadro += "<tr>";
            cuadro += "<td>" + (i + 1) + "</td>";
            cuadro += "<td>" + historial[i][1] + "</td>";
            cuadro += "<td>" + historial[i][3] + "</td>";
            cuadro += "<td>" + historial[i][2] + "</td>";
            cuadro += "<td>" + historial[i][4] + "</td>";
            cuadro += "<td>" + historial[i][5] + "</td>";
            cuadro += "</tr>";
        }
        cuadro += "</table></html>";

        JOptionPane.showMessageDialog(null, cuadro, "Historial de Partidas", JOptionPane.INFORMATION_MESSAGE);
    }
}

