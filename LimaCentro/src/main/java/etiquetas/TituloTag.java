package etiquetas;

import java.io.IOException;

import jakarta.servlet.jsp.JspException;
import jakarta.servlet.jsp.JspWriter;
import jakarta.servlet.jsp.tagext.TagSupport;

/**
 * Etiqueta con atributos: dibuja un título con el nivel y el color indicados.
 *   text:  texto del título
 *   nivel: 1 a 6 (h1 a h6)
 *   color: primary, secondary, success, danger, warning, info, dark
 */
public class TituloTag extends TagSupport {

    private static final long serialVersionUID = 1L;

    private String text;
    private String nivel;
    private String color;

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public String getNivel() {
        return nivel;
    }

    public void setNivel(String nivel) {
        this.nivel = nivel;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    @Override
    public int doStartTag() throws JspException {

        JspWriter writer = pageContext.getOut();

        // Nivel del encabezado (1 a 6)

        int h;

        try {
            h = Integer.parseInt(nivel);
        } catch (NumberFormatException e) {
            h = 3;
        }

        if (h < 1 || h > 6) {
            h = 3;
        }

        // Color permitido (clases de Bootstrap)

        String claseColor;

        switch (color == null ? "" : color) {

            case "primary":
            case "secondary":
            case "success":
            case "danger":
            case "warning":
            case "info":
            case "dark":
                claseColor = "text-" + color;
                break;

            default:
                claseColor = "text-dark";
        }

        try {

            writer.print("<h" + h + " class='fw-bold " + claseColor + "'>");
            writer.print(escaparHTML(text));
            writer.print("</h" + h + ">");

        } catch (IOException e) {

            throw new JspException("Error al generar el título", e);
        }

        return SKIP_BODY;
    }

    @Override
    public int doEndTag() throws JspException {
        return EVAL_PAGE;
    }

    private String escaparHTML(String valor) {

        if (valor == null) {
            return "";
        }

        return valor
                .replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#39;");
    }
}