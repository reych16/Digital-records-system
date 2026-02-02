package proyecto.diocesis.modelo;

import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.convert.Converter;
import javax.faces.convert.FacesConverter;

import diocesis.modelo.ParroquiaTO;
import proyecto.diocesis.controller.FichaCompletaController;

@FacesConverter(forClass = ParroquiaTO.class)
public class ParroquiaTOConverter implements Converter {

    @Override
    public Object getAsObject(FacesContext context, UIComponent component, String value) {
        if (value == null || value.isEmpty()) {
            return null;
        }
        Integer id = Integer.valueOf(value);

        // Buscar parroquia desde el controller original
        FichaCompletaController controller = context.getApplication()
                .evaluateExpressionGet(context, "#{FichaCompletaController}", FichaCompletaController.class);

        if (controller != null && controller.getParroquias() != null) {
            for (ParroquiaTO p : controller.getParroquias()) {
                if (p.getId().equals(id)) {
                    return p;
                }
            }
        }
        return null; 
    }

    @Override
    public String getAsString(FacesContext context, UIComponent component, Object value) {
        if (value == null) {
            return "";
        }

        if (value instanceof ParroquiaTO) {
            ParroquiaTO parroquia = (ParroquiaTO) value;
            return parroquia.getId() != null ? parroquia.getId().toString() : "";
        }

        return "";
    }
}
