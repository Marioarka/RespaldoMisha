package com.puntoventa.Controller;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.puntoventa.InterFac.IDetalleVenta;
import com.puntoventa.InterFac.IProductos;
import com.puntoventa.InterFac.IPromocion;
import com.puntoventa.InterFac.IVenta;
import com.puntoventa.dtos.VentaDTO;
import com.puntoventa.model.DetalleVenta;
import com.puntoventa.model.Producto;
import com.puntoventa.model.Promocion;
import com.puntoventa.model.ResultadoVenta;
import com.puntoventa.model.Venta;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/ventas")
public class VentasController {
	
	 
    @Autowired
    private IVenta ventaRepository;
    
    @Autowired
    private IDetalleVenta detalleVentaRepository;
    
    @Autowired
    private IProductos productoRepository;
    
    @Autowired
    private IPromocion promocionRepository;
	
    @GetMapping("/")
    public String listarVentas(Model model) {
        model.addAttribute("ventas", ventaRepository.findAll());
        return "/ventas/lista";
    }
    
    @GetMapping("/nueva")
    public String mostrarNuevaVenta(Model model) {
        VentaDTO ventaDTO = new VentaDTO();
        model.addAttribute("ventaDTO", ventaDTO);
        return "/ventas/nueva";
    }
    
    @PostMapping("/buscar-producto")
    public String buscarProducto(@ModelAttribute VentaDTO ventaDTO, 
                                Model model,
                                RedirectAttributes redirectAttributes) {
        
        if (ventaDTO.getCriterioBusqueda() != null && !ventaDTO.getCriterioBusqueda().trim().isEmpty()) {
            List<Producto> productos = productoRepository.buscarPorTermino(
                ventaDTO.getCriterioBusqueda().trim());
            
            if (productos.isEmpty()) {
                redirectAttributes.addFlashAttribute("error", "No se encontraron productos con el criterio: " + 
                    ventaDTO.getCriterioBusqueda());
            } else if (productos.size() == 1) {
                // Agregar automáticamente si solo hay un resultado
                Producto producto = productos.get(0);
                agregarProductoAVenta(ventaDTO, producto, BigDecimal.ONE);
            } else {
                model.addAttribute("productosEncontrados", productos);
            }
        }
        
        model.addAttribute("ventaDTO", ventaDTO);
        return "/ventas/nueva";
    }
    
    @PostMapping("/agregar-producto")
    public String agregarProducto(@ModelAttribute VentaDTO ventaDTO,
                                 @RequestParam int idProducto,
                                 @RequestParam BigDecimal cantidad,
                                 Model model) {
        
        Producto producto = productoRepository.findById(idProducto);
        if (producto != null) {
            agregarProductoAVenta(ventaDTO, producto, cantidad);
           
        }
        
        model.addAttribute("ventaDTO", ventaDTO);
        return "/ventas/nueva";
    }
    
    @PostMapping("/aplicar-descuento-global")
    public String aplicarDescuentoGlobal(@ModelAttribute VentaDTO ventaDTO,
                                        @RequestParam BigDecimal descuentoGlobal,
                                        Model model) {
        
        ventaDTO.setDescuentoGlobal(descuentoGlobal);
        recalcularTotales(ventaDTO);
        
        model.addAttribute("ventaDTO", ventaDTO);
        return "/ventas/nueva";
    }
    
    @PostMapping("/eliminar-producto")
    public String eliminarProducto(@ModelAttribute VentaDTO ventaDTO,
                                  @RequestParam int index,
                                  Model model) {
        
        if (index >= 0 && index < ventaDTO.getDetalles().size()) {
            ventaDTO.getDetalles().remove(index);
            recalcularTotales(ventaDTO);
        }
        
        model.addAttribute("ventaDTO", ventaDTO);
        return "/ventas/nueva";
    }
    
