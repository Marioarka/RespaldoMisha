package com.puntoventa.InterFac;

import java.util.List;

import com.puntoventa.model.ClaveAlterna;

public interface IClaveAlterna {
	
	  public List<ClaveAlterna> findByProductoId(int idProducto);
	  public ClaveAlterna findById(int id);
	  public int insert(ClaveAlterna claveAlterna);
	  public int update(ClaveAlterna claveAlterna);
	  public int delete(int id);
	  public boolean existsByCodigoAlterno(String codigoAlterno, Integer excludeId);
	  public boolean existsById(int id);
	  
}
