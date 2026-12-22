Markdown
---
name: migrar-java17
description: Regras de migracao do Calamus 2 para Java 17, banco H2, validacoes contabeis e padrao de telas Swing.
---

# Diretrizes de Migração — Projeto Calamus 2 (Java 17 + H2)

## 1. Contexto e Stack Tecnológica
- **Sistema:** Calamus 2 (sistema contábil originalmente migrado de VB6 para Java 2 em 2005/2006).
- **Target:** Java 17 LTS, projeto Apache Ant compatível com NetBeans 17 (`build.xml` e `nbproject/`).
- **Interface Gráfica (Swing):** Escrever e manter componentes Java Swing 100% em código Java puro. Não depender nem gerar metadados `.form` do GUI Builder (Matisse).
- **Limpeza de Legado (Proibições):**
  - Remover ou ignorar completamente qualquer referência a **Firebird** (ex.: `ConectarFirebird.java`).
  - Remover completamente qualquer referência ou classe de **Impressora Matricial** (ex.: `PrinterMatrixDiario.java`, `PrinterMatrixImpressora.java`, `PrinterMatrixPlanoDeContas.java`).
  - Ignorar arquivos duplicados de backup (ex.: `Copy of ...`).
  - Substituir toda conexão **SQLite** pelo banco **H2**.

## 2. Banco de Dados H2 (`Calamus`)
- **Motor:** H2 Database Engine embutido (`jdbc:h2:./bd/Calamus`, usuário `sa`, senha vazia).
- **Acesso Centralizado:** Toda consulta e persistência deve passar por `SelectApp.java` usando `PreparedStatement` e `try-with-resources`.
- **Regra Crítica de Datas no Banco:** Todas as colunas de data devem ser **`VARCHAR(8)`** no formato **`AAAAMMDD`**. Nunca usar `java.sql.Date` ou tipos `DATE`/`TIMESTAMP` do SQL.
- **Larguras Ajustadas para Integridade:** `complemento` usa `VARCHAR(70)`; `nomeempresa` e `endereco` usam `VARCHAR(40)`.

## 3. Regra Universal de Validação e Formatação de Datas
- **Armazenamento e Padrão Interno:** Sempre `String` de 8 dígitos no formato **`AAAAMMDD`** (ex.: `"20261212"`).
- **Entrada do Usuário (UI):** Todo campo de data em formulários Swing deve aceitar digitação nos formatos:
  - `ddmmaa` (6 dígitos — converter ano `aa` para `20aa`, ex.: `121226` -> `20261212`)
  - `ddmmaaaa` (8 dígitos — converter para `aaaammdd`)
  - `aaaammdd` (8 dígitos — validar diretamente)
- **Implementação:** Utilizar `java.time.LocalDate` e `java.time.format.DateTimeFormatter` (`ResolverStyle.STRICT`) centralizados em `ValidadorData.java`. Bloquear datas inexistentes (ex.: 30/02) com `JOptionPane` claro. Nenhum lançamento contábil pode ocorrer fora de `[periodocontabilinicio, periodocontabilfim]`.

## 4. Regras de Negócio — Parâmetros Fixos e Variáveis
### 4.1 Parâmetros Fixos (`parametrosfixos`)
- `nomeempresa` (`VARCHAR(40)`): obrigatório; pode ser alterado posteriormente (ex.: mudança de razão social ou tipo societário).
- `endereco` (`VARCHAR(40)`): obrigatório; pode ser alterado posteriormente.
- `cep` (`VARCHAR(10)`): obrigatório; formato `xxxxx-xxx` (apenas dígitos numéricos + hífen).
- `cidade` (`VARCHAR(30)`): obrigatório.
- `Estado` (`VARCHAR(2)`): obrigatório; exatamente 2 letras maiúsculas (UF brasileira válida).
- `CGC` (`VARCHAR(20)`): obrigatório; **imutável após a primeira gravação** durante toda a existência da empresa. Formato `XX.XXX.XXX/XXXX-XX` (14 caracteres úteis: aceita CNPJ numérico tradicional ou o novo **CNPJ alfanumérico** vigente desde julho/2026, com letras `A-Z` e dígitos `0-9` nas 12 primeiras posições e dígitos verificadores numéricos nas 2 últimas).
- `inscricaoestadual` (`VARCHAR(20)`), `inscricaomunicipal` (`VARCHAR(20)`), `juntacomercial` (`VARCHAR(30)`): preenchimento livre e opcional (podem ficar em branco; `juntacomercial` também comporta registro em Cartório de Registro Civil de Pessoas Jurídicas, Notas ou OAB).

