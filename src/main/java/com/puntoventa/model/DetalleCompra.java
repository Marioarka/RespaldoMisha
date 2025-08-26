package com.puntoventa.model;

import java.math.BigDecimal;

import org.springframework.data.annotation.Id;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

public class DetalleCompra {
	
	 	@Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long idDetalleCompra;
	    
	    private Long idCompra;
	    private Integer idProducto;
	    private BigDecimal cantidad;
	    private BigDecimal costoUnitario;
	    private Boolean aplicaIva;
	    private BigDecimal subtotal;
	    private BigDecimal iva;
	    private BigDecimal total;
		public Long getIdDetalleCompra() {
			return idDetalleCompra;
		}
		public void setIdDetalleCompra(Long idDetalleCompra) {
			this.idDetalleCompra = idDetalleCompra;
		}
		public Long getIdCompra() {
			return idCompra;
		}
		public void setIdCompra(Long idCompra) {
			this.idCompra = idCompra;
		}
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
