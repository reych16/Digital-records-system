package proyecto.diocesis.modelo;

import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.convert.Converter;
import javax.faces.convert.FacesConverter;
import diocesis.modelo.ParroquiaTO;
import proyecto.diocesis.controller.EventoController;

@FacesConverter("parroquiaEventoConverter")
public class ParroquiaEventoConverter implements Converter {

    @Override
    public Object getAsObject(FacesContext context, UIComponent component, String value) {

        if (value == null || value.isEmpty()) {
            return null;
        }

        Integer id = Integer.valueOf(value);

        EventoController eventoController = context.getApplication()
                .evaluateExpressionGet(context, "#{eventoController}", EventoController.class);

        if (eventoController != null && eventoController.getParroquias() != null) {
            for (ParroquiaTO p : eventoController.getParroquias()) {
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
            ParroquiaTO p = (ParroquiaTO) value;
            return p.getId() != null ? p.getId().toString() : "";
        }

        return "";
    }
    
    
    
    
}