package com.puntoventa.model;




public class ClaveAlterna {
	
	 private Integer idClaveAlterna;
	    private Integer idProducto;
	    private String codigoAlterno;
	    private String descripcion;
	    
	    public ClaveAlterna() {}
	    
	    public ClaveAlterna(Integer idClaveAlterna, Integer idProducto, String codigoAlterno, String descripcion) {
	        this.idClaveAlterna = idClaveAlterna;
	        this.idProducto = idProducto;
	        this.codigoAlterno = codigoAlterno;
	        this.descripcion = descripcion;
	    }
	    
	    // Getters y Setters
	    public Integer getIdClaveAlterna() {
	        return idClaveAlterna;
	    }

	    public void setIdClaveAlterna(Integer idClaveAlterna) {
	        this.idClaveAlterna = idClaveAlterna;
	    }

	    public Integer getIdProducto() {
	        return idProducto;
	    }

	    public void setIdProducto(Integer idProducto) {
	        this.idProducto = idProducto;
	    }

	    public String getCodigoAlterno() {
	        return codigoAlterno;
	    }

	    public void setCodigoAlterno(String codigoAlterno) {
	        this.codigoAlterno = codigoAlterno;
	    }

	    public String getDescripcion() {
	        return descripcion;
	    }

	    public void setDescripcion(String descripcion) {
	        this.descripcion = descripcion;
	    }

}
