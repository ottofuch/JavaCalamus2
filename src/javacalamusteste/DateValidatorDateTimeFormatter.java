/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package insertapp;

/**
 *
 * @author Otto
 */
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.regex.*;  

public class DateValidatorDateTimeFormatter {

    public static boolean isValid(final String date) {

        boolean valid = false;

        try {

            // ResolverStyle.STRICT for 30, 31 days checking, and also leap year.
            LocalDate.parse(date,
                    DateTimeFormatter.ofPattern("uuuu-MM-dd")
                            .withResolverStyle(ResolverStyle.STRICT)
            );

            valid = true;

        } catch (DateTimeParseException e) {
            //e.printStackTrace();
            valid = false;
        }

        return valid;
    }
    //------------------------------------------
    public static String formatarSQLite(String dataEntrada){
        String dataSaida = "";
        int opcao = 0;
        boolean dataValida = false;
        dataEntrada = dataEntrada.trim();
        //................................
        if(Pattern.matches("^2[0-9]{3}-[0-9]{2}-[0-9]{2}$", dataEntrada.trim()))
        {  // 1
            dataSaida = dataEntrada.trim();
            
        } else if(Pattern.matches("^[0-9]{2}-[0-9]{2}-2[0-9]{3}$", dataEntrada.trim()))  //"31-12-2020"))
        {  // 2
            //"31-12-2020") 
            dataSaida = dataEntrada.substring(6) + "-" + dataEntrada.substring(3,5) + "-" + dataEntrada.substring(0,2);
        } else if(Pattern.matches("^[0-9]{2}/[0-9]{2}/2[0-9]{3}$",dataEntrada.trim()))  // "31/12/2020"))
        { // 3
            //"31/12/2020"
            dataSaida = dataEntrada.substring(6) + "-" + dataEntrada.substring(3,5) + "-" + dataEntrada.substring(0,2);
        } else if(Pattern.matches("^[0-9]{8}$", dataEntrada.trim()))  //"31122020"))
        { // 4
             //"31122020"
            dataSaida = dataEntrada.substring(4) + "-" + dataEntrada.substring(2,4) + "-" + dataEntrada.substring(0,2);
        } else if (Pattern.matches("^[0-9]{6}$", dataEntrada.trim()))  //"311220"))
        { // 5
            //"311220"
            dataSaida = "20" + dataEntrada.substring(4) + "-" + dataEntrada.substring(2,4) + "-" + dataEntrada.substring(0,2);
        }
        else
        { // erro
            dataSaida = "erro";
        }
        //................................
        dataValida = isValid(dataSaida);
        if(dataValida == true)
        {
            
        } else
        {
            dataSaida = "erro";
        }
        //................................
        //System.out.println(dataSaida);
        return dataSaida;
    }
    //------------------------------------------
    public static void main(String[] args) 
    {
        boolean bolResult = false; 
        //DateValidatorDateTimeFormatter formatter = new DateValidatorDateTimeFormatter();
        //bolResult = formatter.isValid("2019-02-27");
        //System.out.println("Resultado " + bolResult);
        //System.out.println(Pattern.matches("[789]{1}[0-9]{9}", "9953038949"));//true  
        
        //System.out.println("2020-12-31 " + Pattern.matches("^2[0-9]{3}-[0-9]{2}-[0-9]{2}$", "2020-12-31"));//true
        //System.out.println("31-12-2020 " + Pattern.matches("^[0-9]{2}-[0-9]{2}-2[0-9]{3}$", "31-12-2020"));//true
        //System.out.println("31/12/2020 " + Pattern.matches("^[0-9]{2}/[0-9]{2}/2[0-9]{3}$", "31/12/2020"));//true
        //System.out.println("31122020   " + Pattern.matches("^[0-9]{8}$", "31122020"));//true
        //System.out.println("311220     " + Pattern.matches("^[0-9]{6}$", "311220"));//true

        System.out.println(formatarSQLite("290219"));
        
    }    
    //------------------------------------------
}