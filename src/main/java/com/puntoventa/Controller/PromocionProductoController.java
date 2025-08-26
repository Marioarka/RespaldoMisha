package com.puntoventa.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.puntoventa.InterFac.ILineasProducto;
import com.puntoventa.InterFac.IProductos;
import com.puntoventa.InterFac.IPromocion;
import com.puntoventa.InterFac.IpromocionProducto;
import com.puntoventa.model.LineaProducto;
import com.puntoventa.model.Producto;
import com.puntoventa.model.Promocion;
import com.puntoventa.model.PromocionProducto;

import jakarta.validation.Valid;



@Controller
@RequestMapping("/promocionproducto")
public class PromocionProductoController {
	
	 @Autowired
	    private IpromocionProducto promocionProductoRepository;
	    
	    @Autowired
	    private IPromocion promocionRepository;
	    
	    @Autowired
	    private IProductos productoRepository;
	    
	    @Autowired
	    private ILineasProducto lineaProductoRepository;
	    
	    @GetMapping("/")
	    public String listarPromocionProductos(Model model) {
	        model.addAttribute("promocionProductos", promocionProductoRepository.findAll());
	        return "/promocionproducto/lista";
	    }
	    
	    @GetMapping("/nueva")
	    public String mostrarFormularioNueva(Model model) {
	        PromocionProducto promocionProducto = new PromocionProducto();
	        
	        // Cargar datos para los selects
	        cargarDatosFormulario(model);
	        model.addAttribute("promocionProducto", promocionProducto);
	        
	        return "/promocionproducto/formulario";
	    }
	    
	    @PostMapping("/guardar")
	    public String guardarPromocionProducto(@Valid @ModelAttribute PromocionProducto promocionProducto, 
	                                         BindingResult bindingResult, Model model,
	                                         RedirectAttributes redirectAttributes) {
	        
	        if (bindingResult.hasErrors()) {
	            cargarDatosFormulario(model);
	            return "/promocionproducto/formulario";
	        }
	        
	        // Validar que al menos uno de los campos esté lleno
	        if (promocionProducto.getIdProducto() == null && promocionProducto.getIdLineaProducto() == null) {
	            bindingResult.rejectValue("idProducto", "error.promocionProducto", 
	                    "Debe seleccionar al menos un producto o una línea de producto");
	            cargarDatosFormulario(model);
	            return "/promocionproducto/formulario";
	        }
	        
	        // Validar que no exista la relación
	        boolean existe = promocionProductoRepository.existsRelation(
	                promocionProducto.getIdPromocion(),
	                promocionProducto.getIdProducto(),
	                promocionProducto.getIdLineaProducto());
	        
	        if (existe) {
	            bindingResult.reject("error.promocionProducto", 
	                    "Esta relación promoción-producto ya existe");
	            cargarDatosFormulario(model);
	            return "/promocionproducto/formulario";
	        }
	        
	        promocionProductoRepository.insert(promocionProducto);
	        
	        redirectAttributes.addFlashAttribute("mensaje", "Relación promoción-producto creada exitosamente");
	        return "redirect:/promocionproducto/";
	    }
	    
	    @GetMapping("/editar/{id}")
	    public String mostrarFormularioEditar(@PathVariable int id, Model model) {
	        PromocionProducto promocionProducto = promocionProductoRepository.findById(id);
	        
	        cargarDatosFormulario(model);
	        model.addAttribute("promocionProducto", promocionProducto);
	        
	        return "/promocionproducto/formulario";
	    }
	    
	    @PostMapping("/actualizar/{id}")
	    public String actualizarPromocionProducto(@PathVariable int id, 
	                                            @Valid @ModelAttribute PromocionProducto promocionProducto,
	                                            BindingResult bindingResult, Model model,
	                                            RedirectAttributes redirectAttributes) {
	        
	        if (bindingResult.hasErrors()) {
	            cargarDatosFormulario(model);
	            return "/promocionproducto/formulario";
	        }
	        
	        // Validar que al menos uno de los campos esté lleno
	        if (promocionProducto.getIdProducto() == null && promocionProducto.getIdLineaProducto() == null) {
	            bindingResult.rejectValue("idProducto", "error.promocionProducto", 
	                    "Debe seleccionar al menos un producto o una línea de producto");
	            cargarDatosFormulario(model);
	            return "/promocionproducto/formulario";
	        }
	        
	        promocionProducto.setIdPromocionProducto(id);
	        promocionProductoRepository.update(promocionProducto);
	        
	        redirectAttributes.addFlashAttribute("mensaje", "Relación promoción-producto actualizada exitosamente");
	        return "redirect:/promocionproducto/";
	    }
	    
	    @GetMapping("/eliminar/{id}")
	    public String mostrarConfirmacionEliminar(@PathVariable int id, Model model) {
	        PromocionProducto promocionProducto = promocionProductoRepository.findById(id);
	        model.addAttribute("promocionProducto", promocionProducto);
	        return "/promocionproducto/confirmacion";
	    }
	    
	    @PostMapping("/eliminar/{id}")
	    public String eliminarPromocionProducto(@PathVariable int id, RedirectAttributes redirectAttributes) {
	        promocionProductoRepository.delete(id);
	        redirectAttributes.addFlashAttribute("mensaje", "Relación promoción-producto eliminada exitosamente");
	        return "redirect:/promocionproducto/";
	    }
	    
	    @GetMapping("/por-promocion/{idPromocion}")
	    public String listarPorPromocion(@PathVariable int idPromocion, Model model) {
	        List<PromocionProducto> relaciones = promocionProductoRepository.findByPromocionId(idPromocion);
	        Promocion promocion = promocionRepository.findById(idPromocion);
	        
	        model.addAttribute("promocionProductos", relaciones);
	        model.addAttribute("promocion", promocion);
	        return "/promocionproducto/lista-por-promocion";
	    }
	    
	    private void cargarDatosFormulario(Model model) {
	        List<Promocion> promociones = promocionRepository.findActive();
	        List<Producto> productos = productoRepository.findActive();
	        List<LineaProducto> lineasProducto = lineaProductoRepository.getLineasProducto();
	        
	        model.addAttribute("promociones", promociones);
	        model.addAttribute("productos", productos);
	        model.addAttribute("lineasProducto", lineasProducto);
	    }

}
