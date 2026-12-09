package br.com.fabrica.dao;
import br.com.fabrica.config.Conexao;
import br.com.fabrica.model.MateriaPrima;
import java.sql.*;
import java.util.*;

/** CRUD: inserir, listar, atualizar e excluir matéria-prima. */
public class MateriaPrimaDAO {
    public void inserir(MateriaPrima m) throws SQLException {
        String sql="INSERT INTO materia_prima(nome,quantidade_estoque_kg) VALUES(?,?)";
        try(Connection c=Conexao.conectar(); PreparedStatement p=c.prepareStatement(sql)){
            p.setString(1,m.getNome()); p.setBigDecimal(2,m.getQuantidadeEstoqueKg()); p.executeUpdate();
        }
    }
    public List<MateriaPrima> listar() throws SQLException {
        List<MateriaPrima> lista=new ArrayList<>();
        try(Connection c=Conexao.conectar(); PreparedStatement p=c.prepareStatement("SELECT * FROM materia_prima ORDER BY nome"); ResultSet r=p.executeQuery()){
            while(r.next()) lista.add(new MateriaPrima(r.getInt("id_materia"),r.getString("nome"),r.getBigDecimal("quantidade_estoque_kg")));
        } return lista;
    }
    public boolean atualizar(MateriaPrima m) throws SQLException {
        String sql="UPDATE materia_prima SET nome=?, quantidade_estoque_kg=? WHERE id_materia=?";
        try(Connection c=Conexao.conectar(); PreparedStatement p=c.prepareStatement(sql)){
            p.setString(1,m.getNome()); p.setBigDecimal(2,m.getQuantidadeEstoqueKg()); p.setInt(3,m.getIdMateria()); return p.executeUpdate()>0;
        }
    }
    public boolean excluir(int id) throws SQLException {
        try(Connection c=Conexao.conectar(); PreparedStatement p=c.prepareStatement("DELETE FROM materia_prima WHERE id_materia=?")){
            p.setInt(1,id); return p.executeUpdate()>0;
        }
    }
}
