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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.puntoventa.InterFac.ILineasProducto;
import com.puntoventa.InterFac.IProductos;
import com.puntoventa.InterFac.IPromocion;
import com.puntoventa.InterFac.IpromocionProducto;
import com.puntoventa.model.LineaProducto;
import com.puntoventa.model.Producto;
import com.puntoventa.model.Promocion;
import com.puntoventa.model.PromocionDTO;
import com.puntoventa.model.PromocionProducto;
import com.puntoventa.model.TipoDescuento;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/promociones")
public class PromocionController {
	
	@Autowired
	private IPromocion promocionRepository;
	
	@Autowired
	private IpromocionProducto promocionProductoRepository;
	
	@Autowired
	private IProductos productoRepository;
	
	@Autowired
	private ILineasProducto lineaProductoRepository;
	
	
	 @GetMapping("/")
	    public String listarPromociones(Model model) {
	        model.addAttribute("promociones", promocionRepository.findAll());
	        return "/promocion/lista";
	    }

	    @GetMapping("/nueva")
	    public String mostrarFormularioNueva(Model model) {
	        PromocionDTO promocionDTO = new PromocionDTO();
	        promocionDTO.setActiva(true);
	        
	        model.addAttribute("promocionDTO", promocionDTO);
	        model.addAttribute("tiposDescuento", TipoDescuento.values());
	        return "/promocion/formulario";
	    }

	    @PostMapping("/guardar")
	    public String guardarPromocion(@Valid @ModelAttribute PromocionDTO promocionDTO, 
	                                 BindingResult bindingResult, Model model,
	                                 RedirectAttributes redirectAttributes) {
	        
	        if (bindingResult.hasErrors()) {
	            model.addAttribute("tiposDescuento", TipoDescuento.values());
	            return "/promocion/formulario";
	        }
	        
	        Promocion promocion = convertToEntity(promocionDTO);
	        promocionRepository.insert(promocion);
	        
	        redirectAttributes.addFlashAttribute("mensaje", "Promoción creada exitosamente");
	        return "redirect:/promociones/";
	    }

	    @GetMapping("/editar/{id}")
	    public String mostrarFormularioEditar(@PathVariable int id, Model model) {
	        Promocion promocion = promocionRepository.findById(id);
	        PromocionDTO promocionDTO = convertToDTO(promocion);
	        
	        model.addAttribute("promocionDTO", promocionDTO);
	        model.addAttribute("tiposDescuento", TipoDescuento.values());
	        return "/promocion/formulario";
	    }

	    @PostMapping("/actualizar/{id}")
	    public String actualizarPromocion(@PathVariable int id, 
	                                    @Valid @ModelAttribute PromocionDTO promocionDTO,
	                                    BindingResult bindingResult, Model model,
	                                    RedirectAttributes redirectAttributes) {
	        
	        if (bindingResult.hasErrors()) {
	            model.addAttribute("tiposDescuento", TipoDescuento.values());
	            return "/promocion/formulario";
	        }
	        
	        Promocion promocion = convertToEntity(promocionDTO);
	        promocion.setIdPromocion(id);
	        promocionRepository.update(promocion);
	        
	        redirectAttributes.addFlashAttribute("mensaje", "Promoción actualizada exitosamente");
	        return "redirect:/promociones/";
	    }

	    @GetMapping("/desactivar/{id}")
	    public String mostrarConfirmacionDesactivar(@PathVariable int id, Model model) {
	        Promocion promocion = promocionRepository.findById(id);
	        model.addAttribute("promocion", promocion);
	        return "/promocion/confirmacion";
	    }

	    @PostMapping("/desactivar/{id}")
	    public String desactivarPromocion(@PathVariable int id, RedirectAttributes redirectAttributes) {
	        promocionRepository.disable(id);
	        redirectAttributes.addFlashAttribute("mensaje", "Promoción desactivada exitosamente");
	        return "redirect:/promociones/";
	    }

	    @GetMapping("/productos/{id}")
	    public String gestionarProductosPromocion(@PathVariable int id, Model model) {
	        Promocion promocion = promocionRepository.findById(id);
	        List<Producto> productos = productoRepository.findActive();
	        List<LineaProducto> lineasProducto = lineaProductoRepository.getLineasProducto();
	        
	        model.addAttribute("promocion", promocion);
	        model.addAttribute("productos", productos);
	        model.addAttribute("lineasProducto", lineasProducto);
	        return "/promocion/productos";
	    }

	    @PostMapping("/productos/agregar")
	    public String agregarProductoPromocion(@RequestParam int idPromocion,
	                                         @RequestParam(required = false) Integer idProducto,
	                                         @RequestParam(required = false) Integer idLineaProducto,
	                                         RedirectAttributes redirectAttributes) {
	        
	        PromocionProducto promocionProducto = new PromocionProducto();
	        promocionProducto.setIdPromocion(idPromocion);
	        promocionProducto.setIdProducto(idProducto);
	        promocionProducto.setIdLineaProducto(idLineaProducto);
	        
	        promocionProductoRepository.insert(promocionProducto);
	        
	        redirectAttributes.addFlashAttribute("mensaje", "Producto/Línea agregado a la promoción");
	        return "redirect:/promociones/productos/" + idPromocion;
	    }

	    // Métodos auxiliares de conversión
	    private Promocion convertToEntity(PromocionDTO dto) {
	        Promocion promocion = new Promocion();
	        promocion.setNombre(dto.getNombre());
	        promocion.setTipoDescuento(dto.getTipoDescuento());
	        promocion.setValorDescuento(dto.getValorDescuento());
	        promocion.setFechaInicio(dto.getFechaInicio());
	        promocion.setFechaFin(dto.getFechaFin());
	        promocion.setMontoMinimo(dto.getMontoMinimo());
	        promocion.setActiva(dto.getActiva());
	        return promocion;
	    }
	    
	    private PromocionDTO convertToDTO(Promocion promocion) {
	        PromocionDTO dto = new PromocionDTO();
	        dto.setIdPromocion(promocion.getIdPromocion());
	        dto.setNombre(promocion.getNombre());
	        dto.setTipoDescuento(promocion.getTipoDescuento());
	        dto.setValorDescuento(promocion.getValorDescuento());
	        dto.setFechaInicio(promocion.getFechaInicio());
	        dto.setFechaFin(promocion.getFechaFin());
	        dto.setMontoMinimo(promocion.getMontoMinimo());
	        dto.setActiva(promocion.getActiva());
	        return dto;
	    }
	

}
