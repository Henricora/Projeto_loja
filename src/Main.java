import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        //vetor que armezena os produtos comprados
        Produtos[] carrinho = new Produtos[100];

        //essa variavel indica a proxima posicao do vetor
        int indice = 0;

        //guarda o valor total da compra
        double total = 0;




        //contador da quantidade de produtos
        int qtdTv = 0;
        int qtdRadio = 0;
        int qtdCelular = 0;
        int qtdTablet = 0;
        int qtdVideogame = 0;

        int opcao;

        System.out.println("=============================");
        System.out.println("    BEM VINDO/A LOJA EBAC    ");
        System.out.println("=============================");

        do {

            System.out.println("\n Escolha um produto: ");

            System.out.println("1 - Televisão");
            System.out.println("2 - Rádio");
            System.out.println("3 - Vídeogame");
            System.out.println("4 - Tablet");
            System.out.println("5 - Celular");
            System.out.println("0 - Finalizar compra");

            System.out.println("Opção: ");

            opcao = scanner.nextInt();

            switch (opcao) {

                case 1:

                    carrinho[indice] = new Televisao();

                    total += carrinho[indice].getPreco();

                    qtdTv++;

                    indice++;

                    System.out.println("Televisão adicionada!!");

                    break;

                case 2:

                    carrinho[indice] = new Radio();

                    total += carrinho[indice].getPreco();

                    qtdTv++;

                    indice++;

                    System.out.println("Radio adicionada!!");

                    break;

                case 3:

                    carrinho[indice] = new Videogame();

                    total += carrinho[indice].getPreco();

                    qtdTv++;

                    indice++;

                    System.out.println("Videogame adicionada!!");

                    break;

                case 4:

                    carrinho[indice] = new Tablet();

                    total += carrinho[indice].getPreco();

                    qtdTv++;

                    indice++;

                    System.out.println("Tablet adicionada!!");

                    break;

                    case 5:

                    carrinho[indice] = new Celular();

                    total += carrinho[indice].getPreco();

                    qtdTv++;

                    indice++;

                    System.out.println("Celular adicionada!!");

                    break;

                case 0:

                    System.out.println("\nFinalizando compra...");

                    break;

                    default:

                        System.out.println("Produto inexistente!");

            }

        } while (opcao != 0);

        System.out.println("=======RESUMO=======");

        if (qtdTv > 0)
            System.out.println("Televisão " + qtdTv);

        if (qtdRadio > 0)
            System.out.println("Rádio " + qtdRadio);

        if (qtdCelular > 0)
            System.out.println("Celular " + qtdCelular);

        if (qtdTablet > 0)
            System.out.println("Tablet " + qtdTablet);

        if (qtdVideogame > 0)
            System.out.println("Vídeogame " + qtdVideogame);

        System.out.println("\nValor total: R$.2f" + total);

        scanner.close();

    }
}
