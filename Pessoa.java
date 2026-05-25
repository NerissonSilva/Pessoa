import java.util.Scanner;

public class Pessoa {

    String nome;
    int idade;
    double peso;
    double altura;

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        Pessoa[] v = new Pessoa[5];

        int qtd = 0;

        qtd = cadastrarPessoa(v, qtd);
        qtd = cadastrarPessoa(v, qtd);

        // Exibir pessoas cadastradas
        for (int i = 0; i < qtd; i++) {
            System.out.println("\nPessoa " + (i + 1));
            System.out.println("Nome: " + v[i].nome);
            System.out.println("Idade: " + v[i].idade);
            System.out.println("Peso: " + v[i].peso);
            System.out.println("Altura: " + v[i].altura);
        }
    }

    // Função para buscar pessoa pelo nome
    public static boolean buscarNome(Pessoa[] v, int qtd, String nome) {

        for (int i = 0; i < qtd; i++) {

            if (v[i].nome.equalsIgnoreCase(nome)) {
                return true;
            }
        }

        return false;
    }

    // Função para cadastrar pessoa
    public static int cadastrarPessoa(Pessoa[] v, int qtd) {

        // Verifica se existe espaço no vetor
        if (qtd >= v.length) {
            System.out.println("Nao e possivel cadastrar mais pessoas.");
            return qtd;
        }

        Pessoa p = new Pessoa();

        String nome;

        // Garantir nomes diferentes
        do {

            System.out.print("Digite o nome: ");
            nome = sc.nextLine();

            if (buscarNome(v, qtd, nome)) {
                System.out.println("Ja existe uma pessoa com esse nome. Digite outro.");
            }

        } while (buscarNome(v, qtd, nome));

        p.nome = nome;

        System.out.print("Digite a idade: ");
        p.idade = sc.nextInt();

        System.out.print("Digite o peso: ");
        p.peso = sc.nextDouble();

        System.out.print("Digite a altura: ");
        p.altura = sc.nextDouble();

        sc.nextLine(); // limpar buffer

        // Inserir no final do vetor
        v[qtd] = p;

        // Atualiza quantidade
        qtd++;

        return qtd;
    }
 }