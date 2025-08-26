package com.puntoventa.InterFac;

import java.util.Map;



import com.puntoventa.model.Usuario;


public interface IUsuarios {
	
	 public int crearUsuario(String username, String password, boolean esAdministrador);
	 public Map<String, Object> validarLogin(String username, String password);
	 public int cambiarPassword(int idUsuario, String nuevaPassword);
	 public Usuario obtenerPorId(int idUsuario);

}
