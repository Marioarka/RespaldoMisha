package com.puntoventa.model;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public class ProductoDTO {
	
	 	private Integer idProducto;

	    @NotBlank(message = "El código de barras es obligatorio")
	    @Size(max = 50, message = "El código de barras no puede exceder 50 caracteres")
	    private String codigoBarras;

	    @NotBlank(message = "La descripción es obligatoria")
	    @Size(max = 100, message = "La descripción no puede exceder 100 caracteres")
	    private String descripcion;

	    @NotNull(message = "La línea de producto es obligatoria")
	    private Integer idLineaProducto;

	    @NotBlank(message = "La unidad de medida es obligatoria")
	    @Size(max = 20, message = "La unidad de medida no puede exceder 20 caracteres")
	    private String unidadMedida;

	    @NotNull(message = "El precio de compra es obligatorio")
	    @DecimalMin(value = "0.0", inclusive = false, message = "El precio de compra debe ser mayor que 0")
	    private BigDecimal precioCompra;

	    @NotNull(message = "El precio de venta es obligatorio")
	    @DecimalMin(value = "0.0", inclusive = false, message = "El precio de venta debe ser mayor que 0")
	    private BigDecimal precioVenta;

	    @NotNull(message = "El stock actual es obligatorio")
	    @DecimalMin(value = "0.0", message = "El stock actual no puede ser negativo")
	    private BigDecimal stockActual;

	    @NotNull(message = "El stock mínimo es obligatorio")
	    @DecimalMin(value = "0.0", message = "El stock mínimo no puede ser negativo")
	    private BigDecimal stockMinimo;

	    @Size(max = 50, message = "La ubicación no puede exceder 50 caracteres")
	    private String ubicacion;

	    private Boolean activo;

		public Integer getIdProducto() {
			return idProducto;
		}

		public void setIdProducto(Integer idProducto) {
			this.idProducto = idProducto;
		}

		public String getCodigoBarras() {
			return codigoBarras;
		}

		public void setCodigoBarras(String codigoBarras) {
			this.codigoBarras = codigoBarras;
		}

		public String getDescripcion() {
			return descripcion;
		}

		public void setDescripcion(String descripcion) {
			this.descripcion = descripcion;
		}

		public Integer getIdLineaProducto() {
			return idLineaProducto;
		}

		public void setIdLineaProducto(Integer idLineaProducto) {
			this.idLineaProducto = idLineaProducto;
		}

		public String getUnidadMedida() {
			return unidadMedida;
		}

		public void setUnidadMedida(String unidadMedida) {
			this.unidadMedida = unidadMedida;
		}

		public BigDecimal getPrecioCompra() {
			return precioCompra;
		}

		public void setPrecioCompra(BigDecimal precioCompra) {
			this.precioCompra = precioCompra;
		}

		public BigDecimal getPrecioVenta() {
			return precioVenta;
		}

		public void setPrecioVenta(BigDecimal precioVenta) {
			this.precioVenta = precioVenta;
		}

		public BigDecimal getStockActual() {
			return stockActual;
		}

		public void setStockActual(BigDecimal stockActual) {
			this.stockActual = stockActual;
		}

		public BigDecimal getStockMinimo() {
			return stockMinimo;
		}

		public void setStockMinimo(BigDecimal stockMinimo) {
			this.stockMinimo = stockMinimo;
		}

		public String getUbicacion() {
			return ubicacion;
		}

		public void setUbicacion(String ubicacion) {
			this.ubicacion = ubicacion;
		}

		public Boolean getActivo() {
			return activo;
		}

		public void setActivo(Boolean activo) {
			this.activo = activo;
		}
	    
	    


}
