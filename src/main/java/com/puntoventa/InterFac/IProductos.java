package com.puntoventa.InterFac;

import java.math.BigDecimal;
import java.util.List;

import com.puntoventa.model.LineaProducto;
import com.puntoventa.model.Producto;

public interface IProductos {
	
	 public List<Producto> findAllWithLinea();
	 public Producto findByIdWithLinea(int id);
	 public int insert(Producto producto);
	 public int update(Producto producto);
	 public int disable(int id);
	 public boolean existsById(int id);
	 public List<Producto> findActive();
	 public List<Producto> findWithLowStock();
	 public boolean existsByCodigoBarras(String codigoBarras, Integer excludeId);
	 public boolean productoExistsAndActive(Integer idProducto);
	 public void actualizarStock(Integer idProducto, BigDecimal cantidad, BigDecimal costoUnitario); 
	 Producto findById(Integer idProducto);
	 List<Producto> buscarPorTermino(String termino);
}
