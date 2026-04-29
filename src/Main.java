public class Main {
    public static void main(String[] args) {

        String[] equipos = {"Colombia", "Portugal", "Rd_Congo", "Uzbekistan"};
        int[] goles = {2, 0, 2, -2};
        int[] puntos = {4, 2, 3, 0};
        int[] partidosjug = {1, 1, 1, 1};

        System.out.println("=========================== Fecha 1 ===========================");
        for (int i = 0; i < equipos.length; i++) {
            System.out.println("Equipo: " + equipos[i] + " | Goles: " + goles[i] + " | Puntos: " + puntos[i] + " | Partidosjugados: " + partidosjug[i]);
        }
        System.out.println("===============================================================");

        //Goles segunda fecha
        goles = new int[]{2, 0, 2, -4};//Goles segunda fecha
        puntos = new int[]{4, 2, 4, 0};//Puntos segunda fecha
        partidosjug = new int[]{2, 2, 2, 2};//Partidosjg segunda fecha

        System.out.println("=========================== Fecha 2 ===========================");
        for (int i = 0; i < equipos.length; i++) {
            System.out.println("Equipo: " + equipos[i] + " | Goles: " + goles[i] + " | Puntos: " + puntos[i] + " | Partidosjugados: " + partidosjug[i]);
        }
        System.out.println("===============================================================");

        //Tercera fecha
        goles = new int[]{0, 1, 4, -5};//Goles tercera fecha
        puntos = new int[]{4, 5, 7, 0};//Puntos tercera fecha
        partidosjug = new int[]{3, 3, 3, 3};//Partidosjg tercera fecha

        System.out.println("=========================== Fecha 3 ===========================");
        for (int i = 0; i < equipos.length; i++) {
            System.out.println("Equipo: " + equipos[i] + " | Goles: " + goles[i] + " | Puntos: " + puntos[i] + " | Partidosjugados: " + partidosjug[i]);
        }
        System.out.println("===============================================================");

    }
    public static void posiciones(String[] equipos, int[] goles, int[] puntos, int[] partidosjug){

    }



}