package FestivalMusica;

import java.io.*;
import java.util.Arrays;
import java.util.Scanner;

public class BibliotecaFuncoes {
    /**
     * Função que cria um menu com uma moldura no título e nas opções
     * @param titulo É o título do menu
     * @param opcoes É um array que contém as opções do menu
     * @param rodape É o texto que é mostrado no rodapé do menu
     * @return É o número da opção escolhida
     */
    public static String criarMenu(String titulo, String[] opcoes, String rodape) {
        // Importa o Scanner para ler a opção escolhida pelo utilizador
        Scanner input = new Scanner(System.in);

        // Declara as variáveis
        String escolha_utilizador;
        int maior_opcao = 0, contador = 1;

        // Verifica qual das opções possui o maior tamanho
        for (int i = 0; i < opcoes.length; i++) {
            //System.out.println(maior_opcao + opcoes[i] + opcoes[i].length());
            if (opcoes[i].length() > maior_opcao) {
                maior_opcao = opcoes[i].length();
            }
        }

        //System.out.println(maior_opcao + "    " + Math.abs(maior_opcao - titulo.length()));
        // Imprime a linha superior da moldura do título do menu
        System.out.println("+" + "-".repeat(titulo.length() + 2) + "+");

        // Imprime as barras laterais da moldura do título e o título do menu
        System.out.println("| " + titulo + " |");

        // Imprime a linha inferior do título do menu
        if (titulo.length() <= (maior_opcao + 3)) {
            // Se o tamamanho do título do menu for menor ou igual ao tamanho da maior opção a ser escolhida
            System.out.println("+" + "-".repeat(titulo.length() + 2) + "+" + "-".repeat((maior_opcao + 6) - (titulo.length() + 4)) + "+");
        } else {
            // Se o tamamanho do título do menu for maior do que o tamanho da maior opção a ser escolhida
            System.out.println("+" + "-".repeat(maior_opcao + 5) + "+" + "-".repeat(titulo.length() - (maior_opcao + 4)) + "+");
        }

        // Imprime a linha inferior da moldura do título do menu
        //System.out.println("+" + "-".repeat(titulo.length() + 2) + "+" + "-".repeat(Math.abs(maior + 3 - titulo.length() + 2)) + "+");

        // Imprime as barras laterias da moldura e as oções do menu uma a uma
        for (int indice = 0; indice < (opcoes.length - 1); indice++) {
            System.out.println("| " + contador + ". " + opcoes[indice] + " ".repeat(maior_opcao - opcoes[indice].length() + 1) + "|");
            contador++;
        }

        // Imprime a última opção do menu separada porque a mesma está relacionada ao número 0
        System.out.println("| 0. " + opcoes[opcoes.length - 1] + " ".repeat(maior_opcao - opcoes[opcoes.length - 1].length() + 1) + "|");

        // Imprime a última linha  da moldura
        System.out.println("+" + "-".repeat(maior_opcao + 5) + "+\n");

        // Imprima o texto do rodapé do menu
        System.out.print(rodape);

        // Obtém a escolha do utilizador
        escolha_utilizador = input.next();

        return escolha_utilizador;
    }


    /**
     * Procedimento que limpa a consola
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
     * Procedimento que trava o programa e só segue se o utilizador premir a tecla <Enter>
     */
    public static void avancarComEnter() {
        // Importa o Scanner
        Scanner input = new Scanner(System.in);

        System.out.print("Por favor prima <Enter> para continuar...");
        input.nextLine();
    }


    /**
     * Procedimento que mostra a interface de apresentação do programa
     * @throws FileNotFoundException
     */
    public static void apresentacao() throws FileNotFoundException {
        System.out.println("\n*** Bem vindo(a) ao programa ***");
        imprimirFicheiro("MateriaisReferencia/Apresentacao.txt", true);
        System.out.println();
    }


    /**
     * Procedimento que mostra a interface de pós-encerramento do programa com os créditos do programador
     * @throws FileNotFoundException
     */
    public static void copyRight() throws FileNotFoundException {
        System.out.println("*** Obrigado por utilizar o programa CodeFest ***\n");
        imprimirFicheiro("MateriaisReferencia/Meu_Festival_Copyright.txt", true);
    }


    /**
     * Função que conta as linhas do conteúdo de um ficheiro
     * @param caminho_ficheiro Caminho do ficheiro a ser lido
     * @param cabecalho Se true, inclui o cabeçalho na contagem de linhas, se false, exclui o cabeçalho da contagem de linhas
     * @return O número de linhas do conteúdo do ficheiro
     * @throws FileNotFoundException
     */
    public static int contarLinhas(String caminho_ficheiro, boolean cabecalho) throws FileNotFoundException {
        try {
            // Declara o caminho do ficheiro a ser lido
            File ficheiro = new File(caminho_ficheiro);

            // Importa o Scanner para ler o ficheiro
            Scanner leitor = new Scanner(ficheiro);

            // Declara as variáveis
            String linha;
            int numero_linhas = 0;

            // Salta a linha do cabeçalho se o argumento com_cabecalho for false
            if (!cabecalho) {
                leitor.nextLine();
            }

            // Conta o número de linhas do ficheiro
            while (leitor.hasNextLine()) {
                linha = leitor.nextLine();
                //System.out.println(linha);
                numero_linhas++;

            }
            // Fecha o ficheiro
            leitor.close();

            return numero_linhas;
        } catch (Exception erro) {
            System.out.println("\n*** Ocorreu o erro: " + erro + " ***\nPor favor entra em contacto via email:\ncodefest@gmail.com");
            return -1;
        }
        //System.out.println(numero_linhas);

    }


