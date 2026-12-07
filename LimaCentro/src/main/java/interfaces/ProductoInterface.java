package interfaces;

import java.sql.SQLException;
import java.util.ArrayList;
import model.Producto;

public interface ProductoInterface {

    public ArrayList<Producto> listProducto() throws SQLException;
}