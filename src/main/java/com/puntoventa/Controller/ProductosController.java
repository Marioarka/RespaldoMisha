package com.puntoventa.Controller;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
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
import com.puntoventa.model.LineaProducto;
import com.puntoventa.model.Producto;
import com.puntoventa.model.ProductoDTO;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/productos")
public class ProductosController {
	
	@Autowired
	private IProductos productoRepository;
	@Autowired
	private ILineasProducto lineaProductoRepository;
	
	   @GetMapping("/")
	    public String listarProductos(Model model) {
	        model.addAttribute("productos", productoRepository.findAllWithLinea());
	        return "/productos/lista";
	    }
	   
	// Mostrar formulario para nuevo producto
	    @GetMapping("/nuevo")
	    public String mostrarFormularioNuevo(Model model) {
	        ProductoDTO productoDTO = new ProductoDTO();
	        productoDTO.setActivo(true);
	        productoDTO.setStockActual(BigDecimal.ZERO);
	        productoDTO.setStockMinimo(BigDecimal.ZERO);
	        
	        model.addAttribute("productoDTO", productoDTO);
	        model.addAttribute("modo", "nuevo");
	        model.addAttribute("lineasProducto", getLineasProductoActivas());
	        return "/productos/formulario";
	    }

	    // Guardar nuevo producto
	    @PostMapping("/guardar")
	    public String guardarProducto(@Valid @ModelAttribute ProductoDTO productoDTO, 
	                                BindingResult bindingResult, Model model,
	                                RedirectAttributes redirectAttributes) {
	        
	        // Validar código de barras único
	        if (productoRepository.existsByCodigoBarras(productoDTO.getCodigoBarras(), null)) {
	            bindingResult.rejectValue("codigoBarras", "error.codigoBarras", "El código de barras ya existe");
	        }
	        
	        if (bindingResult.hasErrors()) {
	            model.addAttribute("modo", "nuevo");
	            model.addAttribute("lineasProducto", getLineasProductoActivas());
	            return "/productos/formulario";
	        }
	        
	        Producto producto = convertToEntity(productoDTO);
	        productoRepository.insert(producto);
	        
	        redirectAttributes.addFlashAttribute("mensaje", "Producto creado exitosamente");
	        return "redirect:/productos/";
	    }

	    // Mostrar formulario para editar
	    @GetMapping("/editar/{id}")
	    public String mostrarFormularioEditar(@PathVariable int id, Model model) {
	        Producto producto = productoRepository.findByIdWithLinea(id);
	        ProductoDTO productoDTO = convertToDTO(producto);
	        
	        model.addAttribute("productoDTO", productoDTO);
	        model.addAttribute("modo", "editar");
	        model.addAttribute("lineasProducto", getLineasProductoActivas());
	        return "/productos/formulario";
	    }

	    // Actualizar producto existente
	    @PostMapping("/actualizar/{id}")
	    public String actualizarProducto(@PathVariable int id, 
	                                   @Valid @ModelAttribute ProductoDTO productoDTO,
	                                   BindingResult bindingResult, Model model,
	                                   RedirectAttributes redirectAttributes) {
	        
	        // Validar código de barras único (excluyendo el producto actual)
	        if (productoRepository.existsByCodigoBarras(productoDTO.getCodigoBarras(), id)) {
	            bindingResult.rejectValue("codigoBarras", "error.codigoBarras", "El código de barras ya existe");
	        }
	        
	        if (bindingResult.hasErrors()) {
	            model.addAttribute("modo", "editar");
	            model.addAttribute("lineasProducto", getLineasProductoActivas());
	            return "/productos/formulario";
	        }
	        
	        Producto producto = convertToEntity(productoDTO);
	        producto.setIdProducto(id);
	        productoRepository.update(producto);
	        
	        redirectAttributes.addFlashAttribute("mensaje", "Producto actualizado exitosamente");
	        return "redirect:/productos/";
	    }

	    // Mostrar confirmación para desactivar
	    @GetMapping("/desactivar/{id}")
	    public String mostrarConfirmacionDesactivar(@PathVariable int id, Model model) {
	        Producto producto = productoRepository.findByIdWithLinea(id);
	        model.addAttribute("producto", producto);
	        return "/productos/confirmacion";
	    }

	    // Desactivar producto (borrado lógico)
	    @PostMapping("/desactivar/{id}")
	    public String desactivarProducto(@PathVariable int id, RedirectAttributes redirectAttributes) {
	        if (productoRepository.existsById(id)) {
	            productoRepository.disable(id);
	            redirectAttributes.addFlashAttribute("mensaje", "Producto desactivado exitosamente");
	        } else {
	            redirectAttributes.addFlashAttribute("error", "No se encontró el producto");
	        }
	        return "redirect:/productos/";
	    }
	    
	    @GetMapping("/stock-bajo")
	    public String productosStockBajo(Model model) {
	        model.addAttribute("productos", productoRepository.findWithLowStock());
	        return "/productos/lista";
	    }

	    private List<LineaProducto> getLineasProductoActivas() {
	        return lineaProductoRepository.getLineasProducto();
	    }
	    
	    private Producto convertToEntity(ProductoDTO dto) {
	        Producto producto = new Producto();
	        producto.setCodigoBarras(dto.getCodigoBarras());
	        producto.setDescripcion(dto.getDescripcion());
	        producto.setIdLineaProducto(dto.getIdLineaProducto());
	        producto.setUnidadMedida(dto.getUnidadMedida());
	        producto.setPrecioCompra(dto.getPrecioCompra());
	        producto.setPrecioVenta(dto.getPrecioVenta());
	        producto.setStockActual(dto.getStockActual());
	        producto.setStockMinimo(dto.getStockMinimo());
	        producto.setUbicacion(dto.getUbicacion());
	        producto.setActivo(dto.getActivo());
	        return producto;
	    }
	    
	    private ProductoDTO convertToDTO(Producto producto) {
	        ProductoDTO dto = new ProductoDTO();
	        dto.setIdProducto(producto.getIdProducto());
	        dto.setCodigoBarras(producto.getCodigoBarras());
	        dto.setDescripcion(producto.getDescripcion());
	        dto.setIdLineaProducto(producto.getIdLineaProducto());
	        dto.setUnidadMedida(producto.getUnidadMedida());
	        dto.setPrecioCompra(producto.getPrecioCompra());
	        dto.setPrecioVenta(producto.getPrecioVenta());
	        dto.setStockActual(producto.getStockActual());
	        dto.setStockMinimo(producto.getStockMinimo());
	        dto.setUbicacion(producto.getUbicacion());
	        dto.setActivo(producto.getActivo());
	        return dto;
	    }
	    
	    
	    @GetMapping("/claves/{id}")
	    public String mostrarClavesAlternas(@PathVariable int id, Model model, 
	                                      RedirectAttributes redirectAttributes) {
	        try {
	            Producto producto = productoRepository.findByIdWithLinea(id);
	            model.addAttribute("producto", producto);
	            return "redirect:/claves-alternas/producto/" + id;
	        } catch (Exception e) {
	            redirectAttributes.addFlashAttribute("error", "Error al cargar las claves alternas");
	            return "redirect:/productos/";
	        }
	
	
	    }

	
	
	   
	
}
