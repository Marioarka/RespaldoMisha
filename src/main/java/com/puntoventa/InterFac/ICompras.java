package com.puntoventa.InterFac;

import java.util.List;

import com.puntoventa.dtos.DetalleCompraDTO;
import com.puntoventa.model.Compra;


public interface ICompras {
	
	 public List<Compra> findAll();
	 public Compra findById(int id);
	 public Long registrarCompra(String numeroFactura, Integer idProveedor, List<DetalleCompraDTO> detalles);
	 public boolean existsByNumeroFacturaAndProveedor(String numeroFactura, int idProveedor);
	 public List<Compra> findByProveedor(int idProveedor);
	 public List<Compra> findByFecha(java.time.LocalDate fechaInicio, java.time.LocalDate fechaFin);
	
	

}
