package com.puntoventa.PuntoDeVenta;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;

import com.puntoventa.InterFac.IClaveAlterna;
import com.puntoventa.InterFac.ICompras;
import com.puntoventa.InterFac.IDetalleCompra;
import com.puntoventa.InterFac.IDetalleVenta;
import com.puntoventa.InterFac.ILineasProducto;
import com.puntoventa.InterFac.IProductos;
import com.puntoventa.InterFac.IPromocion;
import com.puntoventa.InterFac.IProveedores;
import com.puntoventa.InterFac.IUsuarios;
import com.puntoventa.InterFac.IVenta;
import com.puntoventa.InterFac.IpromocionProducto;
import com.puntoventa.implementacion.ClaveAlternaImpl;
import com.puntoventa.implementacion.ComprasImplementacion;
import com.puntoventa.implementacion.DetalleComprasImple;
import com.puntoventa.implementacion.DetalleVentaImplentacion;
import com.puntoventa.implementacion.LineasProductoImplementacion;
import com.puntoventa.implementacion.ProductosImplementacion;
import com.puntoventa.implementacion.PromocionProductoImple;
import com.puntoventa.implementacion.PromocionesImplentacion;
import com.puntoventa.implementacion.ProveedoresImplementacion;
import com.puntoventa.implementacion.UsuariosImplementacioon;
import com.puntoventa.implementacion.VentaImplentacion;


@SpringBootApplication
@ComponentScan("com.puntoventa.Controller")
public class PuntoDeVentaApplication {

	public static void main(String[] args) {
		SpringApplication.run(PuntoDeVentaApplication.class, args);
	}
	
	 @Bean
	    public IUsuarios usuariosRepository() {
	        return new UsuariosImplementacioon();
	    }
	 
	 @Bean
	 public IProductos productosRepository() {
		 return new ProductosImplementacion(); 
	 }
	 
	 @Bean
	 public IProveedores provedoresRepository() {
		 return new ProveedoresImplementacion();
	 }
	 
	 @Bean
	 public ICompras comprasRepository() {
		 return new ComprasImplementacion();
	 }
	 @Bean
	 public ILineasProducto lineasRepostory() {
		 return new LineasProductoImplementacion();
	 }
	 @Bean
	 public IClaveAlterna claveAlternaRepository() {
		 return new ClaveAlternaImpl();
	 }
	 
	 @Bean
	 public IPromocion promocionRepository() {
		 return new PromocionesImplentacion();
	 }
	 
	 @Bean
	 public IpromocionProducto promocionProductoRepository() {
		 return new PromocionProductoImple();
	 }
	 
	 @Bean
	 public IDetalleCompra detalleCompraRepository() {
		 return new DetalleComprasImple();
	 }
	 
	 @Bean 
	 public IVenta ventaRepository() {
		 return new VentaImplentacion();
		 
	 }
	 
	 @Bean
	 public IDetalleVenta detalleventaRepository() {
		 return new DetalleVentaImplentacion();
	 }
	 
	 

}
