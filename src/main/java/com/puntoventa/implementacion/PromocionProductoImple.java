package com.puntoventa.implementacion;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;

import com.puntoventa.InterFac.IpromocionProducto;
import com.puntoventa.model.PromocionProducto;
import org.springframework.jdbc.core.RowMapper;
public class PromocionProductoImple implements IpromocionProducto {
	
	@Autowired
	private JdbcTemplate jdbcTemplate;
	
	
	private static final class PromocionProductoMapper implements RowMapper<PromocionProducto> {

		@Override
		public PromocionProducto mapRow(ResultSet rs, int rowNum) throws SQLException {
			// TODO Auto-generated method stub
			  PromocionProducto pp = new PromocionProducto();
			  try {
	            pp.setIdPromocionProducto(rs.getInt("ID_PromocionProducto"));
	            pp.setIdPromocion(rs.getInt("ID_Promocion"));
	            pp.setIdProducto(rs.getObject("ID_Producto", Integer.class));
	            pp.setIdLineaProducto(rs.getObject("ID_LineaProducto", Integer.class));
	            
	            // Campos adicionales de joins
	            if (hasColumn(rs, "NombrePromocion")) {
	                pp.setNombrePromocion(rs.getString("NombrePromocion"));
	            }
	            if (hasColumn(rs, "NombreProducto")) {
	                pp.setNombreProducto(rs.getString("NombreProducto"));
	            }
	            if (hasColumn(rs, "NombreLinea")) {
	                pp.setNombreLineaProducto(rs.getString("NombreLinea"));
	            }
			  }catch (Exception e) {
				// TODO: handle exception
			}
	            return pp;
		}
		
	}
	
	private static boolean hasColumn(ResultSet rs, String columnName) {
        try {
            rs.findColumn(columnName);
            return true;
        } catch (SQLException e) {
            return false;
        }
    }


	@Override
	public List<PromocionProducto> findAll() {
		 String sql = "SELECT pp.*, p.Nombre as NombrePromocion, " +
                 "prod.Descripcion as NombreProducto, lp.Nombre as NombreLinea " +
                 "FROM PromocionProducto pp " +
                 "INNER JOIN Promocion p ON pp.ID_Promocion = p.ID_Promocion " +
                 "LEFT JOIN Producto prod ON pp.ID_Producto = prod.ID_Producto " +
                 "LEFT JOIN LineaProducto lp ON pp.ID_LineaProducto = lp.ID_LineaProducto " +
                 "ORDER BY p.Nombre";
     return jdbcTemplate.query(sql, new PromocionProductoMapper());
	}

	@Override
	public PromocionProducto findById(int id) {
		 String sql = "SELECT pp.*, p.Nombre as NombrePromocion, " +
                 "prod.Nombre as NombreProducto, lp.Nombre as NombreLinea " +
                 "FROM PromocionProducto pp " +
                 "INNER JOIN Promocion p ON pp.ID_Promocion = p.ID_Promocion " +
                 "LEFT JOIN Producto prod ON pp.ID_Producto = prod.ID_Producto " +
                 "LEFT JOIN LineaProducto lp ON pp.ID_LineaProducto = lp.ID_LineaProducto " +
                 "WHERE pp.ID_PromocionProducto = ?";
     return jdbcTemplate.queryForObject(sql, new PromocionProductoMapper(), id);
	}

	@Override
	public List<PromocionProducto> findByPromocionId(int idPromocion) {
		 String sql = "SELECT pp.*, p.Nombre as NombrePromocion, " +
                 "prod.Nombre as NombreProducto, lp.Nombre as NombreLinea " +
                 "FROM PromocionProducto pp " +
                 "INNER JOIN Promocion p ON pp.ID_Promocion = p.ID_Promocion " +
                 "LEFT JOIN Producto prod ON pp.ID_Producto = prod.ID_Producto " +
                 "LEFT JOIN LineaProducto lp ON pp.ID_LineaProducto = lp.ID_LineaProducto " +
                 "WHERE pp.ID_Promocion = ? " +
                 "ORDER BY COALESCE(prod.Nombre, lp.Nombre)";
     return jdbcTemplate.query(sql, new PromocionProductoMapper(), idPromocion);
	}

	@Override
	public int insert(PromocionProducto promocionProducto) {
		 String sql = "INSERT INTO PromocionProducto (ID_Promocion, ID_Producto, ID_LineaProducto) " +
                 "VALUES (?, ?, ?)";
     return jdbcTemplate.update(sql,
             promocionProducto.getIdPromocion(),
             promocionProducto.getIdProducto(),
             promocionProducto.getIdLineaProducto());
	}

	@Override
	public int update(PromocionProducto promocionProducto) {
		 String sql = "UPDATE PromocionProducto SET ID_Promocion = ?, ID_Producto = ?, ID_LineaProducto = ? " +
                 "WHERE ID_PromocionProducto = ?";
     return jdbcTemplate.update(sql,
             promocionProducto.getIdPromocion(),
             promocionProducto.getIdProducto(),
             promocionProducto.getIdLineaProducto(),
             promocionProducto.getIdPromocionProducto());
	}

	@Override
	public int delete(int id) {
		String sql = "DELETE FROM PromocionProducto WHERE ID_PromocionProducto = ?";
        return jdbcTemplate.update(sql, id);
	}

	@Override
	public boolean existsRelation(int idPromocion, Integer idProducto, Integer idLineaProducto) {
		// TODO Auto-generated method stub

        String sql = "SELECT COUNT(*) FROM PromocionProducto " +
                    "WHERE ID_Promocion = ? AND " +
                    "(ID_Producto = ? OR ID_LineaProducto = ?)";
        Integer count = jdbcTemplate.queryForObject(sql, Integer.class, 
                idPromocion, idProducto, idLineaProducto);
        return count != null && count > 0;
	}
	
	
	
	
	

//	@Override
//	public int insert(PromocionProducto promocionProducto) {
//		String sql = "INSERT INTO PromocionProducto (ID_Promocion, ID_Producto, ID_LineaProducto) " +
//                "VALUES (?, ?, ?)";
//   return jdbcTemplate.update(sql,
//           promocionProducto.getIdPromocion(),
//           promocionProducto.getIdProducto(),
//           promocionProducto.getIdLineaProducto());
//	}
//
//	@Override
//	public int deleteByPromocion(int idPromocion) {
//		 String sql = "DELETE FROM PromocionProducto WHERE ID_Promocion = ?";
//	        return jdbcTemplate.update(sql, idPromocion);
//	}

}
