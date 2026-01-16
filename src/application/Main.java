import entities.Contribuinte;
import entities.PessoaFisica;
import entities.PessoaJuridica;

void main(String[] args) {
    Locale.setDefault(Locale.US);
    Scanner sc = new Scanner(System.in);

    List<Contribuinte> list = new ArrayList<>();

    System.out.print("Digite o numero de contribuintes: ");
    int N = sc.nextInt();

    for (int i=1; i<=N; i++){
        System.out.print("Pessoa fisica ou jurica (f/j): ");
        char ch = sc.next().charAt(0);
        System.out.println("Contribuinte #" + i + " informacoes:");
        System.out.print("Nome: ");
        String nome = sc.nextLine();
        sc.nextLine();
        System.out.print("Renda anual: ");
        double rendaAnual = sc.nextDouble();

        if (ch == 'f'){
            System.out.print("Gastos com saude: ");
            double gastosComSaude = sc.nextDouble();
            list.add(new PessoaFisica(nome, rendaAnual, gastosComSaude));
        }
        else{
            System.out.print("Numero de funcionarios: ");
            int funcionarios = sc.nextInt();
            list.add(new PessoaJuridica(nome, rendaAnual, funcionarios));
        }
    }

    double soma = 0.0;
    System.out.println();
    System.out.println("Impostos pagos: ");
    for (Contribuinte cont : list){
        double imposto = cont.imposto();
        System.out.println(cont.getNome() + ": $" + String.format("%.2f", imposto));
        soma += imposto;
    }

    System.out.println();
    System.out.println("Impostos totais $" + String.format("%.2f", soma));

    sc.close();
}