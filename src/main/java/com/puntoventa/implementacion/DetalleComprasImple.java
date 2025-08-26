package com.puntoventa.implementacion;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;

import com.puntoventa.InterFac.IDetalleCompra;
import com.puntoventa.model.Compra;
import com.puntoventa.model.DetalleCompra;

public class DetalleComprasImple implements IDetalleCompra{
	
	@Autowired
    private JdbcTemplate jdbcTemplate;

	@Override
	public int insert(Compra detalle) {
		return 0;
	}

}
