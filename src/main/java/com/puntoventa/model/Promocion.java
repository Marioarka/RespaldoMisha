package com.puntoventa.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Promocion {
	
	 	private int idPromocion;
	    private String nombre;
	    private TipoDescuento tipoDescuento;
	    private BigDecimal valorDescuento;
	    private LocalDate fechaInicio;
	    private LocalDate fechaFin;
	    private BigDecimal montoMinimo;
	    private Boolean activa;
	    
	    
		public int getIdPromocion() {
			return idPromocion;
		}
		public void setIdPromocion(int idPromocion) {
			this.idPromocion = idPromocion;
		}
		public String getNombre() {
			return nombre;
		}
		public void setNombre(String nombre) {
			this.nombre = nombre;
		}
		public TipoDescuento getTipoDescuento() {
			return tipoDescuento;
		}
		public void setTipoDescuento(TipoDescuento tipoDescuento) {
			this.tipoDescuento = tipoDescuento;
		}
		public BigDecimal getValorDescuento() {
			return valorDescuento;
		}
		public void setValorDescuento(BigDecimal valorDescuento) {
			this.valorDescuento = valorDescuento;
		}
		public LocalDate getFechaInicio() {
			return fechaInicio;
		}
		public void setFechaInicio(LocalDate fechaInicio) {
			this.fechaInicio = fechaInicio;
		}
		public LocalDate getFechaFin() {
			return fechaFin;
		}
		public void setFechaFin(LocalDate fechaFin) {
			this.fechaFin = fechaFin;
		}
		public BigDecimal getMontoMinimo() {
			return montoMinimo;
		}
		public void setMontoMinimo(BigDecimal montoMinimo) {
			this.montoMinimo = montoMinimo;
		}
		public Boolean getActiva() {
			return activa;
		}
		public void setActiva(Boolean activa) {
			this.activa = activa;
		}
	    
	    
	    

}
