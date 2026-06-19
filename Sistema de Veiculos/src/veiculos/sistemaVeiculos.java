package veiculos;
import java.util.ArrayList;
import java.util.Scanner;
public class sistemaVeiculos {
    public static void cadastroFuncionarios(ArrayList <String> nomeFuncionarios, ArrayList <Double> salarios, Scanner scanner) {
        System.out.println("Digite o nome do funcionário: ");
        String nome = scanner.nextLine();
        System.out.println("Digite seu salário: R$");
        double sal = scanner.nextDouble();
        scanner.nextLine();
        if (sal > 0) {
            nomeFuncionarios.add(nome);
            salarios.add(sal);
        } else {
            System.out.println("Salários menores que 1 serão inválidos.");
        }
        System.out.println("Dados cadastrados!");
    }
    public static void mostrarFuncionarios(ArrayList <String> nomeFuncionarios, ArrayList <Double> salarios) {
        for (int i = 0; i < nomeFuncionarios.size(); i++) {
            System.out.println("Funcionário: " + nomeFuncionarios.get(i) + " | Salário: R$" + salarios.get(i));
        }
    }
    public static void maiorSalario (ArrayList <Double> salarios, ArrayList <String> nomeFuncionarios) {
        String maiorFunc = nomeFuncionarios.get(0);
        double maiorSal = salarios.get(0);
        for (int i = 0; i < nomeFuncionarios.size(); i++) {
            if (maiorSal < salarios.get(i)) {
                maiorSal = salarios.get(i);
                maiorFunc = nomeFuncionarios.get(i);
            }
        }
        System.out.println("Funcionário: " + maiorFunc + " | Salários: R$" + maiorSal);
    }
    public static void menorSalario (ArrayList <Double> salarios, ArrayList <String> nomeFuncionarios) {
        String menorFunc = nomeFuncionarios.get(0);
        double menorSal = salarios.get(0);
        for (int i = 0; i < nomeFuncionarios.size(); i++) {
            if (menorSal > salarios.get(i)) {
                menorSal = salarios.get(i);
                menorFunc = nomeFuncionarios.get(i);
            }
        }
        System.out.println("Funcionário: " + menorFunc + " | Salários: R$" + menorSal);
    }
    public static void mediaSalarial (ArrayList <Double> salarios) {
        double soma = 0;
        double med = 0;
        for(int i = 0; i < salarios.size(); i++) {
            soma += salarios.get(i);
        }
        med = soma/ salarios.size();
        System.out.println("Média salarial: R$" + med);
    }
    public static void buscarFunc (ArrayList <String> nomeFuncionarios, ArrayList <Double> salarios, Scanner scanner) {
        System.out.println("Digite o nome do funcionário: ");
        String func = scanner.nextLine();
        boolean encontrou = false;
        for (int i = 0; i < nomeFuncionarios.size(); i++) {
            if (nomeFuncionarios.get(i).equals(func)) {
                encontrou = true;
                System.out.println("Funcionário: " + nomeFuncionarios.get(i) + " | Salário atual: R$" + salarios.get(i));
            }
        }
        if (!encontrou) {
            System.out.println("Funcionário não encontrado.");
        }
    }
    public static void alterarFunc (ArrayList <String> nomeFuncionarios, ArrayList <Double> salarios, Scanner scanner) {
        System.out.println("Digite o índice desejado: ");
        int index = scanner.nextInt();
        scanner.nextLine();
        System.out.println("Digite o novo nome: ");
        String novNom = scanner.nextLine();
        System.out.println("Digite o novo salário: ");
        double sala = scanner.nextDouble();
        scanner.nextLine();
        for (int i = 0; i < nomeFuncionarios.size(); i++) {
            if (index >= 0 && index < nomeFuncionarios.size()) {
                nomeFuncionarios.set(index, novNom);
                salarios.set(index, sala);
            }
        }
    }
    public static void removerFunc (ArrayList <String> nomeFuncionarios, ArrayList <Double> salarios, Scanner scanner) {
        System.out.println("Digite o índice desejado: ");
        int index2 = scanner.nextInt();
        scanner.nextLine();
        for (int i = 0; i < nomeFuncionarios.size(); i++) {
            if (index2 >= 0 && index2 < nomeFuncionarios.size()) {
                nomeFuncionarios.remove(index2);
                salarios.remove(index2);
            }
        }
    }
    public static void main (String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList <String> nomeFuncionarios = new ArrayList<>();
        ArrayList <Double> salarios = new ArrayList<>();
        boolean sistfunc = true;
        while(sistfunc) {
            System.out.println("=== MENU ===");
            System.out.println("Digite 1 para cadastrar funcionário");
            System.out.println("Digite 2 para mostrar dados");
            System.out.println("Digite 3 para buscar maior salário");
            System.out.println("Digite 4 para buscar menor salário");
            System.out.println("Digite 5 para buscar media salarial");
            System.out.println("Digite 6 para alterar funconário");
            System.out.println("Digite 7 para remover funcionário");
            System.out.println("Digite 8 para buscar funcionário");
            System.out.println("Digite 9 para encerrar");
            System.out.println("Escolha sua opção: ");
            int ip = scanner.nextInt();
            scanner.nextLine();
            switch (ip) {
                case 1:
                    cadastroFuncionarios(nomeFuncionarios, salarios, scanner);
                    break;
                case 2:
                    mostrarFuncionarios(nomeFuncionarios, salarios);
                    break;
                case 3:
                    maiorSalario(salarios, nomeFuncionarios);
                    break;
                case 4:
                    menorSalario(salarios, nomeFuncionarios);
                    break;
                case 5:
                    mediaSalarial(salarios);
                    break;
                case 6:
                    alterarFunc(nomeFuncionarios, salarios, scanner);
                    break;
                case 7:
                    removerFunc(nomeFuncionarios, salarios, scanner);
                    break;
                case 8:
                    buscarFunc(nomeFuncionarios, salarios, scanner);
                    break;
                case 9:
                    sistfunc = false;
            }
        }
    }
}
