package com.puntoventa.utilerias;

import java.math.BigDecimal;
import java.util.List;

import com.puntoventa.model.DetalleVenta;

public class Utilerias {
	
	  public static String generarXmlDetallesVenta(List<DetalleVenta> detalles) {
		  StringBuilder xml = new StringBuilder();
	        xml.append("<Detalles>");
	        
	        for (DetalleVenta detalle : detalles) {
	            xml.append("<Detalle>")
	               .append(crearElemento("ID_Producto", detalle.getIdProducto()))
	               .append(crearElemento("Cantidad", detalle.getCantidad()))
	               .append(crearElemento("PrecioUnitario", detalle.getPrecioUnitario()))
	               .append(crearElemento("Descuento", detalle.getDescuento()))
	               .append(crearElemento("Subtotal", detalle.getSubtotal()))
	               .append(crearElemento("IVA", detalle.getIva()))
	               .append(crearElemento("Total", detalle.getTotal()))
	               .append("</Detalle>");
	        }
	        
	        xml.append("</Detalles>");
	        return xml.toString();
	  
	  }
	  
	  private static String crearElemento(String nombre, Object valor) {
	        if (valor == null) {
	            return "<" + nombre + "></" + nombre + ">";
	        }
	        
	        String valorStr;
	        if (valor instanceof BigDecimal) {
	            // Formatear BigDecimal sin notación científica
	            valorStr = ((BigDecimal) valor).toPlainString();
	        } else {
	            valorStr = valor.toString();
	        }
	        
	        return "<" + nombre + ">" + escapeXml(valorStr) + "</" + nombre + ">";
	    }
	    
	    private static String escapeXml(String input) {
	        if (input == null) return "";
	        
	        return input.replace("&", "&amp;")
	                   .replace("<", "&lt;")
	                   .replace(">", "&gt;")
	                   .replace("\"", "&quot;")
	                   .replace("'", "&apos;");
	    }
	
	
	
	

}
