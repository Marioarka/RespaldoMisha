package com.puntoventa.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;


public class Proveedor {
	
		private Integer idProveedor;
		//@NotBlank(message = "La razón social es obligatoria")
	  //  @Size(max = 100, message = "La razón social no puede exceder los 100 caracteres")
	    private String razonSocial;
	//	 @NotBlank(message = "El RFC es obligatorio")
	//	 @Pattern(regexp = "^[A-Z&Ñ]{3,4}[0-9]{6}[A-Z0-9]{3}$", 
	//	             message = "El RFC no tiene un formato válido")
	    private String rfc;
		// @Size(max = 100, message = "El contacto principal no puede exceder los 100 caracteres")
	    private String contactoPrincipal;
		//  @Pattern(regexp = "^[0-9]{10,15}$", message = "El teléfono debe contener solo números (10-15 dígitos)")
	    private String telefono;
	//	  @Email(message = "El email no tiene un formato válido")
	    private String email;
	    private String direccion;
	    private Boolean activo;
	    
	    // Constructores
	    public Proveedor() {
	        this.activo = true;
	    }

	    public Proveedor(Integer idProveedor, String razonSocial, String rfc, String contactoPrincipal, 
	                    String telefono, String email, String direccion, Boolean activo) {
	        this.idProveedor = idProveedor;
	        this.razonSocial = razonSocial;
	        this.rfc = rfc;
	        this.contactoPrincipal = contactoPrincipal;
	        this.telefono = telefono;
	        this.email = email;
	        this.direccion = direccion;
	        this.activo = activo;
	    }

	    // Getters y Setters
	    public Integer getIdProveedor() {
	        return idProveedor;
	    }

	    public void setIdProveedor(Integer idProveedor) {
	        this.idProveedor = idProveedor;
	    }

	    public String getRazonSocial() {
	        return razonSocial;
	    }

	    public void setRazonSocial(String razonSocial) {
	        this.razonSocial = razonSocial;
	    }

	    public String getRfc() {
	        return rfc;
	    }

	    public void setRfc(String rfc) {
	        this.rfc = rfc;
	    }

	    public String getContactoPrincipal() {
	        return contactoPrincipal;
	    }

	    public void setContactoPrincipal(String contactoPrincipal) {
	        this.contactoPrincipal = contactoPrincipal;
	    }

	    public String getTelefono() {
	        return telefono;
	    }

	    public void setTelefono(String telefono) {
	        this.telefono = telefono;
	    }

	    public String getEmail() {
	        return email;
	    }

	    public void setEmail(String email) {
	        this.email = email;
	    }

	    public String getDireccion() {
	        return direccion;
	    }

	    public void setDireccion(String direccion) {
	        this.direccion = direccion;
	    }

	    public Boolean getActivo() {
	        return activo;
	    }

	    public void setActivo(Boolean activo) {
	        this.activo = activo;
	    }

}
