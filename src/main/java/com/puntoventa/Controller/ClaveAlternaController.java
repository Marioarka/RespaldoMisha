package com.puntoventa.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.puntoventa.InterFac.IClaveAlterna;
import com.puntoventa.InterFac.IProductos;
import com.puntoventa.model.ClaveAlterna;
import com.puntoventa.model.Producto;



@Controller
@RequestMapping("/claves-alternas")
public class ClaveAlternaController {
	
	@Autowired
	private IClaveAlterna claveAlternaRepository;
	
	@Autowired
	private IProductos productoRepository;
	
	
	 // Listar claves alternas de un producto
    @GetMapping("/producto/{idProducto}")
    public String listarClavesProducto(@PathVariable int idProducto, Model model) {
        Producto producto = productoRepository.findByIdWithLinea(idProducto);
        List<ClaveAlterna> claves = claveAlternaRepository.findByProductoId(idProducto);
        
        model.addAttribute("producto", producto);
        model.addAttribute("claves", claves);
        return "/clave-alterna/lista";
    }
    
    // Mostrar formulario para nueva clave alterna
    @GetMapping("/nueva/{idProducto}")
    public String mostrarFormularioNueva(@PathVariable int idProducto, Model model) {
        Producto producto = productoRepository.findByIdWithLinea(idProducto);
        ClaveAlterna claveAlterna = new ClaveAlterna();
        claveAlterna.setIdProducto(idProducto);
        
        model.addAttribute("producto", producto);
        model.addAttribute("claveAlterna", claveAlterna);
        model.addAttribute("modo", "nueva");
        return "/clave-alterna/formulario";
    }
    
    // Guardar nueva clave alterna
    @PostMapping("/guardar")
    public String guardarClaveAlterna(@ModelAttribute ClaveAlterna claveAlterna, 
                                    RedirectAttributes redirectAttributes) {
        // Validar código alterno único
        if (claveAlternaRepository.existsByCodigoAlterno(claveAlterna.getCodigoAlterno(), null)) {
            redirectAttributes.addFlashAttribute("error", "El código alterno ya existe");
            return "redirect:/claves-alternas/nueva/" + claveAlterna.getIdProducto();
        }
        
        claveAlternaRepository.insert(claveAlterna);
        redirectAttributes.addFlashAttribute("mensaje", "Clave alterna creada exitosamente");
        return "redirect:/claves-alternas/producto/" + claveAlterna.getIdProducto();
    }
    
    // Mostrar formulario para editar clave alterna
    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable int id, Model model) {
        ClaveAlterna claveAlterna = claveAlternaRepository.findById(id);
        Producto producto = productoRepository.findByIdWithLinea(claveAlterna.getIdProducto());
        
        model.addAttribute("producto", producto);
        model.addAttribute("claveAlterna", claveAlterna);
        model.addAttribute("modo", "editar");
        return "/clave-alterna/formulario";
    }
    
    // Actualizar clave alterna existente
    @PostMapping("/actualizar/{id}")
    public String actualizarClaveAlterna(@PathVariable int id, 
                                       @ModelAttribute ClaveAlterna claveAlterna,
                                       RedirectAttributes redirectAttributes) {
        // Validar código alterno único (excluyendo la clave actual)
        if (claveAlternaRepository.existsByCodigoAlterno(claveAlterna.getCodigoAlterno(), id)) {
            redirectAttributes.addFlashAttribute("error", "El código alterno ya existe");
            return "redirect:/claves-alternas/editar/" + id;
        }
        
        claveAlterna.setIdClaveAlterna(id);
        claveAlternaRepository.update(claveAlterna);
        redirectAttributes.addFlashAttribute("mensaje", "Clave alterna actualizada exitosamente");
        return "redirect:/claves-alternas/producto/" + claveAlterna.getIdProducto();
    }
    
    // Eliminar clave alterna
    @PostMapping("/eliminar/{id}")
    public String eliminarClaveAlterna(@PathVariable int id, RedirectAttributes redirectAttributes) {
        ClaveAlterna claveAlterna = claveAlternaRepository.findById(id);
        if (claveAlternaRepository.existsById(id)) {
            claveAlternaRepository.delete(id);
            redirectAttributes.addFlashAttribute("mensaje", "Clave alterna eliminada exitosamente");
        } else {
            redirectAttributes.addFlashAttribute("error", "No se encontró la clave alterna");
        }
        return "redirect:/claves-alternas/producto/" + claveAlterna.getIdProducto();
    }

}
