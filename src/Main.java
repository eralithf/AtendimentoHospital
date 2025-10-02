public class Main {
    public static void main(String[] args) {
        Atendimento pilha = new Atendimento(5);

        for (int i = 1; i <= 5; i++) {
            pilha.push(i);
        }

        pilha.push(6);

        System.out.println();

        System.out.println("Pacientes retirados:");
        System.out.println("Paciente " + pilha.pop());
        System.out.println("Paciente " + pilha.pop());

        System.out.println("\nPaciente no topo após as retiradas: " + pilha.peek());

        System.out.println();
        pilha.exibirPilha();

        pilha.pop();
        pilha.pop();
        pilha.pop();

        pilha.pop();
    }
}
