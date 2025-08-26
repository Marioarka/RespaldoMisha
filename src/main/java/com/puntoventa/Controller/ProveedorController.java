package com.puntoventa.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.puntoventa.InterFac.IProveedores;
import com.puntoventa.model.Proveedor;


@Controller
@RequestMapping("/proveedores")
public class ProveedorController {
	
	@Autowired
	private IProveedores proveedorRepository;
	
	  @GetMapping("/")
	    public String listarProveedores(Model model) {
	        model.addAttribute("proveedores", proveedorRepository.findAll());
	        return "/proveedores/lista";
	    }
	    
	    @GetMapping("/nuevo")
	    public String mostrarFormularioNuevo(Model model) {
	        model.addAttribute("proveedor", new Proveedor());
	        model.addAttribute("modo", "nuevo");
	        return "/proveedores/formulario";
	    }
	    
	    @GetMapping("/editar/{id}")
	    public String mostrarFormularioEditar(@PathVariable Integer id, Model model) {
	        model.addAttribute("proveedor", proveedorRepository.findById(id));
	        model.addAttribute("modo", "editar");
	        return "/proveedores/formulario";
	    }
	    
	    @PostMapping("/guardar")
	    public String guardarProveedor(@ModelAttribute Proveedor proveedor, 
	                                 RedirectAttributes redirectAttributes) {
	        int resultado = proveedorRepository.insert(proveedor);
	        
	        if (resultado > 0) {
	            redirectAttributes.addFlashAttribute("success", "Proveedor guardado exitosamente");
	        } else {
	            redirectAttributes.addFlashAttribute("error", "Error al guardar el proveedor");
	        }
	        
	        return "redirect:/proveedores/";
	    }
	  
	    
	    @PostMapping("/actualizar/{id}")
	    public String actualizarProveedor(@PathVariable int id, @ModelAttribute Proveedor proveedor, 
	                                     RedirectAttributes redirectAttributes) {
	        proveedor.setIdProveedor(id);
	        proveedorRepository.update(proveedor);
	        redirectAttributes.addFlashAttribute("mensaje", "Proveedor actualizado exitosamente");
	        return "redirect:/proveedores/";
	    }
	    
	    @GetMapping("/desactivar/{id}")
	    public String mostrarConfirmacionDesactivar(@PathVariable int id, Model model) {
	        Proveedor proveedor = proveedorRepository.findById(id);
	        model.addAttribute("proveedor", proveedor);
	        return "/proveedores/confirmacion";
	    }

	    // Desactivar proveedor (borrado lógico)
	    @PostMapping("/desactivar/{id}")
	    public String desactivarProveedor(@PathVariable int id, RedirectAttributes redirectAttributes) {
	        if (proveedorRepository.existsById(id)) {
	            proveedorRepository.disable(id);
	            redirectAttributes.addFlashAttribute("mensaje", "Proveedor desactivado exitosamente");
	        } else {
	            redirectAttributes.addFlashAttribute("error", "No se encontró el proveedor");
	        }
	        return "redirect:/proveedores/";
	    }
	
	
	
	

}
