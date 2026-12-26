# JAVACALAMUS 2

## História do Projeto

Na década de 1990, uma empresa catarinense lançou um livro descrevendo um miniprograma de contabilidade chamado **Coringa**, que vinha em um disquete dentro do próprio livro. Este sistema contábil encontrou o seu fim em 1999 por um motivo embutido dentro do próprio programa: indicava o ano por um número de dois dígitos — `99` representava 1999 e o número seguinte, truncado para dois dígitos, representaria 1900 ou 1910. Não havia opção para outro sistema contábil que coubesse dentro de um disquete. Todos os sistemas contábeis existentes já eram enormes, feitos para escritórios de contabilidade com dezenas ou mesmo centenas de clientes tendo seus dados contabilizados por um exército de digitadores.

Em 1999, desenvolvi um minissistema em **Visual Basic 6.0** com o **Access** como banco de dados embutido, chamado **Calamus**. Este minissistema começou a rodar no **Windows 95** e terminou no **Windows 10** sem sofrer qualquer modificação nesse período. Deixou de rodar no **Windows 11**, pois era de 32 bits.

Em 2006, comecei a reescrever o programa em **Java** no IDE **NetBeans**, com interface gráfica e banco de dados embutido **SQLite 3.0**. Aí veio o **SPED** e desenvolvi um programa complementar em **PHP-GTK** desktop. A seguir, em Java, desenvolvi uma série de aplicativos de uso próprio e o **JavaCalamus** ficou esquecido até 2026.

Com o advento do **Gemini**, do **Antigravity (AG)** e juntando o **Git**, o **GitHub** e continuando usando o NetBeans — agora **NetBeans 17** e **Java 17** — e substituindo o SQLite pelo **H2** por sugestão do Gemini, resolvi atualizar o programa para o Java 17, modernizá-lo e concluir algumas partes que não chegaram a ser feitas.

Foi criado também um aplicativo auxiliar, que não existia anteriormente, chamado **CalamusManut2**, que permite criar o banco de dados H2 com todas as tabelas, definir a data inicial e final do exercício e definir a máscara do código contábil em um formato como **`R.TT.TT.AAA`**, onde:
* **R** = Raiz
* **T** = Título
* **A** = Analítico

### Processo de Desenvolvimento e Modernização

O processo utilizado foi o seguinte:
1. Escolhia uma parte do **JavaCalamus2** (chamada de *módulo*), fazia uma descrição do módulo e de seus requisitos e submetia ao **Gemini**.
2. O Gemini gerava os *prompts* e *skills* para as regras que se aplicavam a todo o aplicativo (e não apenas ao módulo em questão).
3. Copiava o *prompt* e as *skills* no **Antigravity (AG)**, que executava a modernização do código.
4. Terminada a fase no Antigravity, executava o **Clean and Build** no NetBeans e testava rapidamente.
5. Paralelamente, o Gemini gerava as instruções para o Git, que eu executava localmente no **Git Bash**, e depois fazia o `push` para o GitHub.

---

## 1. Visão Geral e Arquitetura

Os dois sistemas operam em **Java 17 LTS**, interface **Swing pura** (sem `.form`), relatórios em **HTML UTF-8 (A4)** e banco de dados **H2** (`bd/Calamus.mv.db`), com aritmética monetária exata em **`BigDecimal`** (escala 2, `HALF_UP`).

| Sistema | Papel principal | Repositório / Branch |
| :--- | :--- | :--- |
| **`CalamusManut2`** | Criação de bancos H2, manutenção de tabelas e parametrização inicial do exercício. | `ottofuch/CalamusManut2` (`main`) |
| **`JavaCalamus2`** | Operação contábil diária (lançamentos simples/múltiplos, conferências e relatórios HTML A4). | `ottofuch/JavaCalamus2` (`migracao-java17`) |

> **Regra operacional:** feche o **`JavaCalamus2`** antes de realizar alterações diretas de manutenção no banco pelo **`CalamusManut2`**, evitando bloqueio no arquivo `Calamus.mv.db`.

---

## 2. Como Executar (Windows, Linux e macOS)

Organize a pasta de execução (por exemplo, `Calamus2-2027/`) copiando a pasta **`dist/`** e colocando a subpasta **`bd/`** (com o banco H2) **dentro de `dist/`**:

```text
Calamus2-2027/
└── dist/
    ├── JavaCalamusTeste.jar
    ├── bd/
    │   └── Calamus.mv.db
    └── (arquivo lançador abaixo)