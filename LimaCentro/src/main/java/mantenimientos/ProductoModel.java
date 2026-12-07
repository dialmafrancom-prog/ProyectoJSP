package mantenimientos;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import interfaces.ProductoInterface;
import model.Producto;
import utils.MySQLConexion;

public class ProductoModel implements ProductoInterface {

    @Override
    public ArrayList<Producto> listProducto() throws SQLException {

        ArrayList<Producto> lista = new ArrayList<>();

        String sql = "SELECT p.idProducto, p.codigo, p.nombre, p.descripcion, "
                   + "c.nombre AS categoria, pr.razonSocial AS proveedor, "
                   + "p.precio, p.stock, p.stockMinimo "
                   + "FROM producto p "
                   + "INNER JOIN categoria c ON c.idCategoria = p.idCategoria "
                   + "INNER JOIN proveedor pr ON pr.idProveedor = p.idProveedor "
                   + "WHERE p.estado = 1 "
                   + "ORDER BY p.idProducto";

        try (Connection cn = MySQLConexion.getConexion()) {

            if (cn == null) {
                throw new SQLException(
                    "No se pudo establecer la conexión con la base de datos.");
            }

            try (PreparedStatement ps = cn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Producto obj = new Producto();

                    obj.setIdProducto(rs.getInt("idProducto"));
                    obj.setCodigo(rs.getString("codigo"));
                    obj.setNombre(rs.getString("nombre"));
                    obj.setDescripcion(rs.getString("descripcion"));
                    obj.setCategoria(rs.getString("categoria"));
                    obj.setProveedor(rs.getString("proveedor"));
                    obj.setPrecio(rs.getDouble("precio"));
                    obj.setStock(rs.getInt("stock"));
                    obj.setStockMinimo(rs.getInt("stockMinimo"));

                    lista.add(obj);
                }
            }
        }

        return lista;
    }
}