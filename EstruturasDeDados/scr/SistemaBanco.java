import java.util.Scanner;

public class SistemaBanco {
    
    private static int numeroSenha = 100; 

    private static String gerarNovaSenha() {
        return "A" + (++numeroSenha);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Fila filaDeClientes = new Fila();
        int opcao;

        System.out.println("----------------------------------------------");
        System.out.println("🏦 Sistema de Gerenciamento de Senhas Bancárias");
        System.out.println("----------------------------------------------");

        do {
            System.out.println("\n--- Menu ---");
            System.out.println("1. Adicionar Cliente na Fila (Nova Senha)");
            System.out.println("2. Chamar Próximo Cliente (Atendimento)");
            System.out.println("3. Mostrar Próximo Cliente a Ser Atendido");
            System.out.println("4. Mostrar Quantidade de Clientes Aguardando");
            System.out.println("5. Sair");
            System.out.print("Escolha uma opção: ");

            if (scanner.hasNextInt()) {
                opcao = scanner.nextInt();
                scanner.nextLine();
            } else {
                System.out.println("\n Opção inválida. Por favor, digite um número.");
                scanner.nextLine(); 
                opcao = 0; 
            }

            try {
                switch (opcao) {
                    case 1:
                        
                        String novaSenha = gerarNovaSenha();
                        filaDeClientes.enfileirar(novaSenha);
                        break;

                    case 2:
                        
                        String senhaAtendida = filaDeClientes.desenfileirar();
                        System.out.println("\n Chamando cliente: **SENHA " + senhaAtendida + "** - Por favor, dirija-se ao caixa.");
                        break;

                    case 3:
                       
                        System.out.println("\n Próximo cliente na fila (senha): **" + filaDeClientes.frente() + "**");
                        break;

                    case 4:
                        
                        System.out.println("\n Clientes aguardando: **" + filaDeClientes.tamanho() + "**");
                        break;

                    case 5:
                        System.out.println("\nSaindo do Sistema. Obrigado!");
                        break;

                    default:
                        if(opcao != 0) {
                            System.out.println("\n Opção desconhecida. Tente novamente.");
                        }
                        break;
                }
            } catch (RuntimeException e) {
                
                System.err.println("\n❌ ERRO: " + e.getMessage());
            }

        } while (opcao != 5);

        scanner.close();
    }
}