### 4.2 Parâmetros Variáveis (`parametrosvariaveis`)
- `mascara` (`VARCHAR(20)`): obrigatória; **imutável dentro do exercício** (só pode ser alterada no início de um exercício e mediante reformulação global do Plano de Contas). Define a estrutura de `CODIGODECLASSIFICACAO` usando apenas dígitos e ponto (`.`), sem ponto no início/fim e sem dois pontos consecutivos (`..`). Raízes de 1 dígito: `1` Ativo, `2` Passivo, `3` Despesas, `4` Receitas, `5` Encerramento, `6`–`9` especiais/compensação. Último grupo representa conta **Analítica** (única que recebe lançamentos); grupos intermediários representam contas **Sintéticas** (ex.: `x.xx.xx.xxx`).
- `periodocontabilinicio` / `periodocontabilfim` (`VARCHAR(8)`): obrigatórios; datas em `AAAAMMDD` (entrada aceita `ddmmaa` ou `aaaammdd`), com início menor ou igual ao fim.
- `ultimaconta`, `ultimohistorico`, `ultimaclave` (`INTEGER`): campos legados sem uso funcional ativo, mantidos apenas por compatibilidade estrutural.

## 5. Padrão Universal de Telas de Cadastro (Máquina de Estados)
Aplicável a todos os módulos cadastrais (Parâmetros, Plano de Contas, Históricos, etc.):
- **Variável de Estado (`int statusOperacao`):**
  - `0` = **INATIVO** (navegação/consulta)
  - `1` = **INCLUINDO**
  - `2` = **ALTERANDO**
- **Label de Status:** Exibe `INATIVO`, `INCLUINDO` ou `ALTERANDO` dentro de um painel/moldura que muda de cor conforme o estado (preservar as cores definidas no código legado de cada tela).
- **Comportamento dos Botões:**
  - **Incluir:** guarda estado anterior dos campos para eventual restauração, limpa os campos editáveis, calcula automaticamente o próximo código sequencial (`MAX(codigo) + 1`, ou `1` se tabela vazia), muda estado para `1` (`INCLUINDO`) e bloqueia todos os botões exceto **Gravar** e **Cancelar**.
  - **Alterar:** mantém os valores atuais, muda estado para `2` (`ALTERANDO`) e bloqueia todos os botões exceto **Gravar** e **Cancelar** (respeitando campos imutáveis como `CGC` após gravado ou `mascara` com plano/exercício ativo).
  - **Clique em Botão Bloqueado:** se o usuário acionar qualquer botão bloqueado enquanto `statusOperacao != 0`, exibir popup informando que há uma operação em curso e que é necessário gravar ou cancelar antes de sair.
  - **Cancelar:** restaura os valores anteriores dos campos, volta estado para `0` (`INATIVO`) e desbloqueia os botões.
  - **Gravar:** só executa se `statusOperacao` for `1` ou `2` (se for `0`, exibe popup avisando que nenhuma operação está em curso). Valida campos obrigatórios, executa `INSERT` ou `UPDATE` no H2 e volta estado para `0` (`INATIVO`).
  - **Excluir:** valida integridade referencial antes de apagar (ex.: conta contábil ou histórico já usado em `lancamentos` ou `Lancamaux` não pode ser excluído nem alterado).
  - **Navegação e Busca:** botões `<<` (primeiro), `<` (anterior), `>` (próximo), `>>` (último) e campos de pesquisa rápida por código reduzido/classificação.
## 6. Módulo Principal (`JavaCalamusTeste.java`)
- **Painel de Cabeçalho:** Exibe `Empresa`, `Início do período`, `Fim do período` e `Máscara`.
- **Regra de Primeiro Acesso (Banco Vazio):** Se `parametrosfixos` ou `parametrosvariaveis` estiverem vazias, exibe popup de alerta e mantém habilitados apenas **Parâmetros** e **Sair** até o preenchimento.
## 7. Regras de Negócio — Módulo de Lançamentos (`lancamentos` e `Lancamaux`)
- **Chave Primária (`clave`):** Imutável após gravada. Ao acionar **Incluir**, calcular `MAX(clave) + 1` considerando o maior valor encontrado entre `lancamentos` e `Lancamaux` (ou `1` se ambas estiverem vazias).
- **Data do Lançamento (`datalancam`):** Armazenada em `VARCHAR(8)` (`AAAAMMDD`). Entrada aceita `ddmmaa`, `ddmmaaaa` ou `aaaammdd` via `ValidadorData.java`. **Bloqueio de período:** a data deve estar obrigatoriamente dentro de `[periodocontabilinicio, periodocontabilfim]` definido em `parametrosvariaveis`.
- **Contas Contábeis (Débito e Crédito) — Preenchimento Bidirecional:**
  - O usuário pode informar o **código reduzido** (`debitoreduzido` / `creditoreduzido`) **ou** o **código de classificação** (`debitolongo` / `creditolongo`, correspondente a `CODIGODECLASSIFICACAO` em `planodecontas`).
  - Ao preencher um deles, o sistema busca automaticamente no `planodecontas` o código complementar e o nome da conta (`nomecontadebito` / `nomecontacredito`).
  - **Exigência de Conta Analítica:** Apenas contas com `TIPODECONTA = 'A'` podem receber lançamentos (bloquear contas `R` ou `S`). Em lançamento simples, `debitoreduzido` e `creditoreduzido` não podem ser iguais.
