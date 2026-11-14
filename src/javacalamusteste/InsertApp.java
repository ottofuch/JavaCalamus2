/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package javacalamusteste;

/**
 *
 * @author Otto
 */
import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;

public class InsertApp {

    /**
     * Connect to the test.db database
     *
     * @return the Connection object
     */
    static public Connection connect() {
        // SQLite connection string
        String url = "jdbc:sqlite:./bd/calamus.s3db";
        Connection conn = null;
        try {
            conn = DriverManager.getConnection(url);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return conn;
    }

    /**
     * Insert a new row into the warehouses table
     *
     * @param name
     * @param capacity
     */
	public void insert(
		int clave,
		String datalancam,
		int debitoreduzido,
		String debitolongo,
		int creditoreduzid,
		String creditolongo,
		double valordebito,
		double valorcredito,
		int codigohistorico,
		String complemento,
		int naoprimeiraformula,
		String nomecontadebito,
		String nomecontacredito,
		String textocodigohistorio,
		String valorpartida) 
	{
/*            
			System.out.println(clave);
			System.out.println(datalancam);
			System.out.println(debitoreduzido);
			System.out.println(debitolongo);
			System.out.println(creditoreduzid);
			System.out.println(creditolongo);
			System.out.println(valordebito);
			System.out.println(valorcredito);
			System.out.println(codigohistorico);
			System.out.println(complemento);
			System.out.println(naoprimeiraformula);
			System.out.println(nomecontadebito);
			System.out.println(nomecontacredito);
			System.out.println(textocodigohistorio);
			System.out.println(valorpartida); 
 */           
            
        String sql = "INSERT INTO lancamentos(clave, datalancam,debitoreduzido, debitolongo,  creditoreduzido, creditolongo, valordebito, valorcredito, codigohistorico, complemento, naoprimeiraformula, nomecontadebito, nomecontacredito, textocodigohistorio, valorpartida)VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

        try (Connection conn = this.connect();
            PreparedStatement pstmt = conn.prepareStatement(sql)) {

			pstmt.setInt    ( 1,clave);
			pstmt.setString ( 2,datalancam);
			pstmt.setInt    ( 3,debitoreduzido);
			pstmt.setString ( 4,debitolongo);
			pstmt.setInt    ( 5,creditoreduzid);
			pstmt.setString ( 6,creditolongo);
			pstmt.setDouble ( 7,valordebito);
			pstmt.setDouble ( 8,valorcredito);
			pstmt.setInt    ( 9,codigohistorico);
			pstmt.setString (10,complemento);
			pstmt.setInt    (11,naoprimeiraformula);
			pstmt.setString (12,nomecontadebito);
			pstmt.setString (13,nomecontacredito);
			pstmt.setString (14,textocodigohistorio);
			pstmt.setString (15,valorpartida); 

//			pstmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws ParseException 
    {
        InsertApp app = new InsertApp();
        ULancamentos lancam = new ULancamentos();
        SelectApp selectApp = new SelectApp();
        Connection conn = null;
        conn = selectApp.connect();
        long lngResultado =0;
//String str_date = "2020-06-30";
//DateFormat formatter;
//Date date;
//formatter = new SimpleDateFormat("yy-mm-dd");
//date =  (Date) formatter.parse(str_date);

        System.out.println("ULTIMA DATA: 26-12-2020");
        // insert three new rows
        
        int intErro = 0;
        lngResultado = lancam.obterClaveMaximaDaTabelaLancamentos(conn);
        lngResultado = lngResultado + 1;
        String clave = String.valueOf(lngResultado );
        
        //app.insert(300,"2020-06-30",55,"5.01.01.001",34,"2.03.03.001",25398.55,25398.55,12,"DE JUNHO DE 2020",0,"Conta de Encerramento","Lucros Acumulados","Reconhecimento do Resultado mensal","25398.55");
        //lancam.incluirRegistroLancamentos(conn, 300,"2020-06-30",55,"5.01.01.001",34,"2.03.03.001",25398.55,25398.55,12,"DE JUNHO DE 2020",0,"Conta de Encerramento","Lucros Acumulados","Reconhecimento do Resultado mensal","25398.55","2020-01-01","2020-12-31");
	   intErro = lancam.incluirRegistroLancamentos(conn,clave,"2020-06-30","55","5.01.01.001","34","2.03.03.001","25398.55","25398.55","12","xx DE JUNHO DE 2020","0","Conta de Encerramento","Lucros Acumulados","Reconhecimento do Resultado mensal","25398.55","2020-01-01","2020-12-31");
           System.out.println("Erro numero " + intErro);
//        app.insert("Raw Materials", 3000);
//        app.insert("Semifinished Goods", 4000);
//        app.insert("Finished Goods", 5000);
    }

}