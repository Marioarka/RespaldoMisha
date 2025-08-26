package com.puntoventa.InterFac;

import java.util.List;

import com.puntoventa.model.PromocionProducto;

public interface IpromocionProducto {
	
	 List<PromocionProducto> findAll();
	    PromocionProducto findById(int id);
	    List<PromocionProducto> findByPromocionId(int idPromocion);
	    int insert(PromocionProducto promocionProducto);
	    int update(PromocionProducto promocionProducto);
	    int delete(int id);
	    boolean existsRelation(int idPromocion, Integer idProducto, Integer idLineaProducto);
	

}
