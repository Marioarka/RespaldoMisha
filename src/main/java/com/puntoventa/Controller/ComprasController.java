package com.puntoventa.Controller;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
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
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.puntoventa.InterFac.ICompras;
import com.puntoventa.InterFac.IDetalleCompra;
import com.puntoventa.InterFac.IProductos;
import com.puntoventa.InterFac.IProveedores;
import com.puntoventa.dtos.CompraForm;
import com.puntoventa.dtos.DetalleCompraDTO;
import com.puntoventa.model.Compra;

import com.puntoventa.model.DetalleCompra;
import com.puntoventa.model.Producto;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/compras")
public class ComprasController {
	
	@Autowired
	private ICompras compraRepository;
	
	@Autowired
	private IDetalleCompra detalleCompraRepository;
	
	@Autowired
	private IProveedores proveedorRepository;
	
	@Autowired
	private IProductos productoRepository;
	
	
	 @GetMapping("/")
	    public String listarCompras(Model model) {
	        model.addAttribute("compras", compraRepository.findAll());
	        return "/compras/lista";
	    }
	    
	    @GetMapping("/nueva")
	    public String mostrarFormularioNueva(Model model) {
	        Compra compraDTO = new Compra();
	        model.addAttribute("compraForm", new CompraForm());
	        model.addAttribute("detalle", new DetalleCompraDTO());
	       
	        model.addAttribute("compra", compraDTO);
	        model.addAttribute("proveedores", proveedorRepository.findActive());
	        model.addAttribute("productos", productoRepository.findActive());
	        return "/compras/formulario";
	    }
	    
	  

	    @PostMapping("/guardar")
	    public String guardarCompra(
	        @ModelAttribute("compraForm") CompraForm compraForm,
	        BindingResult result,
	        RedirectAttributes redirectAttributes) {
	        
	        if (result.hasErrors()) {
	            return "/compras/lista";
	        }
	        
	        try {
	            Long idCompra = compraRepository.registrarCompra(
	                compraForm.getNumeroFactura(),
	                compraForm.getIdProveedor(),
	                compraForm.getDetalles());
	            
	            redirectAttributes.addFlashAttribute("success", "Compra registrada con ID: " + idCompra);
	            return "redirect:/compras/nueva/";
	        } catch (Exception e) {
	            redirectAttributes.addFlashAttribute("error", "Error al registrar compra: " + e.getMessage());
	            return "/compras/lista";
	        }
	    }
	        
	        
	    @GetMapping("/detalle/{id}")
	    public String verDetalleCompra(@PathVariable int id, Model model) {
	        Compra compra = compraRepository.findById(id);
	        // Aquí deberías cargar los detalles de la compra
	        // compra.setDetalles(detalleCompraRepository.findByIdCompra(id));
	        
	        model.addAttribute("compra", compra);
	        return "/compra/detalle";
	    }
	    
	    @GetMapping("/eliminar/{id}")
	    public String mostrarConfirmacionEliminar(@PathVariable int id, Model model) {
	        Compra compra = compraRepository.findById(id);
	        model.addAttribute("compra", compra);
	        return "/compra/confirmacion";
	    }
	    
	    @PostMapping("/eliminar/{id}")
	    public String eliminarCompra(@PathVariable int id, RedirectAttributes redirectAttributes) {
	        // Primero deberías revertir el stock de los productos
	        // Luego eliminar los detalles
	        // Finalmente eliminar la compra
	        
	        redirectAttributes.addFlashAttribute("mensaje", "Compra eliminada exitosamente");
	        return "redirect:/compras/";
	    }
	    
	    @GetMapping("/buscar-productos")
	    @ResponseBody
	    public List<Producto> buscarProductos(@RequestParam String q) {
	        return productoRepository.buscarPorTermino(q);
	    }
	    
	 
	   
	    
	   
	    
	   
	
	

	
	
	

}
