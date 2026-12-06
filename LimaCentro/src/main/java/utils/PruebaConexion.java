package utils;

import java.sql.Connection;

public class PruebaConexion {
    public static void main(String[] args) {
        Connection cn = MySQLConexion.getConexion();
        MySQLConexion.closeConexion(cn);
    }
}