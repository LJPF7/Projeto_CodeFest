package festival_de_musica;

import java.util.Scanner;

public class BibliotecaFuncoes {
    
    /**
     * Função que cria um menu com uma moldura e inclui os números das opções e a opção "0. Encerrar"
     * @param titulo É o título do menu
     * @param opcoes São as funcionalidades do programa
     * @param rodape É o texto que do rodapé do menu
     * @return A opção escolhida pelo utilizador
     */
    public static int criarMenu(String titulo, String[] opcoes, String rodape) {
        // Importa o Scanner
        Scanner input = new Scanner(System.in);

        // Declara as variáveis
        int opcao_escolhida, contador = 1;
        int maior = 0;

        System.out.println(opcoes[2].length());

        // Verifica qual opção tem o maior tamanho
        for (int i = 0; i < opcoes.length; i++) {
            if (opcoes[i].length() > maior) {
                maior = opcoes[i].length();
            }
        }

        // Imprime o título do menu
        System.out.println("*** " + titulo + " ***");

        // Imprime a primeira linha da moldura
        System.out.println("+" + "-".repeat(maior + 5) + "+");

        // Imprime as opções com as suas respetivas molduras laterais
        for (int indice = 0; indice < opcoes.length; indice++) {
            System.out.println("| " + contador + ". " + opcoes[indice] + " ".repeat(maior - opcoes[indice].length() + 1) + "|");
            contador++;
        }

        // Imprime a opção "0. Encerrar"
        System.out.print("| " + "0. Encerrar" + " ".repeat(maior - "0. Encerrar".length() + 4) + "|\n");
        
        // Imprime a última linha da moldura
        System.out.println("+" + "-".repeat(maior + 5) + "+\n");

        // Imprime o texto do rodapé do menu
        System.out.print(rodape + ": ");

        // Aguarda o utilizador escolher uma das opções e retorna a opção escolhida
        opcao_escolhida = input.nextInt();

        return opcao_escolhida;
    }


    /**
     * Procedimento que trava o programa e aguarda o utilizador premir <Enter> para continuar a correr o programa
     */
    public static void avancarEnter() {
        // Importa o Scanner
        Scanner input = new Scanner(System.in);

        // Trava o programa e aguarda o utilizador premir <Enter>
        System.out.print("Por favor prima <Enter> para continuar...");
        input.nextLine();
    }


    /**
     * Procedimento que limpa a consola usando o comando for()
     */
    public static void limparConsola() {
        // Importa o Scanner
        Scanner input = new Scanner(System.in);

        // Faz o for para "limpar" a consola
        for (int i = 0; i <= 70; i++) {
            System.out.println();
        }
    }


    /**
     * Procedimento que mostra o Copyright depois do encerramento do programa
     */
    public static void copyRight() {
        System.out.println("A encerrar...\n");
        System.out.println("*****************************************");
        System.out.println("*****************************************");
        System.out.println("*** Desenvolvido por Leandro Ferreira ***");
        System.out.println("*****************************************");
        System.out.println("*****************************************");

    }
}