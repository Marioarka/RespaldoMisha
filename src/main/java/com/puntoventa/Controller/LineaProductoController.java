package com.puntoventa.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.puntoventa.InterFac.ILineasProducto;
import com.puntoventa.InterFac.IProductos;
import com.puntoventa.model.LineaProducto;

@Controller
@RequestMapping("/lineas")
public class LineaProductoController {
	
	@Autowired
	private ILineasProducto productoRepository;
    
    @GetMapping("/")
    public String listarLineas(Model model) {
        model.addAttribute("lineas", productoRepository.findAllLineaProducto());
        return "lineas/lista";
    }
    
    @GetMapping("/nuevaLinea")
    public String mostrarFormularioNueva(Model model) {
        model.addAttribute("linea", new LineaProducto());
        return "lineas/formulario";
    }
    
    @GetMapping("/editarLinea/{id}")
    public String mostrarFormularioEditarLineaProducto(@PathVariable Integer id, Model model) {
        model.addAttribute("linea", productoRepository.findByIdLineaProducto(id));
        return "lineas/formulario";
    }
    
    @PostMapping("/guardarLinea")
    public String guardarLinea(@ModelAttribute LineaProducto linea, RedirectAttributes redirectAttributes) {
        int resultado = productoRepository.saveLineaProducto(linea);
        
        if (resultado > 0) {
            redirectAttributes.addFlashAttribute("success", "Línea guardada exitosamente");
        } else {
            redirectAttributes.addFlashAttribute("error", "Error al guardar la línea");
        }
        
        return "redirect:/lineas/";
    }
    
    @GetMapping("/eliminarLinea/{id}")
    public String eliminarLinea(@PathVariable Integer id, RedirectAttributes redirectAttributes) {
        try {
            int resultado = productoRepository.deleteByIdLineaProducto(id);
            
            if (resultado > 0) {
                redirectAttributes.addFlashAttribute("success", "Línea eliminada exitosamente");
            } else {
                redirectAttributes.addFlashAttribute("error", "No se pudo eliminar la línea");
            }
        } catch (DataIntegrityViolationException e) {
            redirectAttributes.addFlashAttribute("error", "No se puede eliminar: existen productos asociados a esta línea");
        }
        
        return "redirect:/lineas/";
    }

}
