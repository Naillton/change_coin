import connection.exchangeRate;
import users.Users;

void main() {
    Scanner sc = new Scanner(System.in);
    while (true)
    {
        System.out.println("\nBem vindo ao conversor incrivel!");
        System.out.println("Escolha uma das opções abaixo: ");
        System.out.println("1 - para login, 2 para criação de usuarios e 3 para sair");
        byte value = sc.nextByte();
        switch (value)
        {
            case 1:
                loginUser();
                break;
            case 2:
                createUser();
                break;
            case 3:
                return;
            default:
                System.out.println("Escolha uma opção valida");
                break;
        }
    }
}

public static void loginUser(){
    try
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Informe seu nome: ");
        String nome = sc.nextLine();
        System.out.println("Informe sua senha: ");
        String pass = sc.nextLine();

        Users user = Users.login(nome, pass);
        System.out.println("Login bem sucedido!");
        while (true) {
            System.out.println("\n=====================================");
            System.out.println("Bem-vindo, " + user.getName() + "!");
            System.out.println("Escolha uma das opções abaixo:");
            System.out.println("1 - Converter moedas");
            System.out.println("2 - Sair");
            System.out.print("Opção: ");

            int opcao = sc.nextInt();
            sc.nextLine(); // limpa o buffer do Scanner

            switch (opcao) {
                case 1:
                    System.out.println("\nInforme a moeda do seu país (ex: USD): ");
                    String fromCurrency = sc.nextLine();

                    System.out.println("Informe a moeda para a qual deseja converter (ex: BRL): ");
                    String toCurrency = sc.nextLine();

                    System.out.println("Informe o valor (ex: 150): ");
                    double amount = sc.nextDouble();
                    sc.nextLine();
                    connectionApi(fromCurrency, toCurrency, amount);
                    break;

                case 2:
                    System.out.println("Saindo... até logo, " + user.getName() + "!");
                    return;

                default:
                    System.out.println("Opção inválida! Tente novamente.");
                    break;
            }
        }
    } catch (Exception e)
    {
        System.out.println("\nError: "+e.getMessage());
    }
}

public static void createUser() {
    try
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Informe seu email: ");
        String email = sc.nextLine();
        System.out.println("Informe seu nome: ");
        String nome = sc.nextLine();
        System.out.println("Informe sua senha: ");
        String pass = sc.nextLine();

        boolean isTrue = Users.register(nome, pass, email);
        if (isTrue)
        {
            System.out.println("Usuario criado com sucesso!!");
        }
        System.out.println("Email já utilizado, tente novamente!!");
    } catch (Exception e)
    {
        System.out.println(e.getMessage());
    }
}

public static void connectionApi(String fromCurrency, String toCurrency, double amount) {
    exchangeRate service = new exchangeRate();
    try
    {
        double result = service.convert(fromCurrency, toCurrency, amount);
        System.out.printf("O valor %.2f [%s] corresponde ao valor final de => %.2f [%s]%n",
                amount, fromCurrency, result, toCurrency);
    }
    catch (IOException | InterruptedException e)
    {
        System.out.println(e.getMessage());
    }
}