- **Lançamento Simples (1ª Fórmula) vs. Lançamento Múltiplo (`naoprimeiraformula`):**
  - **Lançamento Simples:** Ambas as contas (débito e crédito) são informadas (> 0). O campo `naoprimeiraformula` recebe automaticamente **`0`**.
  - **Gatilho de Lançamento Múltiplo:** Quando o usuário preenche uma conta (> 0) e informa **`0`** na contrapartida (ex.: `debitoreduzido = 15` e `creditoreduzido = 0`, ou vice-versa), o módulo identifica um lançamento múltiplo, atribui ao campo `naoprimeiraformula` o número da `clave` da primeira partida e **chaveia automaticamente para o Módulo de Lançamentos Múltiplos (`Lancamaux`)**, levando os dados já digitados (data, clave, primeira conta, valor, histórico, complemento). Todas as partidas e contrapartidas desse lançamento múltiplo compartilham esse mesmo valor em `naoprimeiraformula`.
- **Valores (`valorpartida`, `valordebito`, `valorcredito`):**
  - Na tela principal de Lançamentos digita-se um único valor textual em `valorpartida` (sem separador de milhares, aceitando vírgula ou ponto decimal com até 2 casas decimais, maior que zero).
  - Converter vírgula (`,`) para ponto (`.`) para armazenamento numérico `DECIMAL(15,2)` no H2: no lançamento simples, `valordebito` e `valorcredito` recebem esse mesmo valor convertido.
- **Histórico (`codigohistorico`, `textocodigohistorio`, `complemento`):**
  - Buscar `codigohistorico` em `historicos` e preencher automaticamente `textocodigohistorio`. `complemento` aceita texto complementar até 70 caracteres (conforme ajuste de integridade no H2).
- **Controles da Tela:**
  - Máquina de estados padrão (`0 = INATIVO`, `1 = INCLUINDO`, `2 = ALTERANDO`), botões de navegação `<<`, `<`, `>`, `>>` e pesquisa (**Achar**).
  - Botões inferiores **Plano de Contas** e **Históricos** abrem as respectivas telas/consultas diretamente sem perder o contexto.
  - Botões superiores de Lançamento Múltiplo (**Excluir**, **Alterar Data**, **Molde**) e relatórios (**Razão**, **Balancete**) permanecem preservados/conectados para as próximas etapas.

## 8. Regras de Negócio — Módulos `LancamAux` (Lançamentos Múltiplos) e `EditarLancamAux`

### 8.1 Separação de Responsabilidades e Layout
- **`LancamAux` (Lançamentos Múltiplos):** Atua exclusivamente no fluxo de múltiplas partidas iniciado pelo módulo `Lancamentos`.
- **`EditarLancamAux`:** Novo módulo separado (GUI + classe de dados/controle seguindo o padrão do projeto) dedicado a inspecionar e editar registros temporários contidos na tabela `LancamAux` (por exemplo, oriundos futuramente da importação de lançamentos), sem misturar esse uso dentro da tela de Lançamentos Múltiplos.
- **Remoção de Grade Inferior:** Em **ambos** os módulos (`LancamAux` e `EditarLancamAux`), **remover** a tabela/grade exibida na parte inferior do formulário legado.

