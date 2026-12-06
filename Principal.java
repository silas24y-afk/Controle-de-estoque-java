import javax.swing.JOptionPane; // Classe que permite criar janelas simples para interação com o usuário.

public class Principal {

    private static final String[] PECAS = {"Calça", "Camiseta", "Jaqueta"};
    private static final String[] MARCAS = {"Nike", "Adidas", "New Balance"};
    private static final String[] TAMANHOS = {"P", "M", "G"};

    public static void main(String[] args) {

        ProdutoRepository dao = new ProdutoRepository();
        int opcao;

        do {
            opcao = lerOpcaoMenu();

            switch (opcao) {
                case 1:
                    cadastrarProduto(dao);
                    break;
                case 2:
                    pesquisarProduto(dao);
                    break;
                case 3:
                    atualizarNome(dao);
                    break;
                case 4:
                    atualizarPreco(dao);
                    break;
                case 5:
                    removerProduto(dao);
                    break;
                case 6:
                    listarProdutos(dao);
                    break;
                case 0:
                    JOptionPane.showMessageDialog(null, "Sistema encerrado.");
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Opção inválida!");
            }
        } while (opcao != 0);
    }

    // ---------- Menu ----------

    private static int lerOpcaoMenu() {
        String menu = "=== Estoque de Roupas ===\n\n"
                + "1 - Inserir Produto\n"
                + "2 - Pesquisar Produto\n"
                + "3 - Atualizar Nome\n"
                + "4 - Atualizar Preço\n"
                + "5 - Remover Produto\n"
                + "6 - Listar Produtos\n"
                + "0 - Sair";

        String entrada = JOptionPane.showInputDialog(menu);

        // Cancelar ou fechar a janela encerra o sistema
        if (entrada == null) {
            return 0;
        }

        try {
            return Integer.parseInt(entrada.trim());
        } catch (NumberFormatException e) {
            return -1; // cai no "Opção inválida"
        }
    }

    // ---------- Operações ----------

    private static void cadastrarProduto(ProdutoRepository dao) {

        String nome = lerNome("Nome:");
        if (nome == null) {
            return;
        }

        String peca = escolherOpcao("a Peça de Roupa", PECAS);
        if (peca == null) {
            return;
        }

        String marca = escolherOpcao("a Marca", MARCAS);
        if (marca == null) {
            return;
        }

        String tamanho = escolherOpcao("o Tamanho", TAMANHOS);
        if (tamanho == null) {
            return;
        }

        String cor = lerTexto("Cor:");
        if (cor == null) {
            return;
        }

        Double preco = lerPreco("Preço:");
        if (preco == null) {
            return;
        }

        Integer quantidade = lerInteiroPositivo("Quantidade:");
        if (quantidade == null) {
            return;
        }

        Produto produto = new Produto(nome, peca, marca, tamanho, cor, preco, quantidade);
        dao.inserir(produto);

        JOptionPane.showMessageDialog(null, "Produto cadastrado!\nID: " + produto.getId());
    }

    private static void pesquisarProduto(ProdutoRepository dao) {

        Integer id = lerInteiroPositivo("Digite o ID:");
        if (id == null) {
            return;
        }

        Produto encontrado = dao.pesquisar(new Produto(id));

        if (encontrado != null) {
            JOptionPane.showMessageDialog(null, encontrado.toString());
        } else {
            JOptionPane.showMessageDialog(null, "Produto não encontrado!");
        }
    }

    private static void atualizarNome(ProdutoRepository dao) {

        Integer id = lerInteiroPositivo("Digite o ID do produto:");
        if (id == null) {
            return;
        }

        String novoNome = lerNome("Digite um novo nome:");
        if (novoNome == null) {
            return;
        }

        if (dao.atualizarNome(id, novoNome)) {
            JOptionPane.showMessageDialog(null, "Nome atualizado!");
        } else {
            JOptionPane.showMessageDialog(null, "Produto não encontrado!");
        }
    }

