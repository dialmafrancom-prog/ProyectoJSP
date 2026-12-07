package etiquetas;

import java.io.IOException;

import jakarta.servlet.jsp.JspException;
import jakarta.servlet.jsp.JspWriter;
import jakarta.servlet.jsp.tagext.TagSupport;

/**
 * Etiqueta propia del negocio: muestra el estado del stock de un producto.
 *   stock = 0              -> Sin stock (rojo)
 *   stock <= stock minimo  -> Reponer   (amarillo)
 *   en otro caso           -> Disponible (verde)
 */
public class EstadoStockTag extends TagSupport {

    private static final long serialVersionUID = 1L;

    private int stock;
    private int minimo;

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public int getMinimo() {
        return minimo;
    }

    public void setMinimo(int minimo) {
        this.minimo = minimo;
    }

    @Override
    public int doStartTag() throws JspException {

        JspWriter writer = pageContext.getOut();

        String clase;
        String texto;

        if (stock <= 0) {
            clase = "text-bg-danger";
            texto = "Sin stock";
        } else if (stock <= minimo) {
            clase = "text-bg-warning";
            texto = "Reponer";
        } else {
            clase = "text-bg-success";
            texto = "Disponible";
        }

        try {

            writer.print("<span class='badge " + clase + "'>"
                       + texto
                       + "</span>");

        } catch (IOException e) {

            throw new JspException("Error al generar el estado del stock", e);
        }

        return SKIP_BODY;
    }

    @Override
    public int doEndTag() throws JspException {
        return EVAL_PAGE;
    }
}