### 8.2 Regras do Módulo `LancamAux` (Lançamentos Múltiplos)
- **Barra Superior e Máquina de Estados:** Botões tradicionais `Incluir`, `Alterar`, `Cancelar`, `Excluir`, `Gravar`, além da navegação `[«]`, `[<]`, `[>]`, `[»]`, mantendo a máquina de estados padrão (`statusOperacao`: `0 = INATIVO`, `1 = INCLUINDO`, `2 = ALTERANDO`).
- **Campos de Partida:** Semelhantes ao módulo `Lancamentos` (Partida Simples): Débito, Crédito, Valor (manipulado com `BigDecimal`), Histórico e Complemento (`VARCHAR(70)`).
- **Campo `Data`:** Já vem preenchido a partir do lançamento chamador e é **imutável** nesta tela.
- **Identificação do Lote (`naoprimeiraformula` / CNPF):** Todas as partidas do lançamento múltiplo compartilham o campo `naoprimeiraformula` (também chamado de CNPF), contendo a `clave` da primeira partida criada no módulo `Lancamentos`.
- **Inicialização da Tabela `LancamAux`:** Antes de iniciar o módulo `LancamAux` a partir de `Lancamentos`, a tabela `LancamAux` é esvaziada/zerada e recebe os dados iniciais do lote.
- **Totalizadores em Tela:** Exibe `Soma Débitos`, `Soma Créditos` e `Diferença` (`Soma Débitos - Soma Créditos`), calculados com `BigDecimal`.
- **Exclusão Lógica (Toggle):**
  - Clicar em `Excluir` **não** apaga fisicamente a linha da tabela `LancamAux`; apenas marca o registro como excluído logicamente.
  - Registros marcados como excluídos são exibidos em **vermelho** quando acessados pela navegação e **não entram** nas somas (`Soma Débitos`, `Soma Créditos`, `Diferença`).
  - Ao acessar um registro excluído e clicar em `Excluir` novamente, a exclusão é desfeita (registro é reincluído) e volta a participar das somas com aparência normal.
- **Botão `Gravar Sem os Registros Excluídos`:**
  - Só pode concluir a operação quando `Diferença == 0,00` (usando `BigDecimal`). Se diferente de zero, exibir aviso em popup e bloquear.
  - Quando `Diferença == 0,00`, grava na tabela `lancamentos` apenas os registros de `LancamAux` que **não** estão marcados como excluídos.
- **Botões Auxiliares de Consulta:** `Lançamentos`, `Plano de Contas`, `Históricos`.
- **Botão `Voltar`:** No módulo `LancamAux` (Lançamentos Múltiplos), cancela todo o lançamento múltiplo e retorna ao módulo chamador `Lancamentos`.

### 8.3 Regras do Novo Módulo `EditarLancamAux`
- **Finalidade:** Permite inspecionar e editar registros temporariamente armazenados na tabela `LancamAux` (sem a tabela/grade inferior).
- **Controles:** Segue o mesmo padrão de botões (`Incluir`, `Alterar`, `Cancelar`, `Excluir`, `Gravar`), máquina de estados (`statusOperacao`: `0 = INATIVO`, `1 = INCLUINDO`, `2 = ALTERANDO`), navegação (`[«]`, `[<]`, `[>]`, `[»]`) e botões de consulta (`Lançamentos`, `Plano de Contas`, `Históricos`).
- **Botão `Voltar`:** Apenas sai do módulo; se houver edição não gravada (`statusOperacao != 0`), alertar o usuário que a edição em curso será perdida antes de fechar.

## 9. Arquitetura de Módulos e Regras de Negócio — Módulo Ramo Exportação e Módulos Folha

### 9.1 Arquitetura e Nomenclatura Oficial
- **Módulo Raiz:** Tela principal de entrada (`JavaCalamusTeste.java`).
- **Módulos Ramos:** Telas intermediárias que apenas chamam outros módulos (ex.: módulo `Exportação` — `ExportarGui.java`).
- **Módulos Folhas:** Telas que executam as funções finais do sistema (mesmo quando chamam telas auxiliares ou de consulta).

### 9.2 Regras Gerais de Exportação
- **Separador de Campos:** Ponto e vírgula (`;`) em **todas** as exportações.
- **Datas:** Sempre tratadas como `String` (`AAAAMMDD`) via `ValidadorData.java`, sem `java.sql.Date` / Firebird.
- **Valores Numéricos:** Sempre manipulados com `BigDecimal` (escala fixa de 2 casas decimais para valores monetários).
- **Tecnologia:** Swing 100% em código Java puro (sem `.form`), acesso ao H2 via `SelectApp` / `PreparedStatement` com `try-with-resources`.

