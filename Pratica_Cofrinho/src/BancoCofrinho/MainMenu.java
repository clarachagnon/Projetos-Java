package BancoCofrinho;

import java.util.Scanner;

public class MainMenu {

    public static void main(String[] args) {
        Scanner inputUsuario = new Scanner(System.in);
        Cofrinho cofrinho = new Cofrinho();

        while (true) { //inicio do programa, o while faz o programa não dar erro caso tenha um desvio de fluxo

            System.out.println("\n🐷 Bem-vindo ao Banco Cofrinho!");
            System.out.println("");
            System.out.print("Escolha uma opção:\n"
            		+ "[1] - Adicionar moeda\n"
            		+ "[2] - Remover moeda\n"
            		+ "[3] - Listar moedas\n"
            		+ "[4] - Calcular conversões para Real\n"
            		+ "[0] - Encerrar\n");
            int escolhaUsuario = inputUsuario.nextInt();
            
            switch (escolhaUsuario) { // inciando um fluxo de escolhas com base no menu
                case 1: /* caso ele escolha a opção 1 do menu principal:
                			- escolhe a moeda
                			- digita um valor
                			- armazena o valor digitado pelo usuário e cria um objeto da classe
                			- entra um criterio de condição com base na moeda escolhida, cria um novo objeto de acordo com a moeda
                			selecionada e armazena essa informação na classe cofrinho (no metodo de adicionar moeda)
                */
                    System.out.println("Escolha a moeda para adicionar:");
                    System.out.println("[1] - Real");
                    System.out.println("[2] - Dólar");
                    System.out.println("[3] - Euro");
                    int tipo = inputUsuario.nextInt();

                    System.out.print("Digite o valor: ");
                    double valor = inputUsuario.nextDouble();

                    Moeda novaMoeda;
                    
                    if (tipo == 1) {
                    	novaMoeda = new Real(valor);
                    	cofrinho.adicionarMoeda(novaMoeda);
                        System.out.println("Sua morda foi adicionada no cofrinho!\n");
                    } else if (tipo == 2) {
                    	novaMoeda = new Dolar(valor);
                    	cofrinho.adicionarMoeda(novaMoeda);
                        System.out.println("Sua morda foi adicionada no cofrinho!\n");
                    } else if (tipo == 3) {
                    	novaMoeda = new Euro(valor);
                    	cofrinho.adicionarMoeda(novaMoeda);
                        System.out.println("Sua morda foi adicionada no cofrinho!\n");
                    } else {
                        System.out.println("Moeda inválida");
                    } break;

                case 2:
                	/* caso ele escolha a opção 2 do menu principal:
                	 	 - verifica se o cofrinho está vazio
                		 - o fluxo pede ao usuário para que digite a moeda que deseja removar
                		 - o valor digitado pelo usuario é armazenado em uma variavel e usado nas condições,
                		 com metodo de remoção
                	 */
                    cofrinho.listarMoedas();
                    System.out.print("Digite o índice da moeda a remover: ");
                    int indiceMoeda = inputUsuario.nextInt();

                    if (indiceMoeda >= 0 && indiceMoeda < cofrinho.tamanho()) {
                        cofrinho.removerMoeda(indiceMoeda);
                        System.out.println("Moeda removida com sucesso.\n");
                    } else {
                        System.out.println("Índice digitado inválido.");
                    } break;

                case 3:
                    cofrinho.listarMoedas();
                    break;

                case 4:
                    cofrinho.totalConvertido();
                    break;

                case 0:
                    System.out.println("🐷 Obrigado por usar o Banco Cofrinho!");
                    inputUsuario.close();
                    return;

                default:
                    System.out.println("Opção inválida. Tente novamente.\n");
            }
        }
    }
}