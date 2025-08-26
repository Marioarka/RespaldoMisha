package com.puntoventa.model;

import java.math.BigDecimal;




public class Producto {

	
	private Integer idProducto;
    private String codigoBarras;
    private String descripcion;
    private Integer idLineaProducto;
    private String lineaProductoNombre; // Para mostrar en vistas
    private String unidadMedida;
    private BigDecimal precioCompra;
    private BigDecimal precioVenta;
    private BigDecimal stockActual;
    private BigDecimal stockMinimo;
    private String ubicacion;
    private Boolean activo;
    
    // Constructores
    public Producto() {
        this.activo = true;
        this.stockActual = BigDecimal.ZERO;
        this.stockMinimo = BigDecimal.ZERO;
    }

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

	public String getLineaProductoNombre() {
		return lineaProductoNombre;
	}

	public void setLineaProductoNombre(String lineaProductoNombre) {
		this.lineaProductoNombre = lineaProductoNombre;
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

	@Override
	public String toString() {
		return "Producto [idProducto=" + idProducto + ", codigoBarras=" + codigoBarras + ", descripcion=" + descripcion
				+ ", idLineaProducto=" + idLineaProducto + ", lineaProductoNombre=" + lineaProductoNombre
				+ ", unidadMedida=" + unidadMedida + ", precioCompra=" + precioCompra + ", precioVenta=" + precioVenta
				+ ", stockActual=" + stockActual + ", stockMinimo=" + stockMinimo + ", ubicacion=" + ubicacion
				+ ", activo=" + activo + "]";
	}
    
    
    
  
}