### 9.3 Estrutura do Módulo Ramo `Exportação` (`ExportarGui.java`)
- Chamado pelo botão `Exportação` do Módulo Raiz (`JavaCalamusTeste.java`).
- Contém os botões que chamam os 5 Módulos Folha de exportação:
  1. **Plano de Contas**
  2. **Históricos**
  3. **Lançamentos**
  4. **Dunga**
  5. **Tabela Auxiliar de Lançamentos (`LancamAux`)**

### 9.4 Especificação dos Módulos Folha de Exportação
- **Exportar Plano de Contas (`ExportarPlanoDeContasGui.java`) — 4 botões:**
  - `Caso Normal`: exporta `planodecontas` com os campos cadastrais (`codigoreduzido`, `TIPODECONTA`, `CODIGODECLASSIFICACAO`, `NOMEDACONTA`, `SALDOINICIACAO`, `GRAU`), exportando `DATAINIC` e `DATAFIN` como vazio `""` e os campos `SALDINICDEB`, `SALDINICCRED`, `MOVDEB`, `MOVCRED`, `SALDFINDEB`, `SALDFINCRED` e `vazio` como `0.0`.
  - `Caso Especial`: exporta todos os campos de `planodecontas` com seus conteúdos reais.
  - `Parâmetros Fixos`: exporta o conteúdo completo da tabela `parametrosfixos`.
  - `Parâmetros Variáveis`: exporta o conteúdo completo da tabela `parametrosvariaveis`.
- **Exportar Históricos (`ExportarHistoricosGui.java`):**
  - Exporta o conteúdo completo da tabela `historicos`.
- **Exportar Lançamentos (`ExportarLancamentosGui.java` / `ExcportarLancamentosGui.java`) — 3 opções/modos:**
  - `Toda Tabela`: exporta toda a tabela `lancamentos`.
  - `De um Período`: exibe os campos de data inicial e data final (aceitando `aaaammdd`, `ddmmaa` ou `ddmmaaaa` via `ValidadorData`) e um botão de confirmação para exportar apenas o período informado.
  - `De um Lançamento Múltiplo`: torna visível um campo para informar o código `CNPF` (`naoprimeiraformula`) e um botão para localizar e exportar os lançamentos daquele lote.
- **Exportar Dunga (`DungaGui.java`) — Saldo Inicial / Movimento / Saldo Final:**
  - Exibe no topo à esquerda a data inicial e a data final do período atual.
  - Ao lado, três `JRadioButton` (em `ButtonGroup`) para escolher entre `Saldo Inicial`, `Movimento` ou `Saldo Final` (padrão usual: `Saldo Final`, para inicializar o exercício seguinte).
  - Campo de texto para informar o `Complemento` que será gravado em todos os registros exportados.
- **Exportar Tabela Auxiliar de Lançamentos (`ExportarLancamAuxGui.java`):**
  - Exporta os registros momentaneamente armazenados na tabela `Lancamaux` (mesmo padrão `;`, Java 17 + H2 + `BigDecimal`).

## 10. Regras de Negócio — Módulo Ramo Importação e Módulos Folha

### 10.1 Arquitetura (Raiz → Ramo → Folhas)
- Botão `Importação` / `Importar` no Módulo Raiz (`JavaCalamusTeste.java`) chama o Módulo Ramo `Importação` (`ImportarGui.java`).
- O Módulo Ramo `Importação` contém os botões que chamam os 3 Módulos Folha:
  1. **Importar Plano de Contas** (`ImportarPlanoDeContasGui.java`)
  2. **Importar Históricos** (`ImportarHistoricosGui.java`)
  3. **Importar Lançamentos** (`ImportarLancamentosGui.java`)

### 10.2 Regras Gerais de Importação
- **Tecnologia:** Java 17 LTS, Swing 100% em código puro (sem `.form`), banco H2 via `SelectApp` / `PreparedStatement` com `try-with-resources`.
- **Datas:** Sempre tratadas como `String` (`AAAAMMDD`) via `ValidadorData.java`.
- **Valores Monetários:** Sempre manipulados com `BigDecimal` (escala de 2 casas decimais).
- **Separador de Campos:** Ponto e vírgula (`;`), mantendo leitura compatível caso haja arquivo legado delimitado por `^`.

