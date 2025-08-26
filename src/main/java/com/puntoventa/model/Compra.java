package com.puntoventa.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.springframework.data.annotation.Id;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Table;

@Entity
@Table(name = "Compra")
public class Compra {
	
	 	@Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long idCompra;
	    
	    private String numeroFactura;
	    private LocalDateTime fechaCompra;
	    private Integer idProveedor;
	    private BigDecimal subtotal;
	    private BigDecimal iva;
	    private BigDecimal total;
	    
		public Long getIdCompra() {
			return idCompra;
		}
		public void setIdCompra(Long idCompra) {
			this.idCompra = idCompra;
		}
		public String getNumeroFactura() {
			return numeroFactura;
		}
		public void setNumeroFactura(String numeroFactura) {
			this.numeroFactura = numeroFactura;
		}
		public LocalDateTime getFechaCompra() {
			return fechaCompra;
		}
		public void setFechaCompra(LocalDateTime fechaCompra) {
			this.fechaCompra = fechaCompra;
		}
		public Integer getIdProveedor() {
			return idProveedor;
		}
		public void setIdProveedor(Integer idProveedor) {
			this.idProveedor = idProveedor;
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
