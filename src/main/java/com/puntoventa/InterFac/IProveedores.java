package com.puntoventa.InterFac;

import java.util.List;

import com.puntoventa.model.Proveedor;

public interface IProveedores {
	
	  public List<Proveedor> findAll();
	  public Proveedor findById(int id);
	  public int insert(Proveedor proveedor);
	  public int update(Proveedor proveedor);
	  public int disable(int id);
	  public boolean existsById(int id);
	  public List<Proveedor> findActive();
	  public boolean proveedorExistsAndActive(Integer idProveedor);

}