    private static void atualizarPreco(ProdutoRepository dao) {

        Integer id = lerInteiroPositivo("Digite o ID do produto:");
        if (id == null) {
            return;
        }

        Double novoPreco = lerPreco("Digite um novo preço:");
        if (novoPreco == null) {
            return;
        }

        if (dao.atualizarPreco(id, novoPreco)) {
            JOptionPane.showMessageDialog(null, "Preço atualizado!");
        } else {
            JOptionPane.showMessageDialog(null, "Produto não encontrado!");
        }
    }

    private static void removerProduto(ProdutoRepository dao) {

        Integer id = lerInteiroPositivo("Digite o ID do produto a remover:");
        if (id == null) {
            return;
        }

        if (dao.remover(id)) {
            JOptionPane.showMessageDialog(null, "Produto removido!");
        } else {
            JOptionPane.showMessageDialog(null, "Produto não encontrado!");
        }
    }

    private static void listarProdutos(ProdutoRepository dao) {

        Produto[] lista = dao.listarProdutos();

        if (lista.length == 0) {
            JOptionPane.showMessageDialog(null, "Nenhum produto cadastrado!");
            return;
        }

        StringBuilder mensagem = new StringBuilder();

        for (Produto p : lista) {
            mensagem.append(p.toString())
                    .append("\n\n-------------------------\n\n");
        }

        JOptionPane.showMessageDialog(null, mensagem.toString());
    }

    // ---------- Leitura e validação de entradas ----------
    // Todos os métodos abaixo repetem a pergunta até o valor ser válido
    // e retornam null se o usuário clicar em Cancelar.

    private static String lerTexto(String pergunta) {
        while (true) {
            String entrada = JOptionPane.showInputDialog(pergunta);

            if (entrada == null) {
                return null;
            }
            if (entrada.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Campo obrigatório!");
                continue;
            }
            return entrada.trim();
        }
    }

    private static String lerNome(String pergunta) {
        while (true) {
            String nome = JOptionPane.showInputDialog(pergunta);

            if (nome == null) {
                return null;
            }
            if (nome.trim().length() < 3) {
                JOptionPane.showMessageDialog(null, "O nome deve ter pelo menos 3 caracteres!");
                continue;
            }
            return nome.trim();
        }
    }

    private static Integer lerInteiroPositivo(String pergunta) {
        while (true) {
            String entrada = JOptionPane.showInputDialog(pergunta);

            if (entrada == null) {
                return null;
            }
            try {
                int valor = Integer.parseInt(entrada.trim());
                if (valor > 0) {
                    return valor;
                }
            } catch (NumberFormatException e) {
                // cai na mensagem abaixo
            }
            JOptionPane.showMessageDialog(null, "Digite um número inteiro maior que zero!");
        }
    }

    private static Double lerPreco(String pergunta) {
        while (true) {
            String entrada = JOptionPane.showInputDialog(pergunta);

            if (entrada == null) {
                return null;
            }
            try {
                // aceita vírgula ou ponto como separador decimal
                double valor = Double.parseDouble(entrada.trim().replace(',', '.'));
                if (valor > 0) {
                    return valor;
                }
            } catch (NumberFormatException e) {
                // cai na mensagem abaixo
            }
            JOptionPane.showMessageDialog(null, "Digite um valor válido, maior que zero!");
        }
    }

    private static String escolherOpcao(String descricao, String[] opcoes) {

        StringBuilder menu = new StringBuilder("Escolha " + descricao + ":");
        for (int i = 0; i < opcoes.length; i++) {
            menu.append("\n").append(i + 1).append(" - ").append(opcoes[i]);
        }

        while (true) {
            String entrada = JOptionPane.showInputDialog(menu.toString());

            if (entrada == null) {
                return null;
            }
            try {
                int escolha = Integer.parseInt(entrada.trim());
                if (escolha >= 1 && escolha <= opcoes.length) {
                    return opcoes[escolha - 1];
                }
            } catch (NumberFormatException e) {
                // cai na mensagem abaixo
            }
            JOptionPane.showMessageDialog(null, "Opção inválida! Escolha um número da lista.");
        }
    }
}
