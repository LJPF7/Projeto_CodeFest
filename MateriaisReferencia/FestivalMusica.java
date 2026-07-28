package festival_de_musica;

import java.util.Scanner;
import static BibliotecaFuncoes.*;

public class FestivalMusica {
    public static void main(String[] args) {
        // Importa o Scanner para ler as entradas do utilizador
        Scanner input = new Scanner(System.in);

        String[] opcoes = {"Inclusao", "Consulta", "Alteração"};

        int opcao = criarMenu("Menu Principal", opcoes, "Escolha uma opção:");
        System.out.println(opcao);
    }
}
