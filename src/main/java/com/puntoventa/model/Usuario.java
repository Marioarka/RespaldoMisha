package com.puntoventa.model;

import lombok.Data;

@Data
public class Usuario {
	
	private Integer idUsuario;
    private String username;
    private String password;
    private String salt;
    private boolean esAdministrador;

}
