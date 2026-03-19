package com.mycompany.mavensena;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class MavenSena {

    public static void main(String[] args) {
        String url= "jdbc:mysql://localhost:3306/johan-sena";
        String username= "root";
        String password= "";
        Class.forPrimitiveName("com.mysql.cj.jbdc.Driver");
        try {
            Connection conn= DriverManager.getConnection(url, username, password);
            Statement stmt = conn.createStatement();
            stmt.execute("insert into usuarios(Id, Nombre) value (1144, \"Luis\")");
            System.out.println("Usuario Insertado");
            stmt.executeUpdate("UPDATE usuarios SET Nombre = \"mauro\" WHERE Nombre = \"Luis\";");
            System.out.println("usuario actualizado");
            ResultSet rs = stmt.executeQuery("select * from usuarios");
            while(rs.next()){
                int id = rs.getInt("Id");
                String nombre = rs.getString("Nombre");
                System.out.println(id);
                System.out.println(nombre);
            }
            stmt.execute("DELETE from usuarios where Nombre = \"mauro\" ;");
            System.out.println("Usuarios eliminados");
           rs = stmt.executeQuery("select * from usuarios");
            while(rs.next()){
                int id = rs.getInt("Id");
                String nombre = rs.getString("Nombre");
                System.out.println(id);
                System.out.println(nombre);
            }
        } catch (SQLException ex) {
            System.getLogger(MavenSena.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }
}
