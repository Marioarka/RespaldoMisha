package com.puntoventa.InterFac;

import java.util.List;

import com.puntoventa.model.DetalleVenta;

public interface IDetalleVenta {
	
	List<DetalleVenta> findByVentaId(int idVenta);
    int insert(DetalleVenta detalleVenta);
    int update(DetalleVenta detalleVenta);
    int delete(int id);
    int deleteByVentaId(int idVenta);

}
