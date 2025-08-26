package com.puntoventa.dtos;

import java.math.BigDecimal;

public class DetalleCompraDTO {
	
	private Integer idProducto;
    private BigDecimal cantidad;
    private BigDecimal costoUnitario;
    private Boolean aplicaIva;
    private BigDecimal subtotal;
    private BigDecimal iva;
    private BigDecimal total;
	public Integer getIdProducto() {
		return idProducto;
	}
	public void setIdProducto(Integer idProducto) {
		this.idProducto = idProducto;
	}
	public BigDecimal getCantidad() {
		return cantidad;
	}
	public void setCantidad(BigDecimal cantidad) {
		this.cantidad = cantidad;
	}
	public BigDecimal getCostoUnitario() {
		return costoUnitario;
	}
	public void setCostoUnitario(BigDecimal costoUnitario) {
		this.costoUnitario = costoUnitario;
	}
	public Boolean getAplicaIva() {
		return aplicaIva;
	}
	public void setAplicaIva(Boolean aplicaIva) {
		this.aplicaIva = aplicaIva;
	}
	public BigDecimal getSubtotal() {
		return subtotal;
	}
	public void setSubtotal(BigDecimal subtotal) {
		this.subtotal = subtotal;
	}
	public BigDecimal getIva() {
		return iva;
	}
	public void setIva(BigDecimal iva) {
		this.iva = iva;
	}
	public BigDecimal getTotal() {
		return total;
	}
	public void setTotal(BigDecimal total) {
		this.total = total;
	}
    
    

}
