/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifsuldeminas.pedro.dao;

import java.sql.Connection; 
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 *
 * @author 12986252621
 */
public class ConnectionFactory {
    
    private static final String DB_URL = "jdbc:mysql://localhost:3307/lanchonetedb?useSSL=false"; 
    private static final String DB_DRIVER = "com.mysql.cj.jdbc.Driver"; 
    private static final String DB_USER = "root"; 
    private static final String DB_PASSWORD = "1234";
    
     //variavel estatica que mantem a instancia unica da ConnectionFactory
    private static ConnectionFactory instance; 
     //o construtor é privado para impedir a criação direta da instancia da classe fora dela
    private ConnectionFactory() {
        try {
            Class.forName(DB_DRIVER);
        } catch (ClassNotFoundException ex) {
            throw new RuntimeException("Driver do banco de dados não encontrado: " + ex.getMessage());
        }
    }
  //metodo publico estatico que permite o acesso a instancia unica da ConnectionFactory
 public static ConnectionFactory getInstance(){
        if(instance==null){
            instance = new ConnectionFactory();
        }
        return instance;
    }
   
   
    public Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
    }

   
    public PreparedStatement getPreparedStatement(String sql) throws SQLException {
        Connection con = getConnection();
        return con.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);
    }
}
