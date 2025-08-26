package com.puntoventa.InterFac;

import java.util.List;

import com.puntoventa.model.LineaProducto;

public interface ILineasProducto {
	 public List<LineaProducto> getLineasProducto();
	 public List<LineaProducto> findActive();
	 public List<LineaProducto> findAllLineaProducto();
	 LineaProducto findByIdLineaProducto(Integer id);
	 public int saveLineaProducto(LineaProducto linea) ;
	 public int deleteByIdLineaProducto(Integer id);

}
