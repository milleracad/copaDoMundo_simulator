# ⚽ Simulação de Torneio de Futebol (Copa do Mundo)

## 🎯 Sobre o Projeto
Este projeto consiste em uma **simulação institucional desenvolvida em Java** que calcula e exibe a progressão de um torneio de futebol, inspirado na **Copa do Mundo**.

A aplicação simula:
- **Fase de Grupos**, com cálculo de estatísticas como pontos, vitórias, empates, derrotas e saldo de gols;
- **Fase Eliminatória (Mata-Mata)**, avançando até a definição do campeão por meio de resultados aleatórios.

O foco principal é demonstrar a aplicação de **conceitos de Programação Orientada a Objetos (POO)**, como:
- Criação e organização de classes;
- Encapsulamento;
- Uso de coleções (`List` e `Map`) para gerenciar a lógica de um evento complexo.

---

## 🛠️ Tecnologias Utilizadas
- **Linguagem:** Java (versão 17 ou superior)
- **Ambiente de Execução:** JVM (Java Virtual Machine)
- **IDE Recomendada:** IntelliJ IDEA ou Eclipse

---

## ⚙️ Estrutura do Projeto
O projeto é composto pelas seguintes classes principais, localizadas no pacote `copaDoMundo`:

| Classe | Responsabilidade |
|------|------------------|
| `Torneio.java` | Orquestra toda a simulação (criação de grupos e execução das fases). |
| `Grupo.java` | Gerencia as seleções de um grupo e calcula a classificação utilizando `Comparator`. |
| `Partida.java` | Define um confronto, registra o resultado (placar/pênaltis) e determina o vencedor. |
| `Selecao.java` | Representa uma equipe, contendo apenas o nome da seleção. |
| `Estatisticas.java` | Armazena os dados de desempenho de uma seleção (P, V, E, D, GP, GC, SG). |
| `Main.java` | Ponto de entrada da aplicação e responsável pela ordem de execução. |

---

## ▶️ Como Executar o Projeto

### 📌 Pré-requisitos
- Java Development Kit (**JDK**) instalado
- IDE Java ou terminal configurado para compilação e execução

---

### 💻 Execução via Terminal

#### 1️⃣ Clone o repositório
```bash
git clone https://github.com/[SEU_USUARIO]/[SEU_REPOSITORIO]
cd [nome-do-seu-projeto]
2️⃣ Compile as classes
Assumindo que os arquivos .java estejam no diretório src e a saída vá para bin:

bash
Copiar código
javac -d bin src/copaDoMundo/*.java
3️⃣ Execute a aplicação
bash
Copiar código
java -cp bin copaDoMundo.Main
A simulação será executada exibindo:

Resultados da fase de grupos;

Tabelas de classificação;

Confrontos e resultado final da fase eliminatória.

💡 Próximos Passos e Melhorias (Roadmap)
 Implementar uma lógica de pênaltis mais detalhada, substituindo o sorteio booleano.

 Adicionar a simulação da disputa de Terceiro Lugar.

 Utilizar arquivos externos (CSV ou JSON) para carregar as seleções, evitando inicialização manual.

 Implementar um sistema de Seed/Potência, tornando os resultados mais realistas do que a aleatoriedade pura.

