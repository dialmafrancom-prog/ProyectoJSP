package dao;

import interfaces.ProductoInterface;

public abstract class DAOFactory {

    public static final int MYSQL = 1;

    public abstract ProductoInterface getProducto();

    public static DAOFactory getDAOFactory(int tipo) {

        if (tipo == MYSQL) {
            return new MySQLDAOFactory();
        }

        throw new IllegalArgumentException(
                "Tipo de base de datos no soportado");
    }
}
