package javacalamusteste;

import java.awt.Component;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import javax.swing.JOptionPane;

/**
 * Classe utilitária centralizada para validação, conversão e formatação de datas
 * no padrão do Calamus 2 (Java 17 LTS + Banco H2).
 *
 * Padrão interno e de armazenamento no H2: String VARCHAR(8) no formato AAAAMMDD.
 * Formatos aceitos na digitação do usuário:
 *  - ddmmaa   (6 dígitos -> 20aaMMdd, ex.: 121226 -> 20261212)
 *  - ddmmaaaa (8 dígitos -> aaaammdd, ex.: 12122026 -> 20261212)
 *  - aaaammdd (8 dígitos -> validado diretamente, ex.: 20261212)
 *  - dd/MM/aaaa, dd-MM-aaaa e aaaa-MM-dd (para compatibilidade com exibição/edição)
 */
public final class ValidadorData {

    public static final String FORMATO_INVALIDO = "Formato inválido";

    private static final int ANO_MINIMO = 1900;
    private static final int ANO_MAXIMO = 2099;

    public static final DateTimeFormatter FORMATO_BANCO =
            DateTimeFormatter.ofPattern("uuuuMMdd").withResolverStyle(ResolverStyle.STRICT);

    public static final DateTimeFormatter FORMATO_EXIBICAO =
            DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);

    private static final DateTimeFormatter FORMATO_DDMMAAAA =
            DateTimeFormatter.ofPattern("ddMMuuuu").withResolverStyle(ResolverStyle.STRICT);

    private static final DateTimeFormatter FORMATO_DD_HIFEN_MM_AAAA =
            DateTimeFormatter.ofPattern("dd-MM-uuuu").withResolverStyle(ResolverStyle.STRICT);

    private static final DateTimeFormatter FORMATO_ISO =
            DateTimeFormatter.ofPattern("uuuu-MM-dd").withResolverStyle(ResolverStyle.STRICT);

    private ValidadorData() {
    }

    /**
     * Converte uma entrada de data do usuário ou do banco para {@link LocalDate}
     * usando validação estrita de calendário ({@link ResolverStyle#STRICT}).
     *
     * @param dataInput texto digitado ou lido do banco
     * @return {@link LocalDate} correspondente
     * @throws DateTimeParseException se o formato for desconhecido ou a data não existir (ex.: 30/02)
     */
    public static LocalDate parseParaLocalDate(String dataInput) {
        if (dataInput == null || dataInput.isBlank()) {
            throw new DateTimeParseException("Data em branco.", "", 0);
        }

        String texto = dataInput.trim();

        // 1. 6 dígitos: ddmmaa -> converter aa para 20aa (ex.: 121226 -> 20261212)
        if (texto.matches("\\d{6}")) {
            String expandida = texto.substring(0, 4) + "20" + texto.substring(4, 6);
            LocalDate data = LocalDate.parse(expandida, FORMATO_DDMMAAAA);
            validarIntervaloAno(data, texto);
            return data;
        }

        // 2. 8 dígitos: aceita ddmmaaaa ou aaaammdd (resolvendo pelo ano 1900..2099 + STRICT)
        if (texto.matches("\\d{8}")) {
            LocalDate comoDdMmAaaa = tentarParseEstrito(texto, FORMATO_DDMMAAAA);
            if (comoDdMmAaaa != null) {
                return comoDdMmAaaa;
            }
            LocalDate comoAaaaMmDd = tentarParseEstrito(texto, FORMATO_BANCO);
            if (comoAaaaMmDd != null) {
                return comoAaaaMmDd;
            }
            throw new DateTimeParseException(
                    "Data inexistente ou formato inválido: '" + texto + "'.", texto, 0);
        }

        // 3. Formatos com separadores (dd/MM/aaaa, dd-MM-aaaa, aaaa-MM-dd)
        if (texto.matches("\\d{2}/\\d{2}/\\d{4}")) {
            LocalDate data = LocalDate.parse(texto, FORMATO_EXIBICAO);
            validarIntervaloAno(data, texto);
            return data;
        }
        if (texto.matches("\\d{2}-\\d{2}-\\d{4}")) {
            LocalDate data = LocalDate.parse(texto, FORMATO_DD_HIFEN_MM_AAAA);
            validarIntervaloAno(data, texto);
            return data;
        }
        if (texto.matches("\\d{4}-\\d{2}-\\d{2}")) {
            LocalDate data = LocalDate.parse(texto, FORMATO_ISO);
            validarIntervaloAno(data, texto);
            return data;
        }

        throw new DateTimeParseException(
                "Formato de data não reconhecido: '" + texto + "'. Use ddmmaa, ddmmaaaa, aaaammdd ou dd/mm/aaaa.",
                texto, 0);
    }

    private static LocalDate tentarParseEstrito(String texto, DateTimeFormatter formatter) {
        try {
            LocalDate data = LocalDate.parse(texto, formatter);
            if (data.getYear() >= ANO_MINIMO && data.getYear() <= ANO_MAXIMO) {
                return data;
            }
        } catch (DateTimeParseException ignored) {
            // tenta outro padrão
        }
        return null;
    }

    private static void validarIntervaloAno(LocalDate data, String original) {
        if (data.getYear() < ANO_MINIMO || data.getYear() > ANO_MAXIMO) {
            throw new DateTimeParseException(
                    "Ano fora do intervalo permitido (" + ANO_MINIMO + " a " + ANO_MAXIMO + "): " + original,
                    original, 0);
        }
    }

    /**
     * Valida e converte uma data digitada para o padrão interno/H2 AAAAMMDD (8 dígitos).
     *
     * @param dataInput data em ddmmaa, ddmmaaaa, aaaammdd, dd/mm/aaaa, dd-mm-aaaa ou aaaa-mm-dd
     * @return String no formato AAAAMMDD, ou null se inválida
     */
    public static String paraAAAAMMDD(String dataInput) {
        try {
            return parseParaLocalDate(dataInput).format(FORMATO_BANCO);
        } catch (DateTimeParseException e) {
            return null;
        }
    }

    /**
     * Converte uma data armazenada no padrão AAAAMMDD (ou qualquer formato aceito)
     * para exibição clara ao usuário no formato dd/MM/aaaa.
     *
     * @param dataInput data no padrão AAAAMMDD
     * @return data formatada em dd/MM/aaaa, ou string vazia se nula/em branco
     */
    public static String formatarParaExibicao(String dataInput) {
        if (dataInput == null || dataInput.isBlank()) {
            return "";
        }
        try {
            return parseParaLocalDate(dataInput).format(FORMATO_EXIBICAO);
        } catch (DateTimeParseException e) {
            return dataInput.trim();
        }
    }

    /**
     * Retorna mensagem clara pronta para exibição em JOptionPane descrevendo o erro de data,
     * ou null caso a data seja válida.
     */
    public static String obterMensagemErroData(String dataInput, String nomeCampo) {
        String campo = (nomeCampo == null || nomeCampo.isBlank()) ? "Data" : nomeCampo.trim();
        if (dataInput == null || dataInput.isBlank()) {
            return campo + " é obrigatório(a). Informe uma data válida (ddmmaa, ddmmaaaa, aaaammdd ou dd/mm/aaaa).";
        }
        try {
            parseParaLocalDate(dataInput);
            return null;
        } catch (DateTimeParseException e) {
            return campo + " inválida ('" + dataInput.trim() + "').\n"
                    + "Verifique se a data existe no calendário (ex.: 30/02 não é permitida)\n"
                    + "e utilize um dos formatos: ddmmaa, ddmmaaaa, aaaammdd ou dd/mm/aaaa.";
        }
    }

    /**
     * Valida uma data, exibe JOptionPane em caso de erro e retorna a string AAAAMMDD
     * quando válida (ou null se inválida).
     */
    public static String validarEConverterComPopup(Component parent, String dataInput, String nomeCampo) {
        String erro = obterMensagemErroData(dataInput, nomeCampo);
        if (erro != null) {
            JOptionPane.showMessageDialog(parent, erro, "Data Inválida", JOptionPane.ERROR_MESSAGE);
            return null;
        }
        return paraAAAAMMDD(dataInput);
    }

    /**
     * Verifica se uma string representa uma data válida em qualquer formato aceito.
     */
    public static boolean isDataValida(String dataInput) {
        return paraAAAAMMDD(dataInput) != null;
    }

    /**
     * Valida se ambas as datas existem no calendário e se dataInicio <= dataFim.
     */
    public static boolean isPeriodoValido(String dataInicio, String dataFim) {
        try {
            LocalDate inicio = parseParaLocalDate(dataInicio);
            LocalDate fim = parseParaLocalDate(dataFim);
            return !inicio.isAfter(fim);
        } catch (DateTimeParseException e) {
            return false;
        }
    }

    /**
     * Verifica se uma data está dentro do intervalo fechado [dataInicio, dataFim].
     */
    public static boolean isDataDentroDoPeriodo(String dataVerificar, String dataInicio, String dataFim) {
        try {
            LocalDate data = parseParaLocalDate(dataVerificar);
            LocalDate inicio = parseParaLocalDate(dataInicio);
            LocalDate fim = parseParaLocalDate(dataFim);
            return !data.isBefore(inicio) && !data.isAfter(fim);
        } catch (DateTimeParseException e) {
            return false;
        }
    }

    // ==================== Métodos de Compatibilidade com Módulos Legados ====================

    /**
     * Mantém compatibilidade com módulos existentes (ex.: LancamentosGui).
     * Retorna a data convertida para AAAAMMDD (padrão H2) ou "Formato inválido".
     */
    public static String formatarData(String dataInput) {
        String convertida = paraAAAAMMDD(dataInput);
        return convertida != null ? convertida : FORMATO_INVALIDO;
    }

    /**
     * Valida se uma string está no formato dd-mm-aaaa ou dd/mm/aaaa e é uma data real.
     */
    public static boolean validarData(String data) {
        if (data == null) {
            return false;
        }
        String limpa = data.trim();
        if (!limpa.matches("\\d{2}[-/]\\d{2}[-/]\\d{4}")) {
            return false;
        }
        return isDataValida(limpa);
    }

    /**
     * Valida se a string está no formato oficial AAAAMMDD (8 dígitos) e é uma data real.
     */
    public static boolean validarDataAAAAMMDD(String data) {
        if (data == null || !data.trim().matches("\\d{8}")) {
            return false;
        }
        return tentarParseEstrito(data.trim(), FORMATO_BANCO) != null;
    }

    /**
     * Converte data do banco (AAAAMMDD ou aaaa-mm-dd) para exibição brasileira (dd/MM/aaaa).
     */
    public static String converterSqlParaBrasil(String dataBanco) {
        String formatada = formatarParaExibicao(dataBanco);
        return formatada.isEmpty() || !isDataValida(dataBanco) ? "Data inválida" : formatada;
    }

    /**
     * Converte data digitada em padrão brasileiro (dd/MM/aaaa, dd-MM-aaaa ou ddmmaa) para AAAAMMDD.
     */
    public static String converterBrasilParaSql(String dataBr) {
        String convertida = paraAAAAMMDD(dataBr);
        return convertida != null ? convertida : "Data inválida";
    }
}
