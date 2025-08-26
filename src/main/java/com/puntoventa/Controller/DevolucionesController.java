package com.puntoventa.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class DevolucionesController {
	
	@PostMapping("/GeneraDevolucion")
	public String generaDevolucion() {
		
		return "";
	}
	
	@PostMapping("/CancelaDevolucion")
	public String cancelaDevolucion() {
		return "";
	}
	
	@PostMapping("/traeDevolucion")
	public String traeDevolucion() {
		
		
		return "";
	}
	
}
