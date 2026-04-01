package com.ati.kepz.db;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBC {
    static Connection con=null;
    static Connection posCon=null;
    //live
    public static Connection createCp(){
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            String url="jdbc:oracle:thin:@10.203.100.167:1521:kepz";
            String user="KEPZ_HIS";
            String pass="keAti24#";
            con= DriverManager.getConnection(url,user,pass);
        }catch (Exception e){
            e.printStackTrace();
        }
        return con;
    }
    //local
//    public static Connection createCp(){
//        try {
//            Class.forName("oracle.jdbc.driver.OracleDriver");
//            String url="jdbc:oracle:thin:@192.168.0.246:1521:orcl";
//            String user="KEPZ_HIS";
//            String pass="kepz_his";
//            con= DriverManager.getConnection(url,user,pass);
//        }catch (Exception e){
//            e.printStackTrace();
//        }
//        return con;
//    }
//    live
    public static Connection createPsCp(){
        try{
            Class.forName("org.postgresql.Driver");
            String url="jdbc:postgresql://10.203.100.166:5432/pacsdb";
            String user="pacs";
            String pass="pacs";
            posCon=DriverManager.getConnection(url,user,pass);
        }catch (Exception e){
            e.printStackTrace();
        }
        return posCon;
    }
    //local
//    public static Connection createPsCp(){
//        try{
//            Class.forName("org.postgresql.Driver");
//            String url="jdbc:postgresql://192.168.0.221:5432/pacs";
//            String user="pacs";
//            String pass="pacs";
//            posCon=DriverManager.getConnection(url,user,pass);
//        }catch (Exception e){
//            e.printStackTrace();
//        }
//        return posCon;
//    }
}
