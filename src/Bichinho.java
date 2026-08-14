public class Bichinho {

    private String nome;
    private int fome;
    private int energia;
    private int diversao;
    private String humor;

    public Bichinho(String nome) {
        this.nome = nome;
        this.fome = 50;
        this.energia = 50;
        this.diversao = 50;
    }

    public String getNome() {
        return nome;
    }

    public int getFome() {
        return fome;
    }

    public int getEnergia() {
        return energia;
    }

    public int getDiversao() {
        return diversao;
    }

    public String getHumor() {

        if (fome <= 30 && energia >= 70 && diversao >= 70) {
            humor = "muito feliz";

        } else if (fome <= 60 && energia >= 40 && diversao >= 40) {
            humor = "feliz";

        } else if (fome <= 80 && energia >= 20 && diversao >= 20) {
            humor = "normal";

        } else {
            humor = "triste";
        }

        return humor;
    }

    public void alimentar() {
        fome -= 20;

        if (fome < 0) {
            fome = 0;
        }

        diversao -= 5;

        if (diversao < 0) {
            diversao = 0;
        }
    }

    public void brincar() {

        if (energia >= 20) {
            energia -= 20;
            fome += 20;
            diversao += 30;

            if (fome > 100) {
                fome = 100;
            }

            if (diversao > 100) {
                diversao = 100;
            }
        }
    }

    public void dormir() {

        energia += 30;
        fome += 10;


        diversao -= 10;

        if (energia > 100) {
            energia = 100;
        }

        if (fome > 100) {
            fome = 100;
        }

        if (diversao < 0) {
            diversao = 0;
        }
    }
}