/*
 DEMONSTRAÇÃO DOS COMBATES
 
 robôs usados no teste:
 Titan    - OFENSIVO    - ataque 20 - defesa 10
 Muralha  - DEFENSIVO   - ataque 15 - defesa 18
 Bravo    - EQUILIBRADO - ataque 18 - defesa 12
 
 ofensivo x defensivo (Titan ataca Muralha na rodada 2)
 ataque: 20 + 5 (ofensivo) = 25
 25 - 18 (defesa da Muralha) = 7
 7 é maior que 5 então fica 7
 rodada par: 7 + 5 = 12
 Muralha é defensivo: 12 - 3 = 9
 dano final = 9
 
 ofensivo x equilibrado (Titan ataca Bravo na rodada 2)
 ataque: 20 + 5 (ofensivo) = 25
 25 - 12 (defesa do Bravo) = 13
 13 é maior que 5 então fica 13
 rodada par: 13 + 5 = 18
 Bravo é equilibrado, não reduz nada
 dano final = 18
 
 defensivo x equilibrado (Bravo ataca Muralha na rodada 1)
 ataque: 18 (equilibrado não tem bonus)
 18 - 18 (defesa da Muralha) = 0
 0 é menor que 5 então vira 5
 rodada impar, sem bonus
 Muralha é defensivo: 5 - 3 = 2
 dano final = 2
 
 ONDE USEI CADA COISA
 herança: Robo virou abstrata e RoboOfensivo, RoboDefensivo e RoboEquilibrado fazem extends Robo,
 usando super no construtor e sem repetir nenhum atributo
 polimorfismo: a mesma lista ArrayList<Robo> guarda os 3 tipos, e no combate o calcularDano chama
 ataqueNoGolpe() e reduzirDanoRecebido() que cada subclasse sobrescreve com @Override, sem instanceof
 encapsulamento: todos os atributos do Robo são private, o main só usa getters, e energia, pontos
 e resultados só mudam pelos métodos receberDano, registrarVitoria, registrarDerrota e registrarEmpate
 */

import java.util.Scanner;
import java.util.ArrayList;

public class Main {

    // uma lista só pros 3 tipos de robô
    static ArrayList<Robo> robos = new ArrayList<>();
    static Scanner entrada = new Scanner(System.in);
    // tudo que é salvo ou lido do banco passa pelo dao
    static RoboDAO dao = new RoboDAO();

    // recarrega a lista com o que está no banco, assim a lista nunca fica diferente do banco
    public static boolean carregarRobos() {
        ArrayList<Robo> doBanco = dao.listar();
        if (doBanco == null) {
            return false;
        }
        robos = doBanco;
        return true;
    }

