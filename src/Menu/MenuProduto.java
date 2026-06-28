package Menu;


import Classes.Produto;

import java.util.ArrayList;

public class MenuProduto {
    public static ArrayList<Produto> produtos = new ArrayList<>();
    public static void serviceProduto() {
            int opcao = 0;
            do {
                System.out.println("Menu Produto");
                System.out.println("1 - Adicionar");
                System.out.println("2 - Editar");
                System.out.println("3 - Listar");
                System.out.println("4 - Remover");
                System.out.println("0 - Sair");
                opcao = Integer.parseInt(IO.readln("Opção desejada: "));

                switch (opcao) {
                    case 1:
                        adicionarProduto();
                        break;
                    case 2:
                        editarProduto();
                        break;
                    case 3:
                        listarProduto();
                        break;
                    case 4:
                        removerProduto();
                        break;
                    case 0:
                        break;
                    default:
                        System.out.println("Opção inválida!");
                        break;
                }
            } while (opcao != 0);
        }
        public static void adicionarProduto() {
            String nome = IO.readln("Digite o nome do produto: ");
            int id = Integer.parseInt(IO.readln("Digite o id do produto: "));
            double preco = Double.parseDouble(IO.readln("Digite o preço do produto: "));
            Produto produto = new Produto(nome, id, preco);
            produtos.add(produto);
        }

        public static void listarProduto() {
            for (int i = 0; i <produtos.size(); i++) {
                System.out.println(i + " " + produtos.get(i).toString());
            }
        }

        public static void editarProduto() {
            listarProduto();
            int indice = Integer.parseInt(IO.readln("Digite o índice do produto que deseja editar: "));
            produtos.get(indice).setNome(IO.readln("Digite o novo nome do produto: "));
            produtos.get(indice).setPreco(Double.parseDouble(IO.readln("Digite o novo preço do produto: ")));
            produtos.get(indice).setId(Integer.parseInt(IO.readln("Digite o novo ID do produto: ")));
        }

        public static void removerProduto() {
            listarProduto();
            int indice = Integer.parseInt(IO.readln("Digite o índice do produto que deseja remover: "));
            produtos.remove(indice);
        }
    }

