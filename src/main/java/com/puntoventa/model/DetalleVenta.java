package com.puntoventa.model;

import java.math.BigDecimal;

public class DetalleVenta {
	
	 	private int idDetalleVenta;
	    private int idVenta;
	    private int idProducto;
	    private BigDecimal cantidad;
	    private BigDecimal precioUnitario;
	    private BigDecimal descuento;
	    private BigDecimal subtotal;
	    private BigDecimal iva;
	    private BigDecimal total;
	    
	    private String nombreProducto;
	    private String codigoBarras;
	    
	    
		public int getIdDetalleVenta() {
			return idDetalleVenta;
		}
		public void setIdDetalleVenta(int idDetalleVenta) {
			this.idDetalleVenta = idDetalleVenta;
		}
		public int getIdVenta() {
			return idVenta;
		}
		public void setIdVenta(int idVenta) {
			this.idVenta = idVenta;
		}
		public int getIdProducto() {
			return idProducto;
		}
		public void setIdProducto(int idProducto) {
			this.idProducto = idProducto;
		}
		public BigDecimal getCantidad() {
			return cantidad;
		}
		public void setCantidad(BigDecimal cantidad) {
			this.cantidad = cantidad;
		}
		public BigDecimal getPrecioUnitario() {
			return precioUnitario;
		}
		public void setPrecioUnitario(BigDecimal precioUnitario) {
			this.precioUnitario = precioUnitario;
		}
		public BigDecimal getDescuento() {
			return descuento;
		}
		public void setDescuento(BigDecimal descuento) {
			this.descuento = descuento;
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
		public String getNombreProducto() {
			return nombreProducto;
		}
		public void setNombreProducto(String nombreProducto) {
			this.nombreProducto = nombreProducto;
		}
		public String getCodigoBarras() {
			return codigoBarras;
		}
		public void setCodigoBarras(String codigoBarras) {
			this.codigoBarras = codigoBarras;
		}
	    
	    
	    

}
