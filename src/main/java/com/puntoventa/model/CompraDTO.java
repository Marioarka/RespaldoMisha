package com.puntoventa.model;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

import java.util.List;

import com.puntoventa.dtos.DetalleCompraDTO;

public class CompraDTO {
	
	
	  private Integer idCompra;

	    @NotBlank(message = "El número de factura es obligatorio")
	    @Size(max = 50, message = "El número de factura no puede exceder 50 caracteres")
	    private String numeroFactura;

	  
	    private String codigoBarras;
	    @NotNull(message = "El proveedor es obligatorio")
	    private Integer idProveedor;
	    private Proveedor proveedor;
	  

	    @NotNull(message = "Debe agregar al menos un producto")
	    @Size(min = 1, message = "Debe agregar al menos un producto")
	    private List<DetalleCompraDTO> detalles;
	    
	    private BigDecimal subtotal;
	    private BigDecimal iva;
	    private BigDecimal total;

		public Integer getIdCompra() {
			return idCompra;
		}

		public void setIdCompra(Integer idCompra) {
			this.idCompra = idCompra;
		}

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

		public Proveedor getProveedor() {
			return proveedor;
		}

		public void setProveedor(Proveedor proveedor) {
			this.proveedor = proveedor;
		}

		public String getCodigoBarras() {
			return codigoBarras;
		}

		public void setCodigoBarras(String codigoBarras) {
			this.codigoBarras = codigoBarras;
		}

	
		
		
		
	    
	    

}
