package servlet;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import dao.DAOFactory;
import interfaces.ProductoInterface;
import model.Producto;

@WebServlet("/ProductoServlet")
public class ProductoServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        // Obtener la fábrica y el DAO

        DAOFactory fabrica = DAOFactory.getDAOFactory(DAOFactory.MYSQL);

        ProductoInterface dao = fabrica.getProducto();

        try {

            // Recuperar los productos y enviarlos al JSP

            ArrayList<Producto> lista = dao.listProducto();

            request.setAttribute("data", lista);

        } catch (SQLException e) {

            log("Error al listar los productos", e);

            request.setAttribute("error",
                    "No se pudieron recuperar los productos.");
        }

        // Mostrar la vista

        request.getRequestDispatcher("/productos.jsp")
               .forward(request, response);
    }
}