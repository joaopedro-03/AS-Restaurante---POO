package Menu;

import Classes.Cliente;

import java.util.ArrayList;

public class MenuCliente {
    public static ArrayList<Cliente> clientes = new ArrayList<>();
    public static void serviceCliente() {
        int opcao = 0;
        do {
            System.out.println("Menu Cliente");
            System.out.println("1 - Adicionar");
            System.out.println("2 - Editar");
            System.out.println("3 - Listar");
            System.out.println("4 - Remover");
            System.out.println("0 - Sair");
            opcao = Integer.parseInt(IO.readln("Opção desejada: "));

            switch (opcao) {
                case 1:
                    adicionarCliente();
                    break;
                case 2:
                    editarCliente();
                    break;
                case 3:
                    listarCliente();
                    break;
                case 4:
                    removerCliente();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opção inválida!");
                    break;
            }
        } while (opcao != 0);
    }
    public static void adicionarCliente() {
        String nome = IO.readln("Digite o nome do cliente: ");
        String cpf = IO.readln("Digite o CPF do cliente: ");
        int id = Integer.parseInt(IO.readln("Digite o ID do cliente: "));
        String endereco = IO.readln("Digite o endereço do cliente: ");
        String telefone = IO.readln("Digite o telefone do cliente com DDD: ");
        Cliente cliente = new Cliente(nome, cpf, id, endereco, telefone);
        clientes.add(cliente);
    }

    public static void listarCliente() {
        for (int i = 0; i <clientes.size(); i++) {
            System.out.println(i + " " + clientes.get(i).toString());
        }
    }

    public static void editarCliente() {
        listarCliente();
        int indice = Integer.parseInt(IO.readln("Digite o índice do cliente que deseja editar: "));
        clientes.get(indice).setNome(IO.readln("Digite o novo nome do cliente: "));
        clientes.get(indice).setCpf(IO.readln("Digite o novo CPF do cliente: "));
        clientes.get(indice).setId(Integer.parseInt(IO.readln("Digite o novo ID do cliente: ")));
        clientes.get(indice).setEndereco(IO.readln("Digite o novo endereço do cliente: "));
        clientes.get(indice).setTelefone(IO.readln("Digite o novo telefone do cliente (com DDD): "));
    }

    public static void removerCliente() {
        listarCliente();
        int indice = Integer.parseInt(IO.readln("Digite o índice do cliente que deseja remover: "));
        clientes.remove(indice);
    }
 }
