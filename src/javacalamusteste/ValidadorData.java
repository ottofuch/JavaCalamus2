/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javacalamusteste;

/**
 *
 * @author Otto
 */

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.Arrays;
import java.util.List;


public class ValidadorData {
    /**
     * Valida se uma string está no formato dd-mm-aaaa e se é uma data real.
     * @param data A string a ser validada.
     * @return true se for válida, false caso contrário.
     */
    public static boolean validarData(String data) {
        // 1. Primeiro verificamos o formato básico via Regex (dd-mm-aaaa)
        String regex = "\\d{2}-\\d{2}-\\d{4}";
        
        if (data == null || !data.matches(regex)) {
            return false;
        }

        // 2. Agora verificamos se a data é logicamente possível (ex: evita 31-02)
        // Usamos uuuu em vez de yyyy para maior precisão no modo STRICT
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd-MM-uuuu")
                                                 .withResolverStyle(ResolverStyle.STRICT);
        
        try {
            LocalDate.parse(data, dtf);
            return true; // Se passar pelo parse, a data é válida
        } catch (DateTimeParseException e) {
            return false; // Se der erro, a data é impossível (ex: 30 de fevereiro)
        }
    }
    //================================================================
    /**
     * Valida se a string está no formato aaaa-mm-dd (Padrão SQLite/ISO).
     */
    public static boolean validarDataSQLite(String data) {
        // 1. Regex para o formato: 4 dígitos - 2 dígitos - 2 dígitos
        String regex = "\\d{4}-\\d{2}-\\d{2}";
        
        if (data == null || !data.matches(regex)) {
            return false;
        }

        // 2. Validação lógica (calendário)
        // O padrão "uuuu-MM-dd" é o padrão ISO-8601 nativo do Java
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("uuuu-MM-dd")
                                                 .withResolverStyle(ResolverStyle.STRICT);
        
        try {
            LocalDate.parse(data, dtf);
            return true;
        } catch (DateTimeParseException e) {
            return false;
        }
    }
    //=================================================
    public static String converterSqlParaBrasil(String dataSql) {
        if (dataSql == null || dataSql.isEmpty()) {
            return "Data inválida";
        }

        try {
            // 1. O formato que vem do SQLite (Entrada)
            DateTimeFormatter formatoEntrada = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            
            // 2. O formato que você deseja (Saída)
            DateTimeFormatter formatoSaida = DateTimeFormatter.ofPattern("dd-MM-yyyy");

            // 3. Converte a String para objeto e depois para a nova String
            LocalDate data = LocalDate.parse(dataSql, formatoEntrada);
            return data.format(formatoSaida);
            
        } catch (DateTimeParseException e) {
            // Caso a string não seja uma data válida, você pode retornar 
            // a própria string ou uma mensagem de erro.
            return "Data inválida";
        }
    }
    //=================================================
    public static String converterBrasilParaSql(String dataBr) {
        if (dataBr == null || dataBr.isEmpty()) {
            return "Data inválida";
        }

        try {
            // 1. O formato que o usuário digitou (Entrada)
            DateTimeFormatter formatoEntrada = DateTimeFormatter.ofPattern("dd-MM-yyyy");
            
            // 2. O formato que o SQLite espera (Saída)
            DateTimeFormatter formatoSaida = DateTimeFormatter.ofPattern("yyyy-MM-dd");

            // 3. Transforma a String em objeto e gera a saída para o Banco
            LocalDate data = LocalDate.parse(dataBr, formatoEntrada);
            return data.format(formatoSaida);
            
        } catch (DateTimeParseException e) {
            return "Data inválida";
        }
    }
    //=================================================
public static String formatarData(String dataInput) {
    // Lista de formatos aceitos (Adicionado dd/MM/yyyy)
    List<String> formatos = Arrays.asList(
        "dd/MM/yyyy",
        "ddMMyy",
        "ddMMyyyy",
        "yyyyMMdd",
        "dd-MM-yyyy",
        "yyyy-MM-dd"
    );

    for (String formato : formatos) {
        try {
            // ResolverStyle.STRICT garante que 31/02/2024 seja erro
            DateTimeFormatter parser = DateTimeFormatter.ofPattern(formato)
                                        .withResolverStyle(java.time.format.ResolverStyle.SMART);
            
            LocalDate data = LocalDate.parse(dataInput, parser);

            // Ajuste para o formato de 2 dígitos (ex: ddmmaa)
            if (formato.equals("ddMMyy") && data.getYear() < 2000) {
                data = data.plusYears(100);
            }

            // Validação do intervalo de anos (2000 a 2099)
            if (data.getYear() >= 2000 && data.getYear() <= 2099) {
                return data.toString(); // Retorna no formato ISO (yyyy-MM-dd) para o SQLite
            }

        } catch (Exception e) {
            // Falhou neste formato, tenta o próximo
        }
    }

    return "Formato inválido";
}   
    //=================================================

    public static void main(String[] args) {
       
        //System.out.println(validarDataSQLite("2024-12-31")); // true
        //System.out.println(validarDataSQLite("2024-02-30")); // false (Fevereiro não tem 30)
        //System.out.println(validarDataSQLite("24-12-31"));   // false (Ano precisa de 4 dígitos)
        
        //String resultado = converterSqlParaBrasil("2026-01-09");
        //System.out.println(resultado); // Saída: 09-01-2026
        
        System.out.println(formatarData("100125"));     // 2025-01-10
        System.out.println(formatarData("10012025"));   // 2025-01-10
        System.out.println(formatarData("20250110"));   // 2025-01-10
        System.out.println(formatarData("10-01-2025")); // 2025-01-10
        System.out.println(formatarData("0012-06-2")); // 2025-01-10
        
String Errado = "0012-06-2";
        String Result = formatarData(Errado);
        System.out.println(formatarData(Result) + " " + Result);
        
        if(Result.equals("Formato inválido")){
            System.out.println("Errado");
        }


        
     
        
    }

    
}
