public class Atendimento {
    private int[] pilha;
    private int topo;
    private int capacidade;

    public Atendimento(int capacidade) {
        this.capacidade = capacidade;
        this.pilha = new int[capacidade];
        this.topo = -1;
    }

    public boolean estaVazia() {
        return topo == -1;
    }

    public boolean estaCheia() {
        return topo == capacidade - 1;
    }

    public void push(int prato) {
        if (estaCheia()) {
            System.out.println("Erro: Pilha está cheia! Não é possível adicionar mais pacientes.");
        } else {
            pilha[++topo] = prato;
            System.out.println("Prato " + prato + " adicionado à pilha.");
        }
    }

    public int pop() {
        if (estaVazia()) {
            System.out.println("Erro: Pilha está vazia! Não é possível retirar pacientes.");
            return -1;
        } else {
            int prato = pilha[topo--];
            return prato;
        }
    }

    public int peek() {
        if (estaVazia()) {
            System.out.println("Erro: Pilha está vazia! Nenhum paciente no topo.");
            return -1;
        } else {
            return pilha[topo];
        }
    }

    public void exibirPilha() {
        if (estaVazia()) {
            System.out.println("Pilha está vazia.");
        } else {
            System.out.print("Estado atual da pilha: ");
            for (int i = 0; i <= topo; i++) {
                System.out.print(pilha[i] + " ");
            }
            System.out.println();
        }
    }
}