### 10.3 Módulo Folha `Importar Plano de Contas` (`ImportarPlanoDeContasGui.java` — 3 botões)
- **Botões:** `Importar Plano de Contas`, `Importar Parâmetros Fixos` e `Importar Parâmetros Variáveis`.
- **Regra de Tabela Vazia:** Cada tabela (`parametrosfixos`, `parametrosvariaveis`, `planodecontas`) só pode ser importada se estiver **vazia**.
- **Pré-condição:** `planodecontas` só pode ser importada se as tabelas `parametrosfixos` e `parametrosvariaveis` já tiverem sido importadas (não estiverem vazias).
- **Validação Estrita de Máscara (Tudo ou Nada / Rollback Total):**
  - Durante a importação de `planodecontas`, cada código de classificação contábil (`CODIGODECLASSIFICACAO`) deve obedecer **exatamente** à máscara configurada em `parametrosvariaveis` (ex.: para máscara `9.99.99.999`, `1.03.07.127` é válido e `1.024.33.112` é inválido).
  - Se **qualquer** registro divergir da máscara (ou violar integridade estrutural), **nenhum registro** do plano é gravado (rollback/bloqueio total) e o sistema informa os detalhes de todas as linhas divergentes para correção.

### 10.4 Módulo Folha `Importar Históricos` (`ImportarHistoricosGui.java`)
- Importa a tabela `historicos` apenas se ela estiver **vazia**.

### 10.5 Módulo Folha `Importar Lançamentos` (`ImportarLancamentosGui.java` — fluxo em 2 estágios via `LancamAux`)
- **Botões Obrigatórios:**
  - `Esvaziar Arquivo Auxiliar`: limpa/zera a tabela `LancamAux`.
  - `Importar Lançamentos`: carrega o arquivo `.csv`/`.txt` selecionado (ou padrão) para a tabela temporária `LancamAux` (**nunca** diretamente para `lancamentos`).
  - `Validar Dados Importados`: executa todas as validações abaixo sobre os dados em `LancamAux`.
  - `Transferir Dados`: copia os registros de `LancamAux` para `lancamentos` somente se **todos** os registros forem aprovados na validação.
- **Regras de Validação em `LancamAux`:**
  - A soma da coluna de débitos deve ser **exatamente igual** à soma da coluna de créditos (`BigDecimal`, diferença `0,00`), inclusive conferindo o equilíbrio por lote de lançamento múltiplo (`naoprimeiraformula > 0`).
  - Para cada registro: confirmar que `codigoreduzido`, código contábil (`CODIGODECLASSIFICACAO`) e `NOMEDACONTA` existem em `planodecontas` e conferem entre si (tanto para a conta de débito quanto para a conta de crédito, quando informadas).
  - Confirmar que cada conta utilizada é **analítica** (`TIPODECONTA = 'A'`).
  - Confirmar que o código (`codigohistorico`) e o texto do histórico (`textocodigohistorio`, quando preenchido) existem e conferem com `historicos`.
  - Confirmar que a `data` (`datalancam`) é válida e está dentro do período definido em `parametrosvariaveis` (`[periodocontabilinicio, periodocontabilfim]`).
- **Modos de Importação e Numeração de `clave`:**
  - **Exercício inteiro:** requer `lancamentos` vazia; permite escolher entre **manter as `claves` do arquivo** (sem duplicidade) ou **gerar novas `claves` sequenciais começando em `1`**.
  - **Arquivos externos (`.csv` de outros sistemas, ex.: folha de pagamento, materiais):** aplica exatamente as mesmas validações, mas **sempre** gera novas `claves` sequenciais a partir de `MAX(clave) + 1` da tabela `lancamentos` (ajustando também `naoprimeiraformula` dos lotes múltiplos para as novas claves correspondentes).
- **Compatibilidade com Arquivos Dunga:** o fluxo legado de preparação de arquivos Dunga (`DungInic.txt`, `DungMov.txt`, `DungFin.txt`) é suportado sem operações destrutivas (`renameTo`), permitindo selecionar/carregar diretamente arquivos Dunga ou `.csv`/`.txt` para `LancamAux`.

