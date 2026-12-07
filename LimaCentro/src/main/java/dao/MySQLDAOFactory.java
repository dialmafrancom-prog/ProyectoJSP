package dao;

import interfaces.ProductoInterface;
import mantenimientos.ProductoModel;

public class MySQLDAOFactory extends DAOFactory {

    @Override
    public ProductoInterface getProducto() {
        return new ProductoModel();
    }
}