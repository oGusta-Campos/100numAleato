import java.util.Random;
import java.util.Stack;

public class Main {
    public static void main(String[] args) {
        Random random = new Random();
        Stack<Integer> pilha1 = new Stack<>();
        Stack<Integer> pilha2 = new Stack<>();
        Stack<Integer> pilha3 = new Stack<>();

        for (int i = 0; i < 100; i++) {
            int n = random.nextInt(9) + 1;
            if (n >= 1 && n <= 3) pilha1.push(n);
            else if (n >= 4 && n <= 6) pilha2.push(n);
            else pilha3.push(n);
        }

        System.out.println("Fase 1 concluída:\n");
        imprimirPilhas(pilha1, pilha2, pilha3);

        for (int i = 0; i < 100; i++) {
            int escolha = random.nextInt(3) + 1;
            if (pilha1.isEmpty() || pilha2.isEmpty() || pilha3.isEmpty()) {
                System.out.println("\nO programa foi encerrado porque uma das pilhas está vazia.");
                imprimirPilhas(pilha1, pilha2, pilha3);
                return;
            }

            if (escolha == 1) {
                int n2 = pilha2.pop();
                int n3 = pilha3.pop();
                System.out.println("\nEmpilhando os números " + n2 + " e " + n3 + " na pilha 1");
                pilha1.push(n2);
                pilha1.push(n3);
            } else if (escolha == 2) {
                int n1 = pilha1.pop();
                int n3 = pilha3.pop();
                System.out.println("\nEmpilhando os números " + n1 + " e " + n3 + " na pilha 2");
                pilha2.push(n1);
                pilha2.push(n3);
            } else {
                int n1 = pilha1.pop();
                int n2 = pilha2.pop();
                System.out.println("\nEmpilhando os números " + n1 + " e " + n2 + " na pilha 3");
                pilha3.push(n1);
                pilha3.push(n2);
            }
        }

        System.out.println("\nO programa foi encerrado porque atingiu os 100 números sorteados.");
        imprimirPilhas(pilha1, pilha2, pilha3);
    }

    public static void imprimirPilhas(Stack<Integer> p1, Stack<Integer> p2, Stack<Integer> p3) {
        Stack<Integer> a = (Stack<Integer>) p1.clone();
        Stack<Integer> b = (Stack<Integer>) p2.clone();
        Stack<Integer> c = (Stack<Integer>) p3.clone();

        System.out.println("\nPilha 1:\t\tPilha 2:\t\tPilha 3:");
        while (!a.isEmpty() || !b.isEmpty() || !c.isEmpty()) {
            String s1 = a.isEmpty() ? "" : a.pop().toString();
            String s2 = b.isEmpty() ? "" : b.pop().toString();
            String s3 = c.isEmpty() ? "" : c.pop().toString();
            System.out.printf("%-10s\t%-10s\t%-10s\n", s1, s2, s3);
        }
    }
}


    /*
     /\_/\  
    ( o.o )  
     >   <
    code by Gustavo
    */