import java.util.Scanner;

class Pedido {
    int id;
    String nomeCliente;
    String item;
    int quantidade;
    double valor;
    String tipo; 
    Pedido proximo;

    public Pedido(int id, String nomeCliente, String item, int quantidade, double valor, String tipo) {
        this.id = id;
        this.nomeCliente = nomeCliente;
        this.item = item;
        this.quantidade = quantidade;
        this.valor = valor;
        this.tipo = tipo;
        this.proximo = null;
    }
    @Override
    public String toString() {
        return "Pedido{" +
                "id=" + id +
                ", cliente='" + nomeCliente + '\'' +
                ", item='" + item + '\'' +
                ", qtd=" + quantidade +
                ", valor=" + String.format("%.2f", valor) +
                ", tipo='" + tipo + '\'' +
                '}';
    }
}

class ListaPedidos {
    private Pedido cabeca;
    private Pedido cauda;
    private int tamanho;

    public boolean estaVazia() {
        return cabeca == null;
    }
    public int tamanho() {
        return tamanho;
    }
    public Pedido obterCabeca() {
        return cabeca;
    }
    public Pedido obterCauda() {
        return cauda;
    }

    public boolean existeId(int id) {
        Pedido atual = cabeca;
        while (atual != null) {
            if (atual.id == id) return true;
            atual = atual.proximo;
        }
        return false;
    }

    public void inserirNoInicio(Pedido novo) {
        novo.proximo = cabeca;
        cabeca = novo;
        if (cauda == null) cauda = novo;
        tamanho++;
    }

    public void inserirNoFim(Pedido novo) {
        if (estaVazia()) {
            cabeca = cauda = novo;
        } else {
            cauda.proximo = novo;
            cauda = novo;
        }
        tamanho++;
    }

    public void inserirNaPosicaoMedia(Pedido novo) {
        if (estaVazia() || tamanho == 1) {
            inserirNoFim(novo);
            return;
        }
        int meio = tamanho / 2;
        Pedido atual = cabeca;
        for (int i = 0; i < meio - 1; i++) {
            atual = atual.proximo;
        }
        novo.proximo = atual.proximo;
        atual.proximo = novo;
        tamanho++;
    }

    public void inserirPedido(Pedido novo) {
        if (existeId(novo.id)) {
            System.out.println("Pedido ID " + novo.id + " já existe.");
            return;
        }
        switch (novo.tipo.toLowerCase()) {
            case "urgente":
                novo.valor *= 1.20;
                inserirNoInicio(novo);
                System.out.println("Pedido URGENTE inserido.");
                break;
            case "prioritário":
            case "prioritario":
                novo.valor *= 1.10;
                inserirNaPosicaoMedia(novo);
                System.out.println("Pedido PRIORITÁRIO inserido.");
                break;
            default:
                inserirNoFim(novo);
                System.out.println("Pedido NORMAL inserido.");
                break;
        }
    }

    public void removerInicio() {
        if (estaVazia()) {
            System.out.println("Nenhum pedido para remover.");
            return;
        }
        System.out.println("Pedido atendido e removido: " + cabeca);
        cabeca = cabeca.proximo;
        tamanho--;
        if (cabeca == null) cauda = null;
    }

    public void removerFim() {
        if (estaVazia()) {
            System.out.println("Nenhum pedido para remover.");
            return;
        }
        if (cabeca == cauda) {
            System.out.println("Pedido cancelado: " + cabeca);
            cabeca = cauda = null;
        } else {
            Pedido atual = cabeca;
            while (atual.proximo != cauda) {
                atual = atual.proximo;
            }
            System.out.println("Pedido cancelado: " + cauda);
            atual.proximo = null;
            cauda = atual;
        }
        tamanho--;
    }

    public void removerPosicao(int k) {
        if (k < 0 || k >= tamanho) {
            System.out.println("Posição inválida.");
            return;
        }
        if (k == 0) {
            removerInicio();
            return;
        }
        Pedido atual = cabeca;
        for (int i = 0; i < k - 1; i++) {
            atual = atual.proximo;
        }
        Pedido removido = atual.proximo;
        atual.proximo = removido.proximo;
        if (removido == cauda) cauda = atual;
        System.out.println("Pedido cancelado na posição " + k + ": " + removido);
        tamanho--;
    }

    public Pedido buscarPorId(int id) {
        Pedido atual = cabeca;
        while (atual != null) {
            if (atual.id == id) return atual;
            atual = atual.proximo;
        }
        return null;
    }

    public Pedido buscarPorPosicao(int pos) {
        if (pos < 0 || pos >= tamanho) return null;
        Pedido atual = cabeca;
        for (int i = 0; i < pos; i++) atual = atual.proximo;
        return atual;
    }

    public void imprimirLista() {
        if (estaVazia()) {
            System.out.println("Nenhum pedido na fila.");
            return;
        }
        System.out.println("\n Lista de Pedidos (Ordem de Atendimento):");
        Pedido atual = cabeca;
        int i = 0;
        while (atual != null) {
            System.out.println("[" + i + "] " + atual);
            atual = atual.proximo;
            i++;
        }
    }
}

public class Lanchonete {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ListaPedidos fila = new ListaPedidos();
        int opcao;

        do {
            System.out.println("GESTÃO DE PEDIDOS LANCHONETE");
            System.out.println(" 1 Inserir novo pedido");
            System.out.println(" 2 Remover primeiro pedido (atendido)");
            System.out.println(" 3 Remover último pedido (cancelamento)");
            System.out.println(" 4 Remover por posição específica");
            System.out.println(" 5 Buscar pedido por ID");
            System.out.println(" 6 Exibir lista de pedidos");
            System.out.println(" 7 Exibir tamanho da lista");
            System.out.println(" 0 Sair");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("ID do pedido: ");
                    int id = sc.nextInt(); sc.nextLine();
                    System.out.print("Nome do cliente: ");
                    String nome = sc.nextLine();
                    System.out.print("Item: ");
                    String item = sc.nextLine();
                    System.out.print("Quantidade: ");
                    int qtd = sc.nextInt();
                    System.out.print("Valor: ");
                    double valor = sc.nextDouble();
                    sc.nextLine();
                    System.out.print("Tipo (Normal, Prioritario, Urgente): ");
                    String tipo = sc.nextLine();

                    Pedido novo = new Pedido(id, nome, item, qtd, valor, tipo);
                    fila.inserirPedido(novo);
                    break;

                case 2:
                    fila.removerInicio();
                    break;

                case 3:
                    fila.removerFim();
                    break;

                case 4:
                    System.out.print("Informe a posição para remover: ");
                    int pos = sc.nextInt();
                    fila.removerPosicao(pos);
                    break;

                case 5:
                    System.out.print("Informe o ID do pedido: ");
                    int idBusca = sc.nextInt();
                    Pedido encontrado = fila.buscarPorId(idBusca);
                    if (encontrado != null)
                        System.out.println("Pedido encontrado: " + encontrado);
                    else
                        System.out.println("Pedido não encontrado.");
                    break;

                case 6:
                    fila.imprimirLista();
                    break;

                case 7:
                    System.out.println("Total de pedidos: " + fila.tamanho());
                    break;

                case 0:
                    System.out.println("Encerrando sistema...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0);

        sc.close();
    }
}
