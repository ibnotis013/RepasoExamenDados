package dados;

import java.util.Scanner;

public class principal {
   static String[] tirada = new String[5];

    public static void main(String[] args) {
        //aqui codificamos lo que ocurre en la partida
        System.out.println("Partida iniciada");
        System.out.println("Para tirar los dados pulsa 'T'");
        Scanner sc = new Scanner(System.in);
        if (sc.next().equalsIgnoreCase("T")) {
            //tiramos los dados
            for (int i = 0; i < 5; i++) {
                System.out.println("Dado número " + (i + 1) + " es: ");
                tirada[i] = dados.traducirNumero(dados.tirarDado());
                System.out.println(tirada[i]);

            }
                String jugada = dados.getNombreJugada(dados.valorRepeticiones(tirada));
                String numero = dados.traducirNumero(dados.tirarDado());
                if (!jugada.equalsIgnoreCase("Violin")) {
                    System.out.println("HAS SACADO " + jugada + "!!!!!!!");
                } else if (jugada.equalsIgnoreCase("Violin") && (dados.tirarDado() == 1)&& (dados.tirarDado() != 6)) {
                    System.out.println("Sacaste una escalera mayor");
                } else if (jugada.equalsIgnoreCase("Violin") && (dados.tirarDado() == 6) && (dados.tirarDado() != 1)) {
                    System.out.println("Sacaste una escalera menor");
                } else {
                    System.out.println("Sacaste un violin");
                }
            }
        }
    }