    @PostMapping("/finalizar-venta")
    public String finalizarVenta(@ModelAttribute VentaDTO ventaDTO,
                                @RequestParam(required = false) Integer idUsuario,
                                RedirectAttributes redirectAttributes,
                                HttpSession session) {
        
        if (ventaDTO.getDetalles().isEmpty()) {
            redirectAttributes.addFlashAttribute("error", "No puede finalizar una venta sin productos");
            return "redirect:/ventas/nueva";
        }
        
        try {
            // Si no se proporciona idUsuario, intentar obtenerlo de la sesión
            if (idUsuario == null && session.getAttribute("usuarioId") != null) {
                idUsuario = (Integer) session.getAttribute("usuarioId");
            }
            
            // Registrar venta usando el SP con tipo de tabla
            ResultadoVenta resultado = ventaRepository.registrarVentaConDetalles(
                ventaDTO.getDetalles(),     // Lista de detalles
                ventaDTO.getDescuentoGlobal(), // Descuento global
                idUsuario                   // ID de usuario (opcional)
            );
            
            if (resultado.isError()) {
                redirectAttributes.addFlashAttribute("error", resultado.getMensaje());
                return "redirect:/ventas/nueva/";
            }
            
            redirectAttributes.addFlashAttribute("mensaje", resultado.getMensaje());
            redirectAttributes.addAttribute("id", resultado.getIdVenta());
            return "redirect:/ventas/ticket/{id}";
            
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error al procesar la venta: " + e.getMessage());
            return "redirect:/ventas/nueva/";
        }
    }
    
    @GetMapping("/ticket/{id}")
    public String mostrarTicket(@PathVariable int id, Model model) {
        Venta venta = ventaRepository.findById(id);
        List<DetalleVenta> detalles = detalleVentaRepository.findByVentaId(id);
        
        model.addAttribute("venta", venta);
        model.addAttribute("detalles", detalles);
        return "/ventas/ticket";
    }
    
    @GetMapping("/detalle/{id}")
    public String mostrarDetalleVenta(@PathVariable int id, Model model) {
        Venta venta = ventaRepository.findById(id);
        List<DetalleVenta> detalles = detalleVentaRepository.findByVentaId(id);
        
        model.addAttribute("venta", venta);
        model.addAttribute("detalles", detalles);
        return "/ventas/detalle";
    }
    
    // Métodos auxiliares
    private void agregarProductoAVenta(VentaDTO ventaDTO, Producto producto, BigDecimal cantidad) {
        DetalleVenta detalle = new DetalleVenta();
        detalle.setIdProducto(producto.getIdProducto());
        detalle.setNombreProducto(producto.getDescripcion());
        detalle.setCodigoBarras(producto.getCodigoBarras());
        detalle.setCantidad(cantidad);
        detalle.setPrecioUnitario(producto.getPrecioVenta());
        detalle.setDescuento(BigDecimal.ZERO);
        
        // Calcular subtotal
        BigDecimal subtotal = producto.getPrecioVenta().multiply(cantidad);
        detalle.setSubtotal(subtotal);
        
        // Calcular IVA (suponiendo 16%)
        BigDecimal iva = subtotal.multiply(new BigDecimal("0.16"));
        detalle.setIva(iva);
        
        // Calcular total
        detalle.setTotal(subtotal.add(iva));
        
        ventaDTO.getDetalles().add(detalle);
        recalcularTotales(ventaDTO);
    }
    
    private void recalcularTotales(VentaDTO ventaDTO) {
        BigDecimal subtotal = BigDecimal.ZERO;
        BigDecimal iva = BigDecimal.ZERO;
        
        for (DetalleVenta detalle : ventaDTO.getDetalles()) {
            subtotal = subtotal.add(detalle.getSubtotal());
            iva = iva.add(detalle.getIva());
        }
        
        BigDecimal total = subtotal.add(iva).subtract(ventaDTO.getDescuentoGlobal());
        
        ventaDTO.setSubtotal(subtotal);
        ventaDTO.setIva(iva);
        ventaDTO.setTotal(total.max(BigDecimal.ZERO)); // No permitir total negativo
    }
  
    
    

}
