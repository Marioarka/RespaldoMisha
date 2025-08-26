package com.puntoventa.model;

public enum  TipoDescuento {
	
	PORCENTAJE("Porcentaje"),
    MONTO_FIJO("Monto Fijo");

    private final String descripcion;

    TipoDescuento(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }

}
