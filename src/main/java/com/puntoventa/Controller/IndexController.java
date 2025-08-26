package com.puntoventa.Controller;


import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.puntoventa.InterFac.IUsuarios;

import jakarta.servlet.http.HttpSession;



@Controller
public class IndexController {
	
	@Autowired
	private IUsuarios usuarioRepository;
	
	@GetMapping("/")
	public String home() {
		return "index"; 
	}
	
	
	@PostMapping("/principal")
	public String principal(@RequestParam String username, 
            @RequestParam String password,
            HttpSession session,
            Model model){
			int resultadoInt = 0;
		 Map<String, Object> resultado = usuarioRepository.validarLogin(username, password);
		 List<Map<String, Object>> resultList = (List<Map<String, Object>>) resultado.get("result");
		 Map<String, Object> firstResult = resultList.get(0);
		
		 
		
			 resultadoInt = Integer.valueOf(firstResult.get("Resultado").toString());
		 
	        
	        switch (resultadoInt) {
	            case 1: // Login exitoso
	               session.setAttribute("idUsuario", firstResult.get("id_usuario").toString());
	                session.setAttribute("esAdmin", "1".equals(firstResult.get("es_administrador").toString()));
	                return "./Administrador/home";
	            case 2: // Usuario no existe
	                model.addAttribute("error", "Usuario no encontrado");
	                break;
	            case 3: // Contraseña incorrecta
	                model.addAttribute("error", "Contraseña incorrecta");
	                break;
	            default:
	                model.addAttribute("error", "Error desconocido");
	        }
		
		
		
		
		
		
		return "index";
		
		
	}
	
	@GetMapping("/home")
	public String homeAll() {
		
		return "./Administrador/home";
		
	}

}