    /**
     * Função que conta o número de colunas do conteúdo de um ficheiro
     * @param caminho_ficheiro Caminho do ficheiro a ser lido
     * @param delimitador É o delimitador que seprara as colunas do ficheiro
     * @return O número de colunas do conteúdo do ficheiro
     * @throws FileNotFoundException
     */
    public static int contarColunas(String caminho_ficheiro, String delimitador) throws FileNotFoundException {
        // Declara o caminho do ficheiro a ser lido
        File ficheiro = new File(caminho_ficheiro);

        // Importa o Scanner para ler o ficheiro
        Scanner leitor = new Scanner(ficheiro);

        // Declara a variável linha e guarda a primeira linha do ficheiro na variável lihha
        String linha = leitor.nextLine();

        // Fecha o ficheiro
        leitor.close();

        // Declara o array vetor, divide o conteúdo da variável linha e guarda no array vetor
        String[] vetor = linha.split(delimitador);

        return vetor.length;
    }


    /**
     * Função que transfere o conteúdo de um ficheiro para uma matriz
     * @param caminho_ficheiro É o caminho do ficheiro a ser lido
     * @param cabecalho Se true, inclui o cabeçalho na contagem de linhas, se false, exclui o cabeçalho da contagem de linhas
     * @return A matriz que contém o conteúdo do ficheiro
     * @throws FileNotFoundException
     */
    public static String[][] guardarFicheiroNaMatriz(String caminho_ficheiro, boolean cabecalho) throws FileNotFoundException {
        // Declara o caminho do ficheiro a ser lido
        File ficheiro = new File(caminho_ficheiro);

        // Importa o Scanner para ler o ficheiro
        Scanner leitor = new Scanner(ficheiro);

        // Declara as variáveis
        int total_linhas = contarLinhas(caminho_ficheiro, cabecalho), total_colunas = contarColunas(caminho_ficheiro, ";");

        // Declara a matriz que guarda o conteúdo do ficheiro csv
        String[][] matriz = new String[total_linhas][total_colunas];

        // Salta a linha do cabeçalho se o argumento com_cabecalho for false
        if (!cabecalho) {
            leitor.nextLine();
        }

        // Transfere o conteúdo do ficheiro para uma matriz
        int l = 0;
        while (leitor.hasNextLine()) {
            // Guarda o conteúdo de uma linha na variável linha
            String linha = leitor.nextLine();

            // Divide o conteúdo da variável linha e guarda no array vetor
            String[] vetor = linha.split(";");

            // Guarda o conteúdo do array vetor na matriz
            for (int c = 0; c < total_colunas; c++) {
                matriz[l][c] = vetor[c];
            }
            l++;
        }
        // Fecha o ficheiro
        leitor.close();

        return matriz;
    }


    /**
     * Função que imprime no ecrã o conteúdo de um ficheiro se recorrer a uma matriz
     * @param caminho É o caminho do ficheiro
     * @param cabecalho Se true, imprime o cabeçalho, se false, não imprime o cabeçalho
     * @throws FileNotFoundException
     */
    public static void imprimirFicheiro(String caminho, boolean cabecalho) throws FileNotFoundException {
        // Utilizei o try... catch... para validar a existência do ficheiro
        try {
            // Guarda o conteúdo do ficheiro na variável ficheiro
            File ficheiro = new File(caminho);

            // Importa o Scanner para ler o ficheiro
            Scanner leitor = new Scanner(ficheiro);

            // Salta a linha do cabeçalho se o argumento com_cabecalho for false
            if (!cabecalho) {
                leitor.nextLine();
            }

            // Imrpime no ecrã linha por linha do ficheiro
            while (leitor.hasNextLine()) {  // Faz o ciclo enquanto houver uma linha

                // Declara a variável linha e guarda o conteúdo de uma linha do ficheiro na variável linha
                String linha = leitor.nextLine();

                // Imprime a linha
                System.out.println(linha);
            }
        } catch (Exception erro) {
            // Emite um aviso de erro e imprime o erro
            System.out.println("\n*** Ocorreu o erro: " + erro + " ***\n\nPor favor entra em contacto via email: codefest@gmail.com");
        }
    }


    /**
     * É a função que valida o acesso dos administradores através de  um utilizador e uma palavra-passe
     * @param utilizador É o utilizador
     * @param password É a palavra-passe do utilizador
     * @return True se o utilizador foi validado ou false se o utilizador não foi validado
     * @throws FileNotFoundException
     */
    public static boolean validarAcessoAdmin(String utilizador, String password) throws FileNotFoundException {
        // Declara a variável matriz e usa a função guardarFicheiroNaMatriz para guardar o conteúdo do ficheiro na matriz
        String[][] matriz = guardarFicheiroNaMatriz("MateriaisReferencia/Festival_AdminLogin.csv", true);


        // Faz a validação do utilizador e da palavra-passe
        for (int i = 0; i < matriz.length; i++) {
            if (matriz[i][0].equals(utilizador) && matriz[i][1].equals(password)) {
                return true;
            }
        }
        return false;
    }


