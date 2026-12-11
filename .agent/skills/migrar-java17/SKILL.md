Markdown
---
name: migrar-java17
description: Regras de migracao do Calamus 2 para Java 17, banco H2 e validacao de datas.
---

# Diretrizes de Migração — Projeto Calamus 2 (Java 17 + H2)

## 1. Contexto e Stack Tecnológica
- **Sistema:** Calamus 2 (sistema contábil originalmente migrado de VB6 para Java 2 em 2005/2006).
- **Target:** Java 17 LTS, projeto Apache Ant compatível com NetBeans 17 (`build.xml` e `nbproject/`).
- **Interface Gráfica (Swing):** Escrever e manter componentes Java Swing 100% em código Java puro. Não depender nem gerar metadados `.form` do GUI Builder (Matisse), garantindo total legibilidade e manutenção via código.
- **Limpeza de Legado (Proibições):**
  - Remover ou ignorar completamente qualquer referência a **Firebird** (ex.: `ConectarFirebird.java`).
  - Remover completamente qualquer referência ou classe de **Impressora Matricial** (ex.: `PrinterMatrixDiario.java`, `PrinterMatrixImpressora.java`, `PrinterMatrixPlanoDeContas.java`).
  - Ignorar arquivos duplicados de backup (ex.: `Copy of ...`).
  - Substituir toda conexão **SQLite** pelo banco **H2**.

## 2. Banco de Dados H2 (`Calamus`)
- **Motor:** H2 Database Engine (modo embutido local, arquivo de banco chamado `Calamus` dentro da pasta `bd/`, ex.: `jdbc:h2:./bd/Calamus`).
- **Acesso Centralizado:** Toda consulta e persistência deve passar pelas classes de acesso a dados (`SelectApp.java` / `InsertApp.java`), usando `PreparedStatement` e `try-with-resources`.
- **Regra Crítica de Datas no Banco:** Todas as colunas originalmente definidas como `DATE` no SQLite devem ser criadas no H2 como **`VARCHAR(8)`** armazenando strings no formato **`AAAAMMDD`**. Nunca usar `java.sql.Date` ou tipos `DATE`/`TIMESTAMP` do SQL.
- **Esquema Oficial das 6 Tabelas (H2):**

sql
CREATE TABLE IF NOT EXISTS Lancamaux (
clave INTEGER PRIMARY KEY NOT NULL,
datalancam VARCHAR(8) NOT NULL,
debitoreduzido INTEGER NOT NULL,
debitolongo VARCHAR(20) NOT NULL,
creditoreduzido INTEGER NOT NULL,
creditolongo VARCHAR(20) NOT NULL,
valordebito DECIMAL(15,2) NOT NULL,
valorcredito DECIMAL(15,2) NOT NULL,
codigohistorico INTEGER NOT NULL,
complemento VARCHAR(60),
naoprimeiraformula INTEGER NOT NULL,
nomecontadebito VARCHAR(40) NOT NULL,
nomecontacredito VARCHAR(40) NOT NULL,
textocodigohistorio VARCHAR(60),
valorpartida VARCHAR(20)
);

CREATE TABLE IF NOT EXISTS historicos (
    codigohistorico INTEGER PRIMARY KEY NOT NULL,
    textohistorico VARCHAR(40)
);

CREATE TABLE IF NOT EXISTS lancamentos (
    clave INTEGER PRIMARY KEY NOT NULL,
    datalancam VARCHAR(8) NOT NULL,
    debitoreduzido INTEGER NOT NULL,
    debitolongo VARCHAR(20) NOT NULL,
    creditoreduzido INTEGER NOT NULL,
    creditolongo VARCHAR(20) NOT NULL,
    valordebito DECIMAL(15,2) NOT NULL,
    valorcredito DECIMAL(15,2) NOT NULL,
    codigohistorico INTEGER NOT NULL,
    complemento VARCHAR(60),
    naoprimeiraformula INTEGER NOT NULL,
    nomecontadebito VARCHAR(40) NOT NULL,
    nomecontacredito VARCHAR(40) NOT NULL,
    textocodigohistorio VARCHAR(60),
    valorpartida VARCHAR(20)
);

