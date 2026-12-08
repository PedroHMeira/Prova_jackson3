public abstract class Robo {
    private int codigo;
    private String nome;
    private int ataque = 0;
    private int defesa = 0;
    private int energia_atual = 100;
    private int vitorias = 0;
    private int derrotas = 0;
    private int empates = 0;
    private int pontos = 0;

    public Robo(int codigo, String nome, int ataque, int defesa) {
        this.codigo = codigo;
        this.nome = nome;
        this.ataque = ataque;
        this.defesa = defesa;
        this.energia_atual = 100;
        this.vitorias = 0;
        this.derrotas = 0;
        this.empates = 0;
        this.pontos = 0;

    }

    // construtor usado quando o robô vem do banco, recebe tudo que foi salvo
    // assim ele não volta com os valores de um cadastro novo
    public Robo(int codigo, String nome, int ataque, int defesa, int energia_atual, int vitorias, int derrotas, int empates, int pontos) {
        this.codigo = codigo;
        this.nome = nome;
        this.ataque = ataque;
        this.defesa = defesa;
        this.energia_atual = energia_atual;
        this.vitorias = vitorias;
        this.derrotas = derrotas;
        this.empates = empates;
        this.pontos = pontos;
    }

    // GETTERS
    public int getCodigo() {
        return this.codigo;
    }

    public String getNome() {
        return this.nome;
    }

    public int getAtaque() {
        return this.ataque;
    }

    public int getDefesa() {
        return this.defesa;
    }

    public int getEnergiaAtual() {
        return this.energia_atual;
    }

    public int getVitorias() {
        return this.vitorias;
    }

    public int getDerrotas() {
        return this.derrotas;
    }

    public int getEmpates() {
        return this.empates;
    }

    public int getPontos() {
        return this.pontos;
    }

    // VALIDAÇÕES COMUNS
    public static boolean ataqueValido(int ataque) {
        if (ataque < 10 || ataque > 30) {
            return false;
        }
        return true;
    }

    public static boolean defesaValida(int defesa) {
        if (defesa < 0 || defesa > 20) {
            return false;
        }
        return true;
    }

    public boolean podeCombater() {
        if (this.energia_atual >= 30) {
            return true;
        }
        return false;
    }

    // MÉTODOS QUE AS SUBCLASSES SOBRESCREVEM
    public abstract String getTipo();

    public int ataqueNoGolpe() {
        return this.getAtaque();
    }

    public int reduzirDanoRecebido(int dano) {
        return dano;
    }

    // COMBATE
    public int calcularDano(Robo alvo, int rodada) {
        int dano = this.ataqueNoGolpe() - alvo.getDefesa();
        if (dano < 5) {
            dano = 5;
        }
        if (rodada % 2 == 0) {
            dano = (dano + 5);
        }
        dano = alvo.reduzirDanoRecebido(dano);
        return dano;
    }

    public void receberDano(int dano) {
        this.energia_atual = (this.energia_atual - dano);
        if (this.energia_atual < 0) {
            this.energia_atual = 0;
        }
    }

    // RESULTADOS
    public void registrarVitoria() {
        this.pontos = (this.pontos + 3);
        this.vitorias = (this.vitorias + 1);
    }

    public void registrarDerrota() {
        this.derrotas = (this.derrotas + 1);
    }

    public void registrarEmpate() {
        this.pontos = (this.pontos + 1);
        this.empates = (this.empates + 1);
    }

    public String situacaoRobo() {
        if(this.podeCombater()) {
            return "DISPONIVEL";

        } else {
            return "EM RECUPERAÇÃO";
        }
    }

    public void consultar() {
        System.out.println("+-----------------+-----------------+");
        System.out.printf("| %-15s | %15s |%n", "DADOS", "VALORES");
        System.out.println("+-----------------+-----------------+");
        System.out.printf("| %-15s | %15s |%n", "Código", this.codigo);
        System.out.println("+-----------------+-----------------+");
        System.out.printf("| %-15s | %15s |%n", "Nome", this.nome);
        System.out.println("+-----------------+-----------------+");
        System.out.printf("| %-15s | %15s |%n", "Tipo", this.getTipo());
        System.out.println("+-----------------+-----------------+");
        System.out.printf("| %-15s | %15d |%n", "Ataque", this.ataque);
        System.out.println("+-----------------+-----------------+");
        System.out.printf("| %-15s | %15d |%n", "Defesa", this.defesa);
        System.out.println("+-----------------+-----------------+");
        System.out.printf("| %-15s | %15d |%n", "Energia total", this.energia_atual);
        System.out.println("+-----------------+-----------------+");
        System.out.printf("| %-15s | %15s |%n", "Situação", this.situacaoRobo());
        System.out.println("+-----------------+-----------------+");
        System.out.printf("| %-15s | %15d |%n", "Vitorias", this.vitorias);
        System.out.println("+-----------------+-----------------+");
        System.out.printf("| %-15s | %15d |%n", "Derrotas", this.derrotas);
        System.out.println("+-----------------+-----------------+");
        System.out.printf("| %-15s | %15d |%n", "Empates", this.empates);
        System.out.println("+-----------------+-----------------+");
        System.out.printf("| %-15s | %15d |%n", "Pontos", this.pontos);
        System.out.println("+-----------------+-----------------+");
    }
}