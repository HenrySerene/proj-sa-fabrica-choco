package br.com.fabrica.dao;
import br.com.fabrica.config.Conexao;
import br.com.fabrica.model.Receita;
import java.sql.*;
import java.util.*;

/** CRUD de receitas com validação da porcentagem de cacau. */
public class ReceitaDAO {
    private void validar(Receita r){
        if(r.getNomeChocolate()==null || r.getNomeChocolate().isBlank()) throw new IllegalArgumentException("Informe o nome.");
        if(!r.percentualValido()) throw new IllegalArgumentException("Cacau deve estar entre 0 e 100%.");
    }
    public void inserir(Receita r) throws SQLException {
        validar(r);
        try(Connection c=Conexao.conectar(); PreparedStatement p=c.prepareStatement("INSERT INTO receita(nome_chocolate,porcentagem_cacau) VALUES(?,?)")){
            p.setString(1,r.getNomeChocolate()); p.setBigDecimal(2,r.getPorcentagemCacau()); p.executeUpdate();
        }
    }
    public List<Receita> listar() throws SQLException {
        List<Receita> lista=new ArrayList<>();
        try(Connection c=Conexao.conectar(); PreparedStatement p=c.prepareStatement("SELECT * FROM receita ORDER BY nome_chocolate"); ResultSet r=p.executeQuery()){
            while(r.next()) lista.add(new Receita(r.getInt("id_receita"),r.getString("nome_chocolate"),r.getBigDecimal("porcentagem_cacau")));
        } return lista;
    }
    public boolean atualizar(Receita r) throws SQLException {
        validar(r);
        try(Connection c=Conexao.conectar(); PreparedStatement p=c.prepareStatement("UPDATE receita SET nome_chocolate=?, porcentagem_cacau=? WHERE id_receita=?")){
            p.setString(1,r.getNomeChocolate()); p.setBigDecimal(2,r.getPorcentagemCacau()); p.setInt(3,r.getIdReceita()); return p.executeUpdate()>0;
        }
    }
    public boolean excluir(int id) throws SQLException {
        try(Connection c=Conexao.conectar(); PreparedStatement p=c.prepareStatement("DELETE FROM receita WHERE id_receita=?")){
            p.setInt(1,id); return p.executeUpdate()>0;
        }
    }
}