    public static void main(String[] args) {
        int opcao;

        do {
            System.out.println("+-------------------------------+");
            System.out.printf("| %-29s |%n", "OPÇÕES");
            System.out.println("+-------------------------------+");
            System.out.printf("| %-29s |%n", "1- CADASTRAR ROBÔ");
            System.out.println("+-------------------------------+");
            System.out.printf("| %-29s |%n", "2- CONSULTAR TODOS OS ROBÔS");
            System.out.println("+-------------------------------+");
            System.out.printf("| %-29s |%n", "3- CONSULTAR ROBÔ POR CÓDIGO");
            System.out.println("+-------------------------------+");
            System.out.printf("| %-29s |%n", "4- COMBATE");
            System.out.println("+-------------------------------+");
            System.out.printf("| %-29s |%n", "0- SAIR");
            System.out.println("+-------------------------------+");
            System.out.println("Digite a opção que deseja: ");
            opcao = entrada.nextInt();

            switch (opcao) {
                case 1: {
                    if (!carregarRobos()) {
                        break;
                    }
                    System.out.println("Digite o código do seu robô: ");
                    int codigo = entrada.nextInt();
                    entrada.nextLine();
                    if (codigo <= 0) {
                        System.out.println("Código inválido. Deve ser maior que zero.");
                        break;
                    }

                    boolean temCodigo = false;
                    for (Robo r : robos) {
                        if (r.getCodigo() == codigo) {
                            temCodigo = true;
                            break;
                        }
                    }
                    if (temCodigo) {
                        System.out.println("Código já existe, digite novamente!");
                        break;
                    }

                    System.out.println("Digite o nome do seu robô: ");
                    String nome = entrada.nextLine().trim();
                    if (nome.length() == 0) {
                        System.out.println("O campo nome não pode estar vazio.");
                        break;
                    }

                    System.out.println("Digite o ataque do seu robô: ");
                    int ataque = entrada.nextInt();
                    // validação agora fica no Robo
                    if (!Robo.ataqueValido(ataque)) {
                        System.out.println("O ataque deve estar entre 10 e 30.");
                        break;
                    }

                    System.out.println("Digite a defesa do seu robô: ");
                    int defesa = entrada.nextInt();
                    if (!Robo.defesaValida(defesa)) {
                        System.out.println("A defesa deve estar entre 0 e 20.");
                        break;
                    }

                    System.out.println("Digite o tipo do seu robô (1- Ofensivo, 2- Defensivo, 3- Equilibrado): ");
                    int tipo = entrada.nextInt();

                    // cria o robô do tipo escolhido, mas guarda tudo como Robo
                    Robo p = null;
                    if (tipo == 1) {
                        p = new RoboOfensivo(codigo, nome, ataque, defesa);
                    } else if (tipo == 2) {
                        p = new RoboDefensivo(codigo, nome, ataque, defesa);
                    } else if (tipo == 3) {
                        p = new RoboEquilibrado(codigo, nome, ataque, defesa);
                    } else {
                        System.out.println("Tipo inválido. Deve ser 1, 2 ou 3.");
                        break;
                    }

                    // só mostra sucesso depois que o banco confirmou a gravação
                    if (dao.inserir(p)) {
                        robos.add(p);
                        System.out.println("Robô cadastrado com sucesso!");
                    }
                    break;
                }

                case 2: {
                    if (!carregarRobos()) {
                        break;
                    }
                    if (robos.isEmpty()) {
                        System.out.println("Nenhum robô cadastrado.");
                        break;
                    }
                    for (Robo r : robos) {
                        // o consultar já mostra o tipo de cada um
                        r.consultar();
                    }
                    break;
                }

                case 3: {
                    if (!carregarRobos()) {
                        break;
                    }
                    System.out.println("Digite o código do robô que quer encontrar: ");
                    int codigoBusca = entrada.nextInt();

                    Robo encontrado = null;
                    for (Robo r : robos) {
                        if (r.getCodigo() == codigoBusca) {
                            encontrado = r;
                            break;
                        }
                    }

                    if (encontrado == null) {
                        System.out.println("Nenhum robô encontrado com esse código.");
                    } else {
                        encontrado.consultar();
                    }
                    break;
                }

                case 4: {
                    if (!carregarRobos()) {
                        break;
                    }
                    System.out.println("Digite o código do primeiro robô: ");
                    int codPrimeiro = entrada.nextInt();
                    System.out.println("Digite o código do segundo robô: ");
                    int codSegundo = entrada.nextInt();

                    if (codPrimeiro == codSegundo) {
                        System.out.println("Os robôs devem ser diferentes.");
                        break;
                    }

                    Robo primeiro = null;
                    Robo segundo = null;
                    for (Robo r : robos) {
                        if (r.getCodigo() == codPrimeiro) {
                            primeiro = r;
                        }
                        if (r.getCodigo() == codSegundo) {
                            segundo = r;
                        }
                    }

                    if (primeiro == null || segundo == null) {
                        System.out.println("Robô não encontrado.");
                        break;
                    }

                    if (!primeiro.podeCombater() || !segundo.podeCombater()) {
                        System.out.println("Energia insuficiente para combater (mínimo 30).");
                        break;
                    }

                    Robo robo1 = null;
                    Robo robo2 = null;

                    if (primeiro.getPontos() < segundo.getPontos()) {
                       robo1 = primeiro;
                       robo2 = segundo;

                    } else if (primeiro.getPontos() > segundo.getPontos()) {
                        robo1 = segundo;
                        robo2 = primeiro;
                    } else if (primeiro.getCodigo() < segundo.getCodigo()) {
                        robo1 = primeiro;
                        robo2 = segundo;
                    } else if (primeiro.getCodigo() > segundo.getCodigo()) {
                        robo1 = segundo;
                        robo2 = primeiro;
                    }

                    int DanoRobo1;
                    int DanoRobo2;

                    for (int i = 1; i <= 5; i++){
                        // cada robô calcula o dano do seu jeito (polimorfismo)
                        DanoRobo1 = robo1.calcularDano(robo2, i);
                        robo2.receberDano(DanoRobo1);
                        System.out.printf("Robô %s atacou, ele deu %d de dano, o robô %s ficou com %d de energia%n", robo1.getNome(), DanoRobo1, robo2.getNome(), robo2.getEnergiaAtual());

                        if (robo2.getEnergiaAtual() == 0) {
                            System.out.printf("A partida acabou pois a energia do robô: %s chegou a 0%n", robo2.getNome());
                            break;
                        }

                        DanoRobo2 = robo2.calcularDano(robo1, i);
                        robo1.receberDano(DanoRobo2);
                        System.out.printf("Robô %s atacou, ele deu %d de dano, o robô %s ficou com %d de energia%n", robo2.getNome(), DanoRobo2, robo1.getNome(), robo1.getEnergiaAtual());

                        if (robo1.getEnergiaAtual() == 0) {
                            System.out.printf("A partida acabou pois a energia do robô: %s chegou a 0%n", robo1.getNome());
                            break;
                        }
                    }

                    if (robo1.getEnergiaAtual() > 0 && robo2.getEnergiaAtual() > 0) {
                        System.out.println("Os dois robôs resistiram a batalha.");
                    }

                    if (robo1.getEnergiaAtual() > robo2.getEnergiaAtual()) {
                        System.out.printf("%s ganhou a batalha.%n", robo1.getNome());
                        // pontos e resultado so mudam pelos metodos do Robo
                        robo1.registrarVitoria();
                        robo2.registrarDerrota();
                    } else if (robo2.getEnergiaAtual() > robo1.getEnergiaAtual()) {
                        System.out.printf("%s ganhou a batalha.%n", robo2.getNome());
                        robo2.registrarVitoria();
                        robo1.registrarDerrota();
                    } else if (robo1.getEnergiaAtual() == robo2.getEnergiaAtual()) {
                        System.out.println("Houve um empate");
                        robo1.registrarEmpate();
                        robo2.registrarEmpate();
                    }

                    // grava os dois robôs juntos numa transação
                    if (dao.atualizarCombate(robo1, robo2)) {
                        System.out.println("Resultado do combate gravado no banco.");
                    } else {
                        // deu erro, então descarta o que mudou na memória e volta a lista pro que está no banco
                        carregarRobos();
                        System.out.println("O combate não foi registrado.");
                    }
                    break;
                }

                case 0:
                    System.out.println("Encerrando o programa...");
                    break;

                default:
                    System.out.println("Opção inválida.");
                    break;
            }

        } while (opcao != 0);
    }
}