package br.com.fabrica.dao;
import br.com.fabrica.config.Conexao;
import br.com.fabrica.model.LoteProducao;
import java.math.BigDecimal;
import java.sql.*;
import java.util.*;

/** Registra lote e desconta os insumos atomicamente (transação). */
public class ProducaoDAO {
    public int registrar(LoteProducao l) throws SQLException {
        if(l.getQuantidadeProduzidaKg()==null || l.getQuantidadeProduzidaKg().compareTo(BigDecimal.ZERO)<=0)
            throw new IllegalArgumentException("Quantidade precisa ser maior que zero.");
        if(l.getDataFabricacao()==null || l.getValidade()==null || !l.getValidade().isAfter(l.getDataFabricacao()))
            throw new IllegalArgumentException("Validade deve ser posterior à fabricação.");

        try(Connection c=Conexao.conectar()){
            c.setAutoCommit(false);
            try {
                Map<Integer,BigDecimal> consumo=new LinkedHashMap<>();
                String comp="SELECT id_materia, quantidade_kg_por_kg FROM receita_materia_prima WHERE id_receita=?";
                try(PreparedStatement p=c.prepareStatement(comp)){
                    p.setInt(1,l.getIdReceita());
                    try(ResultSet r=p.executeQuery()){
                        while(r.next()) consumo.put(r.getInt(1),r.getBigDecimal(2).multiply(l.getQuantidadeProduzidaKg()));
                    }
                }
                if(consumo.isEmpty()) throw new SQLException("Receita sem composição cadastrada.");
                for(var item:consumo.entrySet()){
                    try(PreparedStatement p=c.prepareStatement("SELECT quantidade_estoque_kg FROM materia_prima WHERE id_materia=? FOR UPDATE")){
                        p.setInt(1,item.getKey());
                        try(ResultSet r=p.executeQuery()){
                            if(!r.next() || r.getBigDecimal(1).compareTo(item.getValue())<0)
                                throw new SQLException("Estoque insuficiente para matéria-prima ID "+item.getKey());
                        }
                    }
                }
                for(var item:consumo.entrySet()){
                    try(PreparedStatement p=c.prepareStatement("UPDATE materia_prima SET quantidade_estoque_kg=quantidade_estoque_kg-? WHERE id_materia=?")){
                        p.setBigDecimal(1,item.getValue()); p.setInt(2,item.getKey()); p.executeUpdate();
                    }
                }
                String sql="INSERT INTO lote_producao(id_receita,data_fabricacao,quantidade_produzida_kg,validade) VALUES(?,?,?,?)";
                int id;
                try(PreparedStatement p=c.prepareStatement(sql,Statement.RETURN_GENERATED_KEYS)){
                    p.setInt(1,l.getIdReceita()); p.setDate(2, java.sql.Date.valueOf(l.getDataFabricacao()));
                    p.setBigDecimal(3,l.getQuantidadeProduzidaKg()); p.setDate(4, java.sql.Date.valueOf(l.getValidade())); p.executeUpdate();
                    try(ResultSet r=p.getGeneratedKeys()){if(!r.next()) throw new SQLException("ID do lote não retornado."); id=r.getInt(1);}
                }
                c.commit(); return id;
            } catch(Exception e){c.rollback(); if(e instanceof SQLException) throw (SQLException)e; throw new SQLException(e);}
            finally{c.setAutoCommit(true);}
        }
    }
    public List<String> listar() throws SQLException {
        List<String> itens=new ArrayList<>();
        try(Connection c=Conexao.conectar(); PreparedStatement p=c.prepareStatement("SELECT * FROM lote_producao ORDER BY id_lote DESC"); ResultSet r=p.executeQuery()){
            while(r.next()) itens.add("Lote "+r.getInt("id_lote")+" | receita "+r.getInt("id_receita")+" | "+r.getBigDecimal("quantidade_produzida_kg")+" kg | "+r.getString("status_comercial"));
        } return itens;
    }
}