## 11. Regras de Negócio — Módulo Consultar Geral (`P1014SwingTable.java`)
- **Acionamento:** Aberto pelo botão **F8 Consultar Geral** no Módulo Raiz (`JavaCalamusTeste.java`), preservando intacto o botão **Mostrar Tabela de Lançamentos** dentro de *Partida Simples* (`LancamentosGui.java`).
- **Tecnologia e Janela:** `JFrame` em Java Swing 100% código puro (sem `.form`), abrindo maximizado (`JFrame.MAXIMIZED_BOTH`) com `DISPOSE_ON_CLOSE` (nunca `EXIT_ON_CLOSE`, para não encerrar o Módulo Raiz).
- **Conexão H2:** Utiliza exclusivamente `SelectApp` (`jdbc:h2:./bd/Calamus`), exibindo a URL em campo `hostField` somente leitura (zero referências a `jdbc:sqlite`).
- **Listagem Dinâmica de Tabelas:** Ao abrir, consulta dinamicamente os metadados do banco H2 (`DatabaseMetaData.getTables` / `INFORMATION_SCHEMA.TABLES` no schema `PUBLIC`) para popular a `JComboBox` de tabelas, além da opção `"Consulta SQL personalizada"` (modo edição).
- **Carregamento Imediato e Grade:** Ao selecionar uma tabela na `JComboBox`, preenche automaticamente `SELECT * FROM <tabela>` no editor SQL (`JTextArea` monoespaçado em `JScrollPane`) e executa a consulta de imediato, exibindo os resultados em `JTable` com `AUTO_RESIZE_OFF` dentro de `JScrollPane` e modelo `QueryTableModel` não editável.
- **Atalhos:** **Executar SELECT** (`F5` / `Ctrl+Enter`) e **Voltar** (`F4`).
- **Segurança Estrita (Somente Leitura / Anti-SQL Injection):**
  - Permite exclusivamente consultas `SELECT` ou `WITH ... SELECT`.
  - Bloqueia múltiplos statements (`;`), comentários SQL (`--`, `/*`, `*/`) e palavras-chave de escrita, DDL ou execução de scripts (`INSERT`, `UPDATE`, `DELETE`, `DROP`, `ALTER`, `TRUNCATE`, `CREATE`, `MERGE`, `GRANT`, `REVOKE`, `CALL`, `SCRIPT`, `RUNSCRIPT`, `EXECUTE`, `EXEC`, `SHUTDOWN`, `BACKUP`, `CSVWRITE`, `FILE_WRITE`).
  - Todas as consultas são executadas com `conn.setReadOnly(true)`, `ResultSet.CONCUR_READ_ONLY` e `try-with-resources`.
- **Higiene da Pasta `bd/`:** A pasta `bd/` deve conter apenas os arquivos do banco H2 (`Calamus.mv.db` e `Calamus.trace.db`), sem arquivos legados SQLite (`.s3db`) ou temporários (`.txt`, `.csv`, `.bat`, `.xls`, `.ods`).

## 12. Regras de Negócio — Etapa 11 (Mostrar Tabela de Lançamentos, Gerar Novo Período, F9 Consultar Contas, F10 Ferramentas e Encerramento do Exercício)

### 12.1 Módulo Folha `Mostrar Tabela de Lançamentos` (`ConsultarLancamentosGui.java`)
- **Acionamento:** Raiz → Lançamentos → Partida Simples → **Mostrar Tabela de Lançamentos**.
- **Tecnologia e Janela:** `JDialog` em Java 17 LTS, H2 (`SelectApp` + `PreparedStatement` parametrizado via `LancamentosTableData.retrieveDataComParametros`), Swing 100% código puro (sem `.form`), `DISPOSE_ON_CLOSE` e atalho global **F4** para voltar.
- **Layout e Funcionalidades Preservadas:** Navegação (`<<`, `<`, `>`, `>>`), editor SQL somente leitura (bloqueando `;`, comentários e comandos DDL/DML/`SUM`/`COUNT`), consultas rápidas (`Saldo de Uma Conta F2`, `Saldo de um Período`, `Complemento de Histórico`, `Saldo de uma Data`, `Somatório de Lançamentos`, `Soma de Lançam. Múltiplos`), totalizadores `BigDecimal` (`Saldo Inicial`, `Débito`, `Crédito`, `Saldo Final`), consulta a Plano de Contas/Históricos, salvar/recuperar consulta SQL, salvar tabela em `LancamAux`, reiniciar tabela e exportar planilha externa.
- **Datas e Valores:** Normalização estrita de datas via `ValidadorData.java` (`ddmmaa`, `ddmmaaaa`, `aaaammdd`, `dd/mm/aaaa` → `AAAAMMDD`) e cálculos monetários em `BigDecimal` (escala 2, `HALF_UP`).

