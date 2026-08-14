void main() {

    Scanner sc = new Scanner(System.in);

    IO.println("Qual será o nome do seu bichinho?");
    String nome = sc.next();

    Bichinho pet = new Bichinho(nome);

    int opcao;

    do {
        IO.println("\n=== BICHINHO VIRTUAL ===");
        IO.println("1 - Alimentar");
        IO.println("2 - Brincar");
        IO.println("3 - Dormir");
        IO.println("4 - Ver status");
        IO.println("5 - Sair");
        IO.println("Escolha uma opção:");

        opcao = sc.nextInt();

        switch (opcao) {

            case 1:
                pet.alimentar();
                IO.println("\n" + pet.getNome() + " comeu!");
                IO.println("Humor: " + pet.getHumor());
                break;

            case 2:
                pet.brincar();

                if (pet.getEnergia() < 20) {
                    IO.println("\n" + pet.getNome() + " está cansado demais para brincar!");
                } else {
                    IO.println("\n" + pet.getNome() + " brincou!");
                }

                IO.println("Humor: " + pet.getHumor());
                break;

            case 3:
                pet.dormir();
                IO.println("\n" + pet.getNome() + " dormiu e recuperou energia!");
                IO.println("Humor: " + pet.getHumor());
                break;

            case 4:
                IO.println("\n=== STATUS DO BICHINHO ===");
                IO.println("Nome: " + pet.getNome());
                IO.println("Fome: " + pet.getFome() + "/100");
                IO.println("Energia: " + pet.getEnergia() + "/100");
                IO.println("Diversão: " + pet.getDiversao() + "/100");
                IO.println("Humor: " + pet.getHumor());

                IO.println("\n=== O QUE ELE PRECISA? ===");

                if (pet.getFome() >= 80) {
                    IO.println("Está com muita fome. Alimente-o!");

                } else if (pet.getEnergia() <= 20) {
                    IO.println("Está muito cansado. Coloque-o para dormir!");

                } else if (pet.getDiversao() <= 20) {
                    IO.println(";V Está entediado. Brinque com ele!!");

                } else if (pet.getHumor().equals("Muito feliz")) {
                    IO.println(":D Está muito feliz! Continue cuidando dele!");

                } else if (pet.getHumor().equals("Feliz")) {
                    IO.println(":) Está feliz!!! Ele está bem.");

                } else if (pet.getHumor().equals("Normal")) {
                    IO.println(":/ Está normal. Você pode brincar com ele...");

                } else {
                    IO.println(":( Está triste. Ele precisa de atenção!!!!!");
                }

                break;

            case 5:
                IO.println("\nAté mais! " + pet.getNome() + " vai sentir sua falta.");
                break;

            default:
                IO.println("\nOpção inválida.");
        }

    } while (opcao != 5);
}