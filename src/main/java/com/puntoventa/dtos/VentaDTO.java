package com.puntoventa.dtos;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import com.puntoventa.model.DetalleVenta;

public class VentaDTO {
	
	private List<DetalleVenta> detalles;
    private BigDecimal descuentoGlobal;
    private BigDecimal subtotal;
    private BigDecimal iva;
    private BigDecimal total;
    
    // Para búsqueda de productos
    private String criterioBusqueda;
    
    public VentaDTO() {
        this.detalles = new ArrayList<>();
        this.descuentoGlobal = BigDecimal.ZERO;
        this.subtotal = BigDecimal.ZERO;
        this.iva = BigDecimal.ZERO;
        this.total = BigDecimal.ZERO;
    }

	public List<DetalleVenta> getDetalles() {
		return detalles;
	}

	public void setDetalles(List<DetalleVenta> detalles) {
		this.detalles = detalles;
	}

	public BigDecimal getDescuentoGlobal() {
		return descuentoGlobal;
	}

	public void setDescuentoGlobal(BigDecimal descuentoGlobal) {
		this.descuentoGlobal = descuentoGlobal;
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

	public String getCriterioBusqueda() {
		return criterioBusqueda;
	}

	public void setCriterioBusqueda(String criterioBusqueda) {
		this.criterioBusqueda = criterioBusqueda;
	}
    
    
    

}
