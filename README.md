Campeonato de Robôs — Atividade 3 (persistência com JDBC)

Arquivos
- Main.java: menu e operações (cadastro, consulta, listagem e combate)
- Robo.java, RoboOfensivo.java, RoboDefensivo.java, RoboEquilibrado.java: classes dos robôs
- Conexao.java: abre e fecha a conexão com o banco, lendo os dados do db.properties
- RoboDAO.java: todos os comandos SQL (inclusão, consulta, atualização e exclusão)
- script.sql: criação do banco e da tabela robo
- db.properties.exemplo: configuração de exemplo da conexão


O programa precisa ser executado na pasta onde está o db.properties.

Como a solução funciona

Encapsulamento
- Os atributos do Robo continuam todos private, e o RoboDAO só lê os dados pelos getters.
- Não foi criado nenhum setter. Para trazer um robô do banco existe um segundo construtor, que recebe todos os valores salvos (energia, vitórias, derrotas, empates e pontos).
- Energia, pontos e resultados continuam mudando só por receberDano, registrarVitoria, registrarDerrota e registrarEmpate.
- O SQL fica todo no RoboDAO. As regras de combate e validação continuam no Robo e nas subclasses.

Reconstrução das subclasses
- No cadastro, o tipo gravado na coluna tipo vem do getTipo() de cada subclasse.
- Na leitura, o método montarRobo do RoboDAO olha esse tipo e cria um RoboOfensivo, um RoboDefensivo ou um RoboEquilibrado com todos os valores salvos. Esse é o único lugar com condicional por tipo, como o enunciado permite.
- Depois disso tudo fica numa ArrayList<Robo>, e o combate continua usando calcularDano com chamadas polimórficas, sem nenhum if por tipo.

Consistência entre os objetos e o banco
- No começo de cada opção do menu a lista robos é recarregada do banco (carregarRobos()), então o banco é sempre a fonte dos dados.
- O cadastro só mostra "Robô cadastrado com sucesso!" depois que o banco confirmou a gravação. O código repetido é barrado tanto pelo sistema quanto pela chave primária da tabela.
- No combate, os dois robôs são gravados juntos numa transação (setAutoCommit(false), commit e rollback). Se a gravação de um falhar, o rollback desfaz a do outro. Em seguida a lista é recarregada do banco, descartando o que tinha mudado na memória.
- Conexões, comandos e resultados de consulta são fechados no finally.

Roteiro da demonstração
1. Cadastro dos 3 tipos: opção 1 com Titan (cód. 1, ataque 20, defesa 10, tipo 1), Muralha (cód. 2, 15, 18, tipo 2) e Bravo (cód. 3, 18, 12, tipo 3).
2. Código duplicado: opção 1 com o código 1 de novo. Aparece "Código já existe, digite novamente!".
3. Combate: opção 4, robôs 1 e 2. No fim aparece "Resultado do combate gravado no banco.".
4. Fechar e reabrir: opção 0, rode de novo e use a opção 2. Os robôs voltam com a energia, os pontos e o histórico do combate.
5. Falha controlada no combate:**
   - Escolha a opção 4 e digite o código 1. Antes de digitar o segundo código, rode no MySQL DELETE FROM robo WHERE codigo = 3;.
   - Agora digite 3. O combate acontece, o Titan é atualizado primeiro e a atualização do Bravo falha porque ele não existe mais.
   - Aparece "Transação desfeita, nenhum dos dois robôs foi alterado no banco.".
   - Confira com SELECT * FROM robo; que o Titan continua com os mesmos valores de antes.
