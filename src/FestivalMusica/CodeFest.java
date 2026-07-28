package FestivalMusica;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

import static FestivalMusica.BibliotecaFuncoes.*;


public class CodeFest {
    public static void main(String[] args) throws IOException {
        apresentacao();
        avancarComEnter();
        limparConsola();
        criarBaseDados("BaseDados/Festivaleiro.csv", "Nome;Contacto;Email");
        // Importa o Scanner para ler a opção escolhida pelo utilizador
        Scanner input = new Scanner(System.in);

        boolean v = true;
        do {
            // Declara o array que contém as opções usadas na função criarMenu()
            String[] opcoes = {
                    "Administrador",
                    "Festivaleiro",
                    "Encerrar"
            };

            // Declarei a variável opcao como String para validar a entrada de dados
            String opcao = criarMenu("Menu Principal", opcoes, "Insira o número da opção e prima <Enter>: ");

            switch (opcao) {
                case "0": {  // Encerra o programa
                    // Se o utilizador inserir 0 (zero), limpa a consola, mostra o Copyright e encerra o programa
                    limparConsola();
                    copyRight();
                    v = false;
                }
                break;
                case "1": {  // Acesso de Administrador
                    limparConsola();

                    // Declara as variáveis
                    String utilizador_inserido, password_inserido;

                    // Solicita o utilizador do e a palavra-passe do Administrador
                    System.out.print("* Utilizador: ");
                    utilizador_inserido = input.next();
                    System.out.print("* Palavra-passe: ");
                    password_inserido = input.next();

                    // Valida o acesso do administrador
                    if (validarAcessoAdmin(utilizador_inserido, password_inserido)) {
                        // Se verdadeiro, invoca a função do menu de funcionalidades de Administrador
                        menuFuncionalidadesAdmin();
                    }
                    else {
                        System.out.println("\n*** Palavra-passe inválida! Acesso negado! ***\n");
                        avancarComEnter();
                        limparConsola();
                    }
                }
                break;
                case "2": {  // Acede ao menu de funcionalidades de Festivaleiro
                    limparConsola();

                    // Invoca a função do menu de funcionalidades de Festivaleiro
                    menuFuncionalidadesFestivaleiro();
                }
                break;
                default: {
                    System.out.println("\n*** Opção inválida! ***\n");
                    avancarComEnter();
                    limparConsola();
                }
            }
        } while (v);
    }
}
