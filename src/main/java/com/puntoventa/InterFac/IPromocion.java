package com.puntoventa.InterFac;

import java.util.List;

import com.puntoventa.model.Promocion;

public interface IPromocion {
	
	
	 public List<Promocion> findAll();
	 public Promocion findById(int id);
	 public int insert(Promocion promocion);
	 public int update(Promocion promocion);
	 public int disable(int id);
	 public List<Promocion> findActive();

}