    /**
     * É o procedimento que cria o menu de funcionalidades de administrador
     * @throws FileNotFoundException
     */
    public static void menuFuncionalidadesAdmin() throws FileNotFoundException {
        limparConsola();

        // Declara a variável v que controla o ciclo do do {...} while()
        boolean v = true;
        do {

            // Declara o array que contém as opções de funcionalidades de administrador
            String[] opcoes = {
                    "Consultar Ficheiros",
                    "Total de Bilhetes Vendidos",
                    "Pesquisa de Festivaleiro",
                    "Bilhete Mais Caro",
                    "Melhores Festivaleiros",
                    "Pesquisa de Bilhetes por Dia",
                    "Receita por Tipo de Bilhete",
                    "Receita por Dia do Festival",
                    "Voltar ao Menu Anterior"
            };

            String opcao = criarMenu("Menu de Administrador", opcoes, "Insira o número da opção e prima <Enter>: ");

            switch (opcao) {
                case "0": {  // Volta para o menu anterior
                    limparConsola();
                    v = false;
                }
                break;
                case "1": {  // Consultar bilhetes
                    limparConsola();

                    // Invoca a função de consulta de ficheiros
                    menuConsultarFicheiros();
                }
                break;
                case "2": {  // Total de bilhetes vendidos e o valor total faturado
                    limparConsola();

                    // Declara as variáveis
                    int total_bilhetes_vendidos = contarLinhas("MateriaisReferencia/Festival_Bilhetes.csv", false);
                    String[][] matriz = guardarFicheiroNaMatriz("MateriaisReferencia/Festival_Bilhetes.csv", false);
                    double valor_total_faturado = 0;

                    // Calcula o valor total faturado
                    for (int i = 0; i < matriz.length; i++) {
                        valor_total_faturado += Double.parseDouble(matriz[i][7]);
                    }

                    // Imprime os resultados
                    System.out.println("> Total de bilhetes vendidos: " + total_bilhetes_vendidos);
                    System.out.println("> Valor total faturado......: " + String.format("%.2f", valor_total_faturado) + "\n");

                    avancarComEnter();
                    limparConsola();
                }
                break;
                case "3": {  // Pesquisa de Festivaleiro
                    limparConsola();

                    // Importa o Scanner para ler o input do utilizador
                    Scanner input = new Scanner(System.in);

                    // Declara as variáveis
                    String id_festivaleiro;
                    boolean encontrou = false;  // iniciado como false

                    // Solicita o ID do Festivaleiro
                    System.out.print("* Por favor informe o Id do festivaleiro: ");
                    id_festivaleiro = input.next();

                    // Guarda o conteúdo do ficheiro Festival_Bilhetes.cvs na matriz
                    String[][] matriz = guardarFicheiroNaMatriz("MateriaisReferencia/Festival_Bilhetes.csv", false);

                    for (int i = 0; i < matriz.length; i++) {
                        // Imprime as informações do Festivaleiro consoante o ID inserido pelo utilizador
                        if (matriz[i][1].equals(id_festivaleiro)) {
                            if (!encontrou) {  // Variável booleana que limita a impressão das informações do Festivaleiro apenas uma vez
                                limparConsola();
                                System.out.println("*** Festivaleiro Encontrado ***\n");
                                System.out.println("> Id......: " + matriz[i][1]);
                                System.out.println("> Nome....: " + matriz[i][2]);
                                System.out.println("> Contacto: " + matriz[i][3]);
                                System.out.println("> Email...: " + matriz[i][4] + "\n");
                                System.out.println(">>> Bilhetes <<<");

                                // Altera o valor da variável booleana para true uma vez que o ID do Festivaleiro foi encontrado
                                encontrou = true;
                            }

                            // Imprime todos os bilhetes que o Festivaleiro em questtão comprou
                            System.out.println("> " + matriz[i][0] + " | " + matriz[i][5] + " | " + matriz[i][7]);
                        }
                    }
                    if (!encontrou) {  // Entra neste if se não encontrou o ID do Festivaleiro
                        System.out.println("\n*** Festivaleiro não encontrado ***");
                    }
                    System.out.println();
                    avancarComEnter();
                    limparConsola();
                }
                break;
                case "4": {  // Consultar Bilhete mais caro
                    limparConsola();

                    // Declara a matriz que guarda o conteúdo do ficheiro Festival_Bilhetes.csv
                    String[][] matriz = guardarFicheiroNaMatriz("MateriaisReferencia/Festival_Bilhetes.csv", false);

                    double maior = 0;
                    String dia = "", tipo_bilhete = "";

                    // Pesquisa o bilhete mais caro
                    for (int i = 1; i < matriz.length; i++) {
                        if (Double.parseDouble(matriz[i][7]) > maior) {
                            dia = matriz[i][5];
                            tipo_bilhete = matriz[i][6];
                            maior = Double.parseDouble(matriz[i][7]);
                        }
                    }

                    // Apresenta o resultado
                    System.out.println(">>> Bilhete(s) mais Caro(s) <<<");

                    System.out.println("> Dia............: " + dia);
                    System.out.println("> Tipo de bilhete: " + tipo_bilhete);
                    System.out.println("> Valor..........: " + String.format("%.2f", Double.parseDouble(maior + "\n")));

                    // utilizei for para verificar se há outros bilhetes com o mesmo valor mas em dias diferentes e com tipos diferentes
                    for (int linha = 0; linha < matriz.length; linha++) {
                        //if (Double.parseDouble(matriz[linha][7]) == maior) {
                        if (!(matriz[linha][5].equals(dia)) && !(matriz[linha][6].equals(tipo_bilhete)) && Double.parseDouble(matriz[linha][7]) == maior) {
                            System.out.println("> Dia............: " + matriz[linha][5]);
                            System.out.println("> Tipo de bilhete: " + matriz[linha][6]);
                            System.out.println("> Valor..........: " + String.format("%.2f", Double.parseDouble(matriz[linha][7])) + "\n");
                            //break;
                        }
                    }
                    avancarComEnter();
                    limparConsola();
                }
                break;
                case "5": {  // Consultar melhor(es) Festivaleiro(s)
                    limparConsola();

                    // Declara as variáveis
                    String[][] matriz = guardarFicheiroNaMatriz("MateriaisReferencia/Festival_Bilhetes.csv", false);
                    String melhor_festivaleiro = "";  // Guarda o ID do melhor Festivaleiro
                    int menor_id = Integer.parseInt(matriz[0][1]), l = 0, maior_id = 0;
                    double total = 0, maior_valor = 0;

                    // Verifica qual é o maior ID e será utilizado abaixo como parâmetro do número de linhas da matriz que guarda os IDs e oa valores totais
                    for (int i = 0; i < matriz.length; i++) {
                        if (Integer.parseInt(matriz[i][1]) > maior_id) {
                            maior_id = Integer.parseInt(matriz[i][1]);
                        }
                    }

                    // Verifica qual é o menor ID para certificar-se que o primeiro elemento da matriz_soma será o ID inicial
                    for (int i = 0; i < matriz.length; i++) {
                        if (Integer.parseInt(matriz[i][1]) < menor_id) {
                            menor_id = Integer.parseInt(matriz[i][1]);
                        }
                    }

                    String[][] matriz_soma = new String[maior_id][2];  // Matriz que guarda o ID e o valor total gasto de cada Festivaleiro

                    matriz_soma[0][0] = Integer.toString(menor_id);  // Guarda o primeiro ID na posição [0][0] na matriz_soma

                    // Cria uma matriz que contém o ID do Festivaleiro e o seu respetivo valor total gasto
                    for (int i = 0; i < matriz.length; i++) {
                        for (int j = 0; j < matriz.length; j++) {
                            if (matriz[j][1].equals(Integer.toString(menor_id))) {
                                matriz_soma[l][0] = matriz[j][1];
                                total += Double.parseDouble(matriz[j][7]);
                                matriz_soma[l][1] = Double.toString(total);
                            }
                        }
                        l++;
                        menor_id++;
                        total = 0;
                    }

                    // Verifica qual é o maior valor total gasto, guarda este valor na variável maior_valor e guarda o respetivo ID na variável melhor_festivaleiro
                    for (int i = 0; i < matriz_soma.length; i++) {
                        if (matriz_soma[i][1] != null && Double.parseDouble(matriz_soma[i][1]) > maior_valor) {
                            maior_valor = Double.parseDouble(matriz_soma[i][1]);
                            melhor_festivaleiro = matriz_soma[i][0];
                        }
                    }

                    System.out.println(">>> Melhor(es) Fetivaleiro(s) <<<");

                    // Verifica qual é o número da linha do melhor festivaleiro e guarda na variável linha_melhor_festivaleiro
                    int linha_melhor_festivaleiro = 0;
                    while (!matriz[linha_melhor_festivaleiro][1].equals(melhor_festivaleiro)) {
                        linha_melhor_festivaleiro++;
                    }

                    // Apresenta o resultado
                    System.out.println("> ID...............: " + melhor_festivaleiro);
                    System.out.println("> Nome.............: " + matriz[linha_melhor_festivaleiro][2]);
                    System.out.println("> Contacto.........: " + matriz[linha_melhor_festivaleiro][3]);
                    System.out.println("> Email............: " + matriz[linha_melhor_festivaleiro][4]);
                    System.out.println("> Valor total gasto: " + maior_valor + "\n");
                    System.out.println(">>> Lista de Bilhetes Comprados <<<");

                    for (int i = 0; i < matriz.length; i++) {
                        if (matriz[i][1].equals(melhor_festivaleiro)) {
                            System.out.println(matriz[i][0] + " | " + matriz[i][5] + " | " + matriz[i][6]);
                        }
                    }

                    System.out.println();
                    avancarComEnter();
                    limparConsola();
                }
                break;
                case "6": {  // Consultar Bilhetes por dia
                    limparConsola();

                    // Importa o Scanner para ler o dia da semana inserido pelo utilizador
                    Scanner input = new Scanner(System.in);

                    // Declara as variáveis
                    String dia;
                    boolean encontrou = false;  // Varável booleana que valida o dia da semana

                    // Solicita o dia da semana ao utilizador
                    System.out.print("* Por favor informe o dia da semana a pesquisar: ");
                    dia = input.next();

                    // Declara a variável que guarda o contéudo do ficheiro dentro de uma matriz
                    String[][] matriz = guardarFicheiroNaMatriz("MateriaisReferencia/Festival_Bilhetes.csv", false);

                    // Pesquisa ma matriz o dia da semana inserido pelo utilizador
                    for (int i = 0; i < matriz.length; i++) {
                        if (matriz[i][5].equalsIgnoreCase(dia)) {
                            if (!encontrou) {  // Se encontrou o dia da semana, entra aqui
                                limparConsola();

                                // Imprime os bilhetes do dia da semana inserido pelo utilizador
                                System.out.println("\n>>> Bilhetes para " + dia.toUpperCase() + " <<<");
                                encontrou = true;  // A variável encontrou assume o valor true
                            }
                            System.out.println("> " + matriz[i][0] + " | " + matriz[i][2] + " | " + matriz[i][3] + " | " + matriz[i][4] + " | " + matriz[i][6] + " | " + matriz[i][7]);
                        }
                    }
                    if (!encontrou) {  // Se não encontrou o dia da semana, entra aqui
                        System.out.println("\n*** Dia da semana não encontrado ***");
                    }
                    System.out.println();
                    avancarComEnter();
                    limparConsola();
                }
                break;
                case "7": {  // Consultar Receita por Tipo de Bilhete

                    limparConsola();

                    // Importa o Scanner para ler o tipo de bilhete inserido pelo utilizador
                    Scanner input = new Scanner(System.in);

                    // Declara as variáveis
                    String tipo_bilhete;
                    boolean encontrou = false;  // Varável booleana que valida a pesquisa do dia da semana

                    // Solicita o tipo de bilhete da semana ao utilizador
                    System.out.print("* Por favor informe o tipo de bilhete: ");
                    tipo_bilhete = input.next();

                    // Declara as variáveis
                    String[][] matriz = guardarFicheiroNaMatriz("MateriaisReferencia/Festival_Bilhetes.csv", false);
                    int quantidade_bilhetes_vendidos = 0;
                    double valor_total_faturado = 0;

                    // Faz a busca pelo dia da semana na matriz
                    for (int i = 0; i < matriz.length; i++) {
                        if (matriz[i][6].equalsIgnoreCase(tipo_bilhete)) {  // Se encontrou, entra aqui
                            encontrou = true;  // A varável encontrou assume o valor true
                            quantidade_bilhetes_vendidos++;
                            valor_total_faturado += Double.parseDouble(matriz[i][7]);
                        }
                    }
                    if (encontrou) {  // Se encontrou é igual a true, enta aqui
                        limparConsola();

                        // Imprime o que foi solicitado
                        System.out.println("\n> Tipo de bilhete................: " + tipo_bilhete.toUpperCase());
                        System.out.println("> Quantidade de bilhetes vendidos: " + quantidade_bilhetes_vendidos);
                        System.out.println("> Valor total faturado...........: " + String.format("%.2f", valor_total_faturado));
                    } else {
                        System.out.println("\n*** Tipo de bilhete não encontrado ***");
                    }
                    System.out.println();
                    avancarComEnter();
                    limparConsola();
                }
                break;
                case "8": {  // Consultar Receita por Dia do Festival
                    limparConsola();

                    // Declara as variáveis
                    String[][] matriz = guardarFicheiroNaMatriz("MateriaisReferencia/Festival_Bilhetes.csv", false);

                    // Array criada para imprimir o dia da semana neste ordem
                    String[] dias = {
                            "Sexta",
                            "Sábado",
                            "Domingo"
                    };

                    System.out.println(">>> Receita por Dia <<<");

                    // Imprime os dias da semana com os respetivos bilhetes vendidos
                    for (int i = 0; i < dias.length; i++) {  // Este ciclo for garante buscar os dias da semana na ordem do array dias
                        int quantidade_bilhetes_vendidos = 0;
                        double receita_total_dia = 0;
                        for (int j = 0; j < matriz.length; j++) {  // Este ciclo for garante calcular o totla de bilhetes vendidos associado ao dia
                            if (matriz[j][5].equalsIgnoreCase(dias[i])) {
                                quantidade_bilhetes_vendidos++;
                                receita_total_dia += Double.parseDouble(matriz[j][7]);
                            }
                        }

                        // Imprime o dia da semana com o respetivo total de bilhetes vendidos
                        System.out.println("> " + dias[i] + " | " + quantidade_bilhetes_vendidos + " bilhetes" + " | " + String.format("%.2f", receita_total_dia));
                    }
                    System.out.println();
                    avancarComEnter();
                    limparConsola();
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


    /**
     * É o procedimento que cria o menu de consultar ficheiros
     *
     * @throws FileNotFoundException
     */
    public static void menuConsultarFicheiros() throws FileNotFoundException {
        limparConsola();
        boolean v = true;
        do {

            // Declara o array opcoes que contém as oções de escolha de qual ficheiro será imprimido
            String[] opcoes = {
                    "Consultar Bilhetes",
                    "Consultar Cartaz",
                    "Consultar Logins",
                    "Consultar Quiz",
                    "Voltar ao Menu Anterior"
            };
            String opcao = criarMenu("Menu de Administrador", opcoes, "Insira o número da opção e prima <Enter>: ");
            switch (opcao) {
                case "0": {
                    limparConsola();
                    v = false;
                }
                break;
                case "1": {  // Consultar bilhetes
                    limparConsola();
                    System.out.println(">>> Bilhetes <<<\n");

                    // Declara a matriz que guarda o conteúdo do ficheiro Festival_Bilhetes.csv
                    String[][] matriz = guardarFicheiroNaMatriz("MateriaisReferencia/Festival_Bilhetes.csv", true);

                    // Invoca a função imprimirMatriz que imprime o conteúdo de uma matriz
                    imprimirMatriz(matriz);

                    System.out.println();
                    avancarComEnter();
                    limparConsola();
                }
                break;
                case "2": {  // Consultar Cartaz
                    limparConsola();
                    System.out.println(">>> Cartaz <<<\n");

                    // Declara a matriz que guarda o conteúdo do ficheiro Festival_Cartaz.csv
                    String[][] matriz = guardarFicheiroNaMatriz("MateriaisReferencia/Festival_Cartaz.csv", true);

                    imprimirMatriz(matriz);
                    System.out.println();
                    avancarComEnter();
                    limparConsola();
                }
                break;
                case "3": {  // Consultar Logins
                    limparConsola();
                    System.out.println(">>> Logins <<<\n");
                    String[][] matriz = guardarFicheiroNaMatriz("MateriaisReferencia/Festival_AdminLogin.csv", true);

                    // Invoca a função imprimirMatriz que imprime o conteúdo de uma matriz
                    imprimirMatriz(matriz);
                    System.out.println();

                    avancarComEnter();
                    limparConsola();
                }
                break;
                case "4": {  // Consultar Quiz
                    limparConsola();
                    System.out.println(">>> Quiz <<<\n");

                    // Declara a matriz que guarda o conteúdo do ficheiro Festival_Cartaz.csv
                    String[][] matriz = guardarFicheiroNaMatriz("MateriaisReferencia/Festival_Quiz.csv", true);

                    // Invoca a função imprimirMatriz que imprime o conteúdo de uma matriz
                    imprimirMatriz(matriz);

                    System.out.println();
                    avancarComEnter();
                    limparConsola();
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


    /**
     * É a função que imprime o conteúdo de uma matriz no ecrã
     * @param matriz É a matriz que a imprimir
     */
    public static void imprimirMatriz(String[][] matriz) {

        // A variável l referencia o número da lihha e a variável c referencia o número da coluna da matriz
        for (int l = 0; l < matriz.length; l++) {
            for (int c = 0; c < matriz[0].length; c++) {
                System.out.print(matriz[l][c] + " | ");
            }
            System.out.println();
        }
    }


    /**
     * É o procedimento que cria o menu de funcionalidades do festivaleiro
     * @throws IOException
     */
    public static void menuFuncionalidadesFestivaleiro() throws IOException {
        boolean v = true;
        do {
            // Declara o array que contém as opções de funcionalidades de Festivaleiro
            String[] opcoes = {
                    "Novo Registo",
                    "Procurar Lugar de Campismo",
                    "Imprimir Cartaz",
                    "Imprimir Palcos Gráficos",
                    "Imprimir Concerto Mais Longo",
                    "Imprimir Cartaz Por Dia",
                    "Imprimir Cartaz Por Género Musical",
                    "Quiz Muscial",
                    "Voltar ao Menu Anterior"
            };

            String opcao = criarMenu("Menu de Festivaleiro", opcoes, "Insira o número da opção e prima <Enter>: ");

            switch (opcao) {
                case "0": {
                    limparConsola();
                    v = false;
                }
                break;
                case "1": {  // Insere um novo registo de Festovaleiro
                    limparConsola();

                    // Importa o Sacnner para ler os dados inseridos pelo utilizador
                    Scanner input = new Scanner(System.in);

                    // Declara as variáveis
                    String festivaleiro_nome, festivaleiro_contacto, festivaleiro_email;

                    System.out.println("*** Registar Festivaleiro ***\n");
                    System.out.print("* Nome....: ");
                    festivaleiro_nome = input.nextLine();
                    System.out.print("* Contacto: ");
                    festivaleiro_contacto = input.next();
                    System.out.print("* Email...: ");
                    festivaleiro_email = input.next();

                     String resposta;
                     System.out.print("\nGuardar este registo (S/N)?");
                     resposta = input.next();

                     if (resposta.equalsIgnoreCase("s")) {
                         System.out.println("\nA guardar registo na base de dados...\n");

                         try {  // Validação de erros no processo de guardar os dados no fiheiro Festivaleiro.csv
                             FileWriter ficheiro = new FileWriter("BaseDados/Festivaleiro.csv", true);
                             PrintWriter impressora = new PrintWriter(ficheiro);

                             impressora.println(festivaleiro_nome + ";" + festivaleiro_contacto + ";" + festivaleiro_email);
                             ficheiro.close();

                             System.out.println("*** Festivaleiro guardado com sucesso ***\n");
                             System.out.println("> " + festivaleiro_nome + " | " + festivaleiro_contacto + " | " + festivaleiro_email + "\n");
                         }
                         catch (Exception erro) {
                             System.out.println("\n*** Ocorreu o erro: " + erro + " ***\nPor favor entra em contacto via email:\ncodefest@gmail.com");
                         }

                         avancarComEnter();
                     }

                     limparConsola();
                }
                break;
                case "2": {  // Procurar lugar de campismo
                    limparConsola();
                    System.out.println(">>> Lugares de campismo disponíveis <<<\n");

                    // Declara as variáveis
                    int numero = 1, numero_triangular = 1;

                    // Calcula a sequência de números triangulares entre 1 e 300 e divisíveis por 5
                    while (numero_triangular < 300) {
                        numero_triangular = (numero * (numero + 1)) / 2;
                        if (numero_triangular % 5 == 0) {
                            System.out.print(numero_triangular + " | ");
                        }
                        numero++;
                    }
                    System.out.println("\n");
                    avancarComEnter();
                    limparConsola();
                }
                break;
                case "3": {  // Imprimir cartaz
                    limparConsola();
                    System.out.println(">>> Impressão de Cartaz <<<\n");

                    // Declara a matriz que guarda o conteúdo do ficheiro Festival_Cartaz.csv
                    String[][] matriz = guardarFicheiroNaMatriz("MateriaisReferencia/Festival_Cartaz.csv", false);

                    // Imprime o primeiro nome do artista e o respetivo género musical do primeiro registo
                    System.out.println("> " + matriz[0][4] + " | " + matriz[0][5]);

                    // Imprime o resto dos artistas com o respetivo género musical sem duplicados
                    for (int i = 1; i < matriz.length; i++) {
                        if (!(matriz[i][4].equalsIgnoreCase(matriz[i - 1][4]))) {
                            System.out.println("> " + matriz[i][4] + " | " + matriz[i][5]);
                        }
                    }
                    System.out.println();
                    avancarComEnter();
                    limparConsola();
                }
                break;
                case "4": {  // Imprimir palcos gráficos
                    limparConsola();

                    // Declara o array com as oções dos palcos
                    String[] opcoes_palco = {
                            "Palco Main",
                            "Palco Java",
                            "Palco Commit",
                            "Voltar ao Menu Anterior"
                    };
                    boolean v_palco = true;
                    do {
                        String opcao_palco = criarMenu("Menu de Palcos", opcoes_palco, "Insira o número da opção e prima <Enter>: ");
                        switch (opcao_palco) {
                            case "0": {
                                limparConsola();
                                v_palco = false;
                            }
                            break;
                            case "1": {  // Palco Main
                                limparConsola();

                                // Invoca a fução imprimirFicheiro que imprime o conteúdo de um ficheiro diretamente
                                imprimirFicheiro("MateriaisReferencia/Palco_Main.txt", true);

                                System.out.println();
                                avancarComEnter();
                                limparConsola();
                            }
                            break;
                            case "2": {  // Palco Java
                                limparConsola();
                                // Invoca a fução imprimirFicheiro que imprime o conteúdo de um ficheiro diretamente
                                imprimirFicheiro("MateriaisReferencia/Palco_Java.txt", true);

                                System.out.println();
                                avancarComEnter();
                                limparConsola();
                            }
                            break;
                            case "3": {  // Palco Commit
                                limparConsola();
                                // Invoca a fução imprimirFicheiro que imprime o conteúdo de um ficheiro diretamente
                                imprimirFicheiro("MateriaisReferencia/Palco_Commit.txt", true);

                                System.out.println();
                                avancarComEnter();
                                limparConsola();
                            }
                            break;
                            default: {
                                System.out.println("\n*** Opção inválida! ***\n");
                                avancarComEnter();
                                limparConsola();
                            }
                        }
                    } while (v_palco);
                }
                break;
                case "5": {  // Imprimir concerto(s) mais longo(s)
                    limparConsola();
                    // Declara a matriz que guarda o conteúdo do ficheiro Festival_Cartaz.csv
                    String[][] matriz = guardarFicheiroNaMatriz("MateriaisReferencia/Festival_Cartaz.csv", false);

                    // Declara as variáveis
                    boolean encontrou = false;  // Variável booleana que garante que o título deste case seja imprimido uma vez
                    int concerto_mais_longo = Integer.parseInt(matriz[0][6]);  // Inicia a variável com o primeiro valor da duração

                    // Verifica qual é a maior duração e guarda na variável conerto_mais_longo
                    for (int i = 0; i < matriz.length; i++) {
                        if (Integer.parseInt(matriz[i][6]) > concerto_mais_longo) {
                            concerto_mais_longo = Integer.parseInt(matriz[i][6]);
                        }
                    }

                    // Imprime o concerto mais longo, verifica se há outro bilhete com a mesma duração e imprime
                    for (int i = 0; i < matriz.length; i++) {
                        if (Integer.parseInt(matriz[i][6]) == concerto_mais_longo) {
                            if (!encontrou) {
                                System.out.println(">>> Concerto(s) Mais Longo(s) <<<\n");
                                encontrou = true;  // Se econtrou, a variável encontrou assume o valor true e não imprime novamente este título
                            }
                            System.out.println("> " + matriz[i][4] + " | " + matriz[i][1] + " | " + matriz[i][2] + " | " + matriz[i][3] + "| " + matriz[i][5] + " | " + matriz[i][6]);
                        }
                    }
                    System.out.println();
                    avancarComEnter();
                    limparConsola();
                }
                break;
                case "6": {  // Imprimir cartaz por dia
                    limparConsola();

                    // Importa o Scanner para ler o dia da semana
                    Scanner input = new Scanner(System.in);

                    // Declara as varáveis
                    String[][] matriz = guardarFicheiroNaMatriz("MateriaisReferencia/Festival_Cartaz.csv", false);
                    String dia;
                    boolean encontrou = false;  // Variável booleana que garante que o título deste case seja imprimido uma vez

                    // Solicita o dia da semana ao utilizador
                    System.out.print("* Por favor informe o dia da semana a pesquisar: ");
                    dia = input.next();

                    // Busca o dia da semana inserido pelo utilizador
                    for (int i = 0; i < matriz.length; i++) {
                        if (matriz[i][1].equalsIgnoreCase(dia)) {
                            if (!encontrou) {
                                limparConsola();
                                System.out.println(">>> Cartaz de " + dia.toUpperCase() + " <<<\n");
                                encontrou = true;  // Se econtrou, a variável encontrou assume o valor true e não imprime novamente este título
                            }
                            System.out.println("> " + matriz[i][2] + " | " + matriz[i][3] + " | " + matriz[i][4] + " | " + matriz[i][5] + "| " + matriz[i][6]);
                        }
                    }
                    if (!encontrou) {  // Se não, encontrou entra aqui
                        System.out.println("\n*** Dia da semana não econtrado ***");
                    }
                    System.out.println();
                    avancarComEnter();
                    limparConsola();
                }
                break;
                case "7": {  // Imprimir cartaz por género muscial
                    limparConsola();
                    Scanner input = new Scanner(System.in);
                    String[][] matriz = guardarFicheiroNaMatriz("MateriaisReferencia/Festival_Cartaz.csv", false);
                    String genero;
                    boolean encontrou = false;

                    System.out.print("* Por favor informe o género a pesquisar: ");
                    genero = input.next();

                    for (int i = 0; i < matriz.length; i++) {
                        if (matriz[i][5].equalsIgnoreCase(genero)) {
                            if (!encontrou) {
                                limparConsola();
                                System.out.println(">>> Concertos de " + genero.toUpperCase() + " <<<\n");
                                encontrou = true;
                            }
                            System.out.println("> " + matriz[i][4] + " | " + matriz[i][1] + " | " + matriz[i][2] + " | " + matriz[i][3] + "| " + matriz[i][6]);
                        }
                    }
                    if (!encontrou) {  // Se não econtrou, entra aqui
                        System.out.println("\n*** Género não econtrado ***");
                    }
                    System.out.println();
                    avancarComEnter();
                    limparConsola();
                }
                break;
                case "8": {  // Quiz musical

                    // Importa o Scanner para ler a entrada de dados
                    Scanner input = new Scanner(System.in);

                    // Declara as variáveis
                    int acertos = 0;  // Variável que conta o número de acertos
                    String[][] matriz = guardarFicheiroNaMatriz("MateriaisReferencia/Festival_Quiz.csv", false);

                    // Imprime pergunta por pergunta
                    for (int i = 0; i < matriz.length; i++) {
                        limparConsola();
                        System.out.println(">>> Quiz Musical <<<\n");
                        System.out.println("> Pergunta " + (i + 1) + ": " + matriz[i][0]);
                        System.out.println("1. " + matriz[i][1]);
                        System.out.println("2. " + matriz[i][2]);
                        System.out.println("3. " + matriz[i][3]);
                        System.out.println("4. " + matriz[i][4] + "\n");
                        String resposta;
                        System.out.print("* Resposta: ");
                        resposta = input.next();

                        // Valida a resposta do utilizador
                        if (resposta.equals(matriz[i][5])) {  // Se a resposta é correta, entra aqui
                            acertos++;  // Incrementa o número de acertos
                            System.out.println("\n*** Resposta correta! Muitos parabéns! ***\n");
                        } else {  // Se a resposta é incorreta ou se o utilizador insere um dado inváldo, entra aqui

                            // Valores inválidos são considerados resposta incorreta
                            System.out.println("\n*** Resposta incorreta ***\n");
                        }
                        avancarComEnter();
                    }
                    limparConsola();

                    // Imprime o resultado
                    System.out.println("\n*** Quiz terminado ***\n");
                    System.out.println("*** Você acertou " + acertos + " de " + matriz.length + " perguntas ***\n");
                    avancarComEnter();
                    limparConsola();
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


    /**
     * Função que cria a base de dados Festivaleiro.csv
     * @param camiho_ficheiro É o caminho do ficheiro festivaleiro.csv
     * @return True se a criação foi realizada com sucesso ou retorna false se houve algum erro
     * @throws IOException
     */
    public static void criarBaseDados(String camiho_ficheiro, String campos) throws IOException {

        // Cria a base de dados Festivaleiro.csv
        File base_dados = new File("BaseDados/Festivaleiro.csv");

        // Verifica se a base da dados existe
        if (!base_dados.exists()) {
            try {  // Faz a validação do processo de imprimir os dados na base de dados Festivaleiro.csv

                // Cria o ficheiro
                FileWriter ficheiro = new FileWriter(camiho_ficheiro);

                // Cria a impresora
                PrintWriter impressora = new PrintWriter(ficheiro);

                // Imprime os dados no ficheiro
                impressora.println(campos);

                // Fecha o ficheiro
                ficheiro.close();
            }
            catch (Exception erro) {  // Se ocorrer algum erro, entra aqui
                System.out.println("\n*** Ocorreu o erro: " + erro + " ***\nPor favor entra em contacto via email:\ncodefest@gmail.com\n");
            }
        }
    }

}
