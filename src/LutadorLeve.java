public class LutadorLeve extends Lutador {

    public LutadorLeve(String nome) {
        super(nome, 80, 100, 10);
    }

    @Override
    public void atacar(Lutador oponente) {
        int dano = forca;
        System.out.println(nome + " (Leve) atacou causando " + dano + " de dano!");
        oponente.receberDano(dano);
    }

    @Override
    public void especial(Lutador oponente) {
        int custo = 20;
        int dano = 25;

        if (this.energia >= custo) {
            System.out.printf(this.nome + " usou o ataque especial!");


            this.energia -= custo;

            oponente.receberDano(dano);

        }
        else {

            System.out.printf("Energia insuficiente para usar o ataque especial!");

        }
    }
}
