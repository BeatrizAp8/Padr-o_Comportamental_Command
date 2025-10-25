package fortementeacoplado;

// Classe fortemente acoplada à Luz
public class ControleRemoto {
    private Luz luz; // ACOPLADO à Luz

    public ControleRemoto(Luz luz) {
        this.luz = luz;
    }

    void apertarBotaoLigar() {
        luz.ligar(); // chama diretamente o Receiver
    }

    void apertarBotaoDesligar() {
        luz.desligar();
    }
}
