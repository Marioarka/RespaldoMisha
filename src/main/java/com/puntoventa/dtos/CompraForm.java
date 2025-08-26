package com.puntoventa.dtos;

import java.util.ArrayList;
import java.util.List;

public class CompraForm {
	
	private String numeroFactura;
    private Integer idProveedor;
    private List<DetalleCompraDTO> detalles = new ArrayList<DetalleCompraDTO>();
    
	public String getNumeroFactura() {
		return numeroFactura;
	}
	public void setNumeroFactura(String numeroFactura) {
		this.numeroFactura = numeroFactura;
	}
	public Integer getIdProveedor() {
		return idProveedor;
	}
	public void setIdProveedor(Integer idProveedor) {
		this.idProveedor = idProveedor;
	}
	public List<DetalleCompraDTO> getDetalles() {
		return detalles;
	}
	public void setDetalles(List<DetalleCompraDTO> detalles) {
		this.detalles = detalles;
	}
    
    

}
