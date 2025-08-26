package com.puntoventa.model;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;

public class PromocionDTO {
	
	 private Integer idPromocion;

	    @NotBlank(message = "El nombre es obligatorio")
	    @Size(max = 100, message = "El nombre no puede exceder 100 caracteres")
	    private String nombre;

	    @NotNull(message = "El tipo de descuento es obligatorio")
	    private TipoDescuento tipoDescuento;

	    @NotNull(message = "El valor de descuento es obligatorio")
	    @DecimalMin(value = "0.0", inclusive = false, message = "El valor debe ser mayor que 0")
	    private BigDecimal valorDescuento;

	    @NotNull(message = "La fecha de inicio es obligatoria")
	    @FutureOrPresent(message = "La fecha de inicio debe ser hoy o en el futuro")
	    private LocalDate fechaInicio;

	    @NotNull(message = "La fecha de fin es obligatoria")
	    @Future(message = "La fecha de fin debe ser en el futuro")
	    private LocalDate fechaFin;

	    @DecimalMin(value = "0.0", message = "El monto mínimo no puede ser negativo")
	    private BigDecimal montoMinimo;

	    private Boolean activa;

		public Integer getIdPromocion() {
			return idPromocion;
		}

		public void setIdPromocion(Integer idPromocion) {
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
