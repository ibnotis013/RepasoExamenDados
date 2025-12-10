package dados;

public class dados {

        public static int tirarDado(){
            return (int)(Math.random()*6)+1;
        }

        public static String traducirNumero(int numero){
            switch(numero){
                case 1:
                    return "NEGRO";
                case 2:
                    return "ROJO";
                case 3:
                    return "JOTA";
                case 4:
                    return "REINA";
                case 5:
                    return "REY";
                case 6:
                    return "AS";
                default:
                    return "ERROR";
            }
        }

        /*
         * Utilizo es método para contar el número de repeticiones de los String del Array
         * Entrada: el array con los String de la jugada
         * Salida: devuelve el número de repeticiones de cada String
         * */
        public static int valorRepeticiones(String[] arrayTirada){
            int contadorRepeticion = 0;
            for(int i = 0; i<arrayTirada.length ; i++){
                for(int j = 0; j<arrayTirada.length ; j++){
                    if (arrayTirada[j].equalsIgnoreCase(arrayTirada[i]) && (i != j) ){
                        contadorRepeticion++;
                    }
                }
            }
            return contadorRepeticion;
        }

        public static String getNombreJugada(int numRepeticiones){
            switch (numRepeticiones){
                case 2:
                    return "Pareja";
                case 4:
                    return "Doble pareja";
                case 6:
                    return "Trio";
                case 8:
                    return "Full House";
                case 12:
                    return "Poker";
                case 20:
                    return "Repoker";
                default:
                    return "Violin";
            }
        }
}

