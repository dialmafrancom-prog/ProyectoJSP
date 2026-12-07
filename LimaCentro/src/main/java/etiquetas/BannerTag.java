package etiquetas;

import java.io.IOException;

import jakarta.servlet.jsp.JspException;
import jakarta.servlet.jsp.JspWriter;
import jakarta.servlet.jsp.tagext.TagSupport;

/**
 * Etiqueta sin atributos: dibuja el banner de bienvenida de la ferretería.
 * Uso: tagBanner (sin atributos)
 */
public class BannerTag extends TagSupport {

    private static final long serialVersionUID = 1L;

    @Override
    public int doStartTag() throws JspException {

        JspWriter writer = pageContext.getOut();

        try {

            writer.print("<div class='alert alert-warning shadow-sm p-4 mb-4'>");

            writer.print("<h4 class='alert-heading fw-bold'>"
                       + "Ferretería Lima Centro"
                       + "</h4>");

            writer.print("<p class='mb-1'>"
                       + "Sistema de gestión de inventario y ventas."
                       + "</p>");

            writer.print("<small>"
                       + "Mensaje generado desde una Custom Tag."
                       + "</small>");

            writer.print("</div>");

        } catch (IOException e) {

            throw new JspException("Error al generar el banner", e);
        }

        return SKIP_BODY;
    }

    @Override
    public int doEndTag() throws JspException {
        return EVAL_PAGE;
    }
}