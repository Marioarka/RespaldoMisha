package com.puntoventa.model;

public class ResultadoVenta {
	
	 	private int idVenta;
	    private String mensaje;
	    private boolean error;
	    
	    public ResultadoVenta() {}
	    
	    public ResultadoVenta(int idVenta, String mensaje, boolean error) {
	        this.idVenta = idVenta;
	        this.mensaje = mensaje;
	        this.error = error;
	    }
	    
		public int getIdVenta() {
			return idVenta;
		}
		public void setIdVenta(int idVenta) {
			this.idVenta = idVenta;
		}
		public String getMensaje() {
			return mensaje;
		}
		public void setMensaje(String mensaje) {
			this.mensaje = mensaje;
		}
		public boolean isError() {
			return error;
		}
		public void setError(boolean error) {
			this.error = error;
		}
	    
	    

}
