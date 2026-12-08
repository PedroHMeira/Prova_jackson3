public class RoboEquilibrado extends Robo {

    public RoboEquilibrado(int codigo, String nome, int ataque, int defesa) {
        super(codigo, nome, ataque, defesa);
    }


    public RoboEquilibrado(int codigo, String nome, int ataque, int defesa, int energia_atual, int vitorias, int derrotas, int empates, int pontos) {
        super(codigo, nome, ataque, defesa, energia_atual, vitorias, derrotas, empates, pontos);
    }

    @Override
    public String getTipo() {
        return "EQUILIBRADO";
    }
}