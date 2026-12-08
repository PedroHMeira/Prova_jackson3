public class RoboDefensivo extends Robo {

    public RoboDefensivo(int codigo, String nome, int ataque, int defesa) {
        super(codigo, nome, ataque, defesa);
    }

    // usado quando o robô é carregado do banco
    public RoboDefensivo(int codigo, String nome, int ataque, int defesa, int energia_atual, int vitorias, int derrotas, int empates, int pontos) {
        super(codigo, nome, ataque, defesa, energia_atual, vitorias, derrotas, empates, pontos);
    }

    @Override
    public String getTipo() {
        return "DEFENSIVO";
    }

    @Override
    public int reduzirDanoRecebido(int dano) {
        dano = (dano - 3);
        if (dano < 2) {
            dano = 2;
        }
        return dano;
    }
}