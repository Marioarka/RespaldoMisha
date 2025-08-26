package com.puntoventa.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class PromocionesController {
	
	@PostMapping("/creaPromocion")
	public String crearPromocion() {
		return "";
	}
	
	@PostMapping("/editaPromocion")
	public String editaPromocion(){
		return "";
	}
	
	@PostMapping("/eliminaPromocion")
	public String eliminaPromocion() {
		
		return "";
	}
	
	@PostMapping("/traePromocion")
	public String traePromocion() {
		return "";
	}
	

}
