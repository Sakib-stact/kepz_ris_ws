package com.ati.kepz.db;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBC {
    static Connection con=null;
    public static Connection createCp(){
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            String url="jdbc:oracle:thin:@192.168.0.246:1521:orcl";
            String user="KEPZ_HIS";
            String pass="kepz_his";
            con= DriverManager.getConnection(url,user,pass);
        }catch (Exception e){
            e.printStackTrace();
        }
        return con;
    }
}
