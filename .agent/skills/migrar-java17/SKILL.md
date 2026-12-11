Markdown

\---

name: migrar-java17

description: Regras de arquitetura, banco de dados H2, validação de datas e migração de telas Swing do projeto contábil Calamus 2 para Java 17 LTS no NetBeans 17.

\---



\# Diretrizes de Migração — Projeto Calamus 2 (Java 17 + H2)



\## 1. Contexto e Stack Tecnológica

\- \*\*Sistema:\*\* Calamus 2 (sistema contábil originalmente migrado de VB6 para Java 2 em 2005/2006).

\- \*\*Target:\*\* Java 17 LTS, projeto Apache Ant compatível com NetBeans 17 (`build.xml` e `nbproject/`).

\- \*\*Interface Gráfica (Swing):\*\* Escrever e manter componentes Java Swing 100% em código Java puro. Não depender nem gerar metadados `.form` do GUI Builder (Matisse), garantindo total legibilidade e manutenção via código.

\- \*\*Limpeza de Legado (Proibições):\*\*

&#x20; - Remover ou ignorar completamente qualquer referência a \*\*Firebird\*\* (ex.: `ConectarFirebird.java`).

&#x20; - Remover completamente qualquer referência ou classe de \*\*Impressora Matricial\*\* (ex.: `PrinterMatrixDiario.java`, `PrinterMatrixImpressora.java`, `PrinterMatrixPlanoDeContas.java`).

&#x20; - Ignorar arquivos duplicados de backup (ex.: `Copy of ...`).

&#x20; - Substituir toda conexão \*\*SQLite\*\* pelo banco \*\*H2\*\*.



\## 2. Banco de Dados H2 (`Calamus`)

\- \*\*Motor:\*\* H2 Database Engine (modo embutido local, arquivo de banco chamado `Calamus` dentro da pasta `bd/`, ex.: `jdbc:h2:./bd/Calamus`).

\- \*\*Acesso Centralizado:\*\* Toda consulta e persistência deve passar pelas classes de acesso a dados (`SelectApp.java` / `InsertApp.java`), usando `PreparedStatement` e `try-with-resources`.

\- \*\*Regra Crítica de Datas no Banco:\*\* Todas as colunas originalmente definidas como `DATE` no SQLite devem ser criadas no H2 como \*\*`VARCHAR(8)`\*\* armazenando strings no formato \*\*`AAAAMMDD`\*\*. Nunca usar `java.sql.Date` ou tipos `DATE`/`TIMESTAMP` do SQL.

\- \*\*Esquema Oficial das 6 Tabelas (H2):\*\*



```sql

CREATE TABLE IF NOT EXISTS Lancamaux (

&#x20;   clave INTEGER PRIMARY KEY NOT NULL,

&#x20;   datalancam VARCHAR(8) NOT NULL,

&#x20;   debitoreduzido INTEGER NOT NULL,

&#x20;   debitolongo VARCHAR(20) NOT NULL,

&#x20;   creditoreduzido INTEGER NOT NULL,

&#x20;   creditolongo VARCHAR(20) NOT NULL,

&#x20;   valordebito DECIMAL(15,2) NOT NULL,

&#x20;   valorcredito DECIMAL(15,2) NOT NULL,

&#x20;   codigohistorico INTEGER NOT NULL,

&#x20;   complemento VARCHAR(60),

&#x20;   naoprimeiraformula INTEGER NOT NULL,

&#x20;   nomecontadebito VARCHAR(40) NOT NULL,

&#x20;   nomecontacredito VARCHAR(40) NOT NULL,

&#x20;   textocodigohistorio VARCHAR(60),

&#x20;   valorpartida VARCHAR(20)

);



CREATE TABLE IF NOT EXISTS historicos (

&#x20;   codigohistorico INTEGER PRIMARY KEY NOT NULL,

&#x20;   textohistorico VARCHAR(40)

);



CREATE TABLE IF NOT EXISTS lancamentos (

&#x20;   clave INTEGER PRIMARY KEY NOT NULL,

&#x20;   datalancam VARCHAR(8) NOT NULL,

&#x20;   debitoreduzido INTEGER NOT NULL,

&#x20;   debitolongo VARCHAR(20) NOT NULL,

&#x20;   creditoreduzido INTEGER NOT NULL,

&#x20;   creditolongo VARCHAR(20) NOT NULL,

&#x20;   valordebito DECIMAL(15,2) NOT NULL,

&#x20;   valorcredito DECIMAL(15,2) NOT NULL,

&#x20;   codigohistorico INTEGER NOT NULL,

&#x20;   complemento VARCHAR(60),

&#x20;   naoprimeiraformula INTEGER NOT NULL,

&#x20;   nomecontadebito VARCHAR(40) NOT NULL,

&#x20;   nomecontacredito VARCHAR(40) NOT NULL,

&#x20;   textocodigohistorio VARCHAR(60),

&#x20;   valorpartida VARCHAR(20)

);



CREATE TABLE IF NOT EXISTS parametrosfixos (

&#x20;   nomeempresa VARCHAR(30),

&#x20;   endereco VARCHAR(30),

&#x20;   cep VARCHAR(10),

&#x20;   cidade VARCHAR(30),

&#x20;   Estado VARCHAR(2),

&#x20;   CGC VARCHAR(20),

&#x20;   inscricaoestadual VARCHAR(20),

&#x20;   inscricaomunicipal VARCHAR(20),

&#x20;   juntacomercial VARCHAR(30)

);



CREATE TABLE IF NOT EXISTS parametrosvariaveis (

&#x20;   mascara VARCHAR(20) NOT NULL,

&#x20;   ultimaconta INTEGER,

&#x20;   ultimohistorico INTEGER,

&#x20;   ultimaclave INTEGER,

&#x20;   periodocontabilinicio VARCHAR(8),

&#x20;   periodocontabilfim VARCHAR(8)

);



CREATE TABLE IF NOT EXISTS planodecontas (

&#x20;   codigoreduzido INTEGER PRIMARY KEY NOT NULL,

&#x20;   TIPODECONTA VARCHAR(2) NOT NULL,

&#x20;   CODIGODECLASSIFICACAO VARCHAR(20),

&#x20;   NOMEDACONTA VARCHAR(40),

&#x20;   SALDOINICIACAO INTEGER,

&#x20;   GRAU INTEGER,

&#x20;   DATAINIC VARCHAR(8),

&#x20;   DATAFIN VARCHAR(8),

&#x20;   SALDINICDEB DECIMAL(15,2),

&#x20;   SALDINICCRED DECIMAL(15,2),

&#x20;   MOVDEB DECIMAL(15,2),

&#x20;   MOVCRED DECIMAL(15,2),

&#x20;   SALDFINDEB DECIMAL(15,2),

&#x20;   SALDFINCRED DECIMAL(15,2)

);

