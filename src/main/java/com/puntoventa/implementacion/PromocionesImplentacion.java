package com.puntoventa.implementacion;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;

import com.puntoventa.InterFac.IPromocion;
import com.puntoventa.model.Promocion;
import com.puntoventa.model.TipoDescuento;

public class PromocionesImplentacion implements IPromocion {
	
	@Autowired
    private JdbcTemplate jdbcTemplate;
	
	 private static final class PromocionMapper implements RowMapper<Promocion> {

		@Override
		public Promocion mapRow(ResultSet rs, int rowNum) throws SQLException {
			 Promocion promocion = new Promocion();
	            promocion.setIdPromocion(rs.getInt("ID_Promocion"));
	            promocion.setNombre(rs.getString("Nombre"));
	            promocion.setTipoDescuento(TipoDescuento.valueOf(rs.getString("TipoDescuento")));
	            promocion.setValorDescuento(rs.getBigDecimal("ValorDescuento"));
	            promocion.setFechaInicio(rs.getDate("FechaInicio").toLocalDate());
	            promocion.setFechaFin(rs.getDate("FechaFin").toLocalDate());
	            promocion.setMontoMinimo(rs.getBigDecimal("MontoMinimo"));
	            promocion.setActiva(rs.getBoolean("Activo"));
	            return promocion;
		}
		 
	 }
	

	@Override
	public List<Promocion> findAll() {
		String sql = "SELECT * FROM Promocion ORDER BY FechaInicio DESC";
        return jdbcTemplate.query(sql, new PromocionMapper());
	}

	@Override
	public Promocion findById(int id) {
		  String sql = "SELECT * FROM Promocion WHERE ID_Promocion = ?";
	        return jdbcTemplate.queryForObject(sql, new PromocionMapper(), id);
	}

	@Override
	public int insert(Promocion promocion) {
		String sql = "INSERT INTO Promocion (Nombre, TipoDescuento, ValorDescuento, FechaInicio, FechaFin, MontoMinimo, Activo) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?)";
   return jdbcTemplate.update(sql,
           promocion.getNombre(),
           promocion.getTipoDescuento().name(),
           promocion.getValorDescuento(),
           promocion.getFechaInicio(),
           promocion.getFechaFin(),
           promocion.getMontoMinimo(),
           promocion.getActiva());
	}

	@Override
	public int update(Promocion promocion) {
		String sql = "UPDATE Promocion SET Nombre = ?, TipoDescuento = ?, ValorDescuento = ?, " +
                "FechaInicio = ?, FechaFin = ?, MontoMinimo = ?, Activo = ? " +
                "WHERE ID_Promocion = ?";
   return jdbcTemplate.update(sql,
           promocion.getNombre(),
           promocion.getTipoDescuento().name(),
           promocion.getValorDescuento(),
           promocion.getFechaInicio(),
           promocion.getFechaFin(),
           promocion.getMontoMinimo(),
           promocion.getActiva(),
           promocion.getIdPromocion());
	}

	@Override
	public int disable(int id) {
		String sql = "UPDATE Promocion SET Activo = 0 WHERE ID_Promocion = ?";
        return jdbcTemplate.update(sql, id);
	}

	@Override
	public List<Promocion> findActive() {
		 String sql = "select * from promocion where activo = 1 order by FechaInicio asc";
    return jdbcTemplate.query(sql, new PromocionMapper());

	}

}