CREATE TABLE IF NOT EXISTS parametrosfixos (
    nomeempresa VARCHAR(30),
    endereco VARCHAR(30),
    cep VARCHAR(10),
    cidade VARCHAR(30),
    Estado VARCHAR(2),
    CGC VARCHAR(20),
    inscricaoestadual VARCHAR(20),
    inscricaomunicipal VARCHAR(20),
    juntacomercial VARCHAR(30)
);

CREATE TABLE IF NOT EXISTS parametrosvariaveis (
    mascara VARCHAR(20) NOT NULL,
    ultimaconta INTEGER,
    ultimohistorico INTEGER,
    ultimaclave INTEGER,
    periodocontabilinicio VARCHAR(8),
    periodocontabilfim VARCHAR(8)
);

CREATE TABLE IF NOT EXISTS planodecontas (
    codigoreduzido INTEGER PRIMARY KEY NOT NULL,
    TIPODECONTA VARCHAR(2) NOT NULL,
    CODIGODECLASSIFICACAO VARCHAR(20),
    NOMEDACONTA VARCHAR(40),
    SALDOINICIACAO INTEGER,
    GRAU INTEGER,
    DATAINIC VARCHAR(8),
    DATAFIN VARCHAR(8),
    SALDINICDEB DECIMAL(15,2),
    SALDINICCRED DECIMAL(15,2),
    MOVDEB DECIMAL(15,2),
    MOVCRED DECIMAL(15,2),
    SALDFINDEB DECIMAL(15,2),
    SALDFINCRED DECIMAL(15,2)
);

## 3. Regra Universal de Validação e Formatação de Datas
- **Armazenamento e Padrão Interno:** Sempre `String` de 8 dígitos no formato **`AAAAMMDD`** (ex.: `"20260115"`).
- **Entrada do Usuário (UI):** Todo campo de data em formulários Swing deve aceitar digitação nos formatos:
  - `ddmmaa` (6 dígitos — converter ano `aa` para `20aa`, ex.: `150126` -> `20260115`)
  - `ddmmaaaa` (8 dígitos iniciando por dia/mês válidos — converter para `aaaammdd`)
  - `aaaammdd` (8 dígitos — validar diretamente)
- **Implementação:** Utilizar `java.time.LocalDate` e `java.time.format.DateTimeFormatter` (`ResolverStyle.STRICT`) centralizados na classe utilitária `ValidadorData.java`. Bloquear datas inexistentes (ex.: 30/02) com `JOptionPane` claro antes de prosseguir.

## 4. Módulo Principal (`JavaCalamusTeste.java`)
- **Painel de Cabeçalho:** Exibe `Empresa` (`parametrosfixos.nomeempresa`), `Início do período` (`parametrosvariaveis.periodocontabilinicio`), `Fim do período` (`parametrosvariaveis.periodocontabilfim`) e `Máscara` (`parametrosvariaveis.mascara`).
- **Botões de Módulos:** Plano de contas, Históricos, Lançamentos, Relatórios, Exportação, Importação, Consultar Geral, Consultar contas, Parâmetros, Ferramentas e Sair.
- **Regra de Primeiro Acesso (Banco Vazio):**
  - Ao iniciar, consultar `parametrosfixos` e `parametrosvariaveis` via `SelectApp`.
  - Se não houver registros cadastrados, exibir popup (`JOptionPane.WARNING_MESSAGE`) avisando que os dados da empresa, período e máscara devem ser preenchidos imediatamente nos botões **Parâmetros Fixos** e **Parâmetros Variáveis**.
  - Manter todos os demais botões de módulos **desabilitados (`setEnabled(false)`)**, deixando ativos apenas **Parâmetros** e **Sair** até que os parâmetros básicos existam no banco H2.

## 5. Fluxo de Trabalho Incremental
1. Nunca alterar todos os 90 arquivos de uma vez. Trabalhar módulo por módulo.
2. Sempre validar se a compilação Ant (`ant compile` ou `ant jar`) passa sem erros após cada entrega.
3. Antes de finalizar uma etapa, verificar se o driver H2 (`h2-*.jar`) está devi