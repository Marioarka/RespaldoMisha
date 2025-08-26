package com.puntoventa.InterFac;

import java.math.BigDecimal;
import java.util.List;

import com.puntoventa.model.DetalleVenta;
import com.puntoventa.model.ResultadoVenta;
import com.puntoventa.model.Venta;

public interface IVenta {
	
	 List<Venta> findAll();
	    Venta findById(int id);
	    int insert(Venta venta);
	    int update(Venta venta);
	    int delete(int id);
	    List<Venta> findByFecha(java.time.LocalDate fecha);
	    int getNextId();
	    ResultadoVenta registrarVentaConDetalles(List<DetalleVenta> detalles, 
                BigDecimal descuentoTotal, 
                Integer idUsuario);

}