### 12.2 Módulo Folha `Gerar Novo Período` (`GerarDadosBasicosGui.java` + `UPlanoContas.java`)
- **Acionamento:** Raiz → Relatórios → **Gerar Novo Período**, Raiz → Ferramentas → **Gerar Novo Período** e Raiz → Lançamentos → **Novo Período**.
- **Validação de Datas:** Valida Data Inicial e Data Final via `ValidadorData.java`, garantindo `Data Inicial <= Data Final` e pertinência ao intervalo `[periodocontabilinicio, periodocontabilfim]` de `parametrosvariaveis`.
- **Cálculo Transacional no H2 (`UPlanoContas.gerarPeriodoNovo`):**
  - Zera `SALDINICDEB`, `SALDINICCRED`, `MOVDEB`, `MOVCRED`, `SALDFINDEB` e `SALDFINCRED` e grava `DATAINIC` e `DATAFIN` (`VARCHAR(8)` `AAAAMMDD`) em `planodecontas`.
  - Calcula em `BigDecimal` para todas as contas Analíticas (`'A'`): Saldo Inicial líquido (`datalancam < DATAINIC`), Movimento Débito/Crédito (`DATAINIC <= datalancam <= DATAFIN`) e Saldo Final líquido.
  - Acumula hierarquicamente os valores para todas as contas Sintéticas (`'S'`/`'T'`) e Raiz (`'R'`).
- **Teste de Somas (`UPlanoContas.testarSomas`):** Calcula em `BigDecimal` `Saldo Anterior`, `Movimento Débito`, `Movimento Crédito` e `Saldo Atual` para *Só Contas Analíticas* ou *Todas as Contas*.

### 12.3 Módulo Folha `F9 Consultar Contas` (`ConsultarContasGui.java`, `ConsultarContasGuiPanel.java`, `ConsultarContasTableData.java`)
- **Acionamento:** Botão **F9 Consultar Contas** no Módulo Raiz e botão equivalente em Lançamentos.
- **Consulta de Conta Analítica:** Aceita Código Reduzido ou Código Contábil (validado contra a máscara), exigindo conta Analítica (`TIPODECONTA = 'A'`).
- **Apuração e Navegação:** Apura Saldo Inicial (`datalancam < dataInicial`), Débitos, Créditos, Saldo Final e Saldo Acumulado linha a linha em `BigDecimal`, exibindo todos os detalhes da partida selecionada com destaque amarelo na conta consultada. `DISPOSE_ON_CLOSE` e atalho global **F4** para voltar.

### 12.4 Módulo Ramo `F10 Ferramentas` (`FerramentasGui.java`)
- **Botões Obsoletos Eliminados:** `Compactar Base de Dados`, `Reparar Base de Dados` e `Impressão em Linha de Comando` (removidos da UI, ações e atalhos).
- **Botões Mantidos:** `Encerramento do Exercício (F2)`, `Gerar Novo Período (F3)`, `Editar LancamAux (F5)`, `Esvaziar Tabela Auxiliar (F6)`, `Conferência entre Códigos (F7)`, `Conferências Diversas (F8)`, `Excluir Faixa de Registros (F9)`, `Excluir Registros de um Período (F10)`, `Zerar Valores do Plano de Contas (F11)` e `Voltar (F4)`.

### 12.5 Módulo Folha `Encerramento do Exercício` (`EncerramentoDoExercicioGui.java` + `ULancamAux.java`)
- **Acionamento:** Raiz → Ferramentas → **Encerramento do Exercício (F2)**.
- **Rotina Contábil Completa (`ULancamAux.gerarEncerramentoCompletoEmLancamAux`) com `BigDecimal`:**
  - Todas as contas analíticas de **Despesa (Grupo 3)** têm seu saldo final encerrado contra a **Conta de Encerramento (Grupo 5)** (creditando as contas de Despesa e debitando a conta do Grupo 5 pelo total das despesas).
  - Todas as contas analíticas de **Receita (Grupo 4)** têm seu saldo final encerrado contra a **Conta de Encerramento (Grupo 5)** (debitando as contas de Receita e creditando a conta do Grupo 5 pelo total das receitas).
  - Apuração do saldo da **Conta de Encerramento (Grupo 5)** e transferência para a **Conta de Resultado no Patrimônio Líquido (Grupo 2)**:
    - Se saldo **credor** (Lucro): debita a conta do Grupo 5 pelo valor do saldo e credita o mesmo valor na conta especificada no Patrimônio Líquido.
    - Se saldo **devedor** (Prejuízo): credita a conta do Grupo 5 pelo valor do saldo devedor e debita o mesmo valor na conta especificada no Patrimônio Líquido.
  - Todos os lançamentos são gravados em `Lancamaux` (para conferência prévia na grade) com o **complemento** informado (até 70 caracteres) e a data do **último dia do exercício** (`periodocontabilfim`, geralmente 31/12), sendo transferidos para `lancamentos` em `Gravar Lançamentos (F8)` somente quando o balanceamento (`Soma Débitos == Soma Créditos`) é confirmado.

EOF
