
public class Pessoa {

    String nome;
    int idade;
    double peso;
    double altura;




public static void bubbleSortPorNome(Pessoa[] v, int qtd) {

    Pessoa aux;

    for (int i = 0; i < qtd - 1; i++) {

        for (int j = 0; j < qtd - 1 - i; j++) {

            // Comparação em ordem alfabética
            if (v[j].nome.compareToIgnoreCase(v[j + 1].nome) > 0) {

                aux = v[j];
                v[j] = v[j + 1];
                v[j + 1] = aux;
            }
        }
    }
}

}