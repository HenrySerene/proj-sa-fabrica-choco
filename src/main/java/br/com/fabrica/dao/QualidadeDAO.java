package br.com.fabrica.dao;

import br.com.fabrica.config.Conexao;

import java.sql.*;
import java.time.LocalDate;

// Importações necessárias para trabalhar com listas.
import java.util.List;
import java.util.ArrayList;

/** Registra inspeção única por lote e libera comercialização se aprovado. */
public class QualidadeDAO {
    public void inspecionar(int idLote, LocalDate data, boolean aprovado, String observacao) throws SQLException {
        String insert="INSERT INTO controle_qualidade(id_lote,data_inspecao,aprovado,observacao) VALUES(?,?,?,?)";
        try(Connection c=Conexao.conectar()){
            c.setAutoCommit(false);
            try{
                try(PreparedStatement p=c.prepareStatement(insert)){
                    p.setInt(1,idLote); p.setDate(2,Date.valueOf(data)); p.setBoolean(3,aprovado); p.setString(4,observacao); p.executeUpdate();
                }
                try(PreparedStatement p=c.prepareStatement("UPDATE lote_producao SET status_comercial=? WHERE id_lote=?")){
                    p.setString(1,aprovado?"LIBERADO":"REPROVADO"); p.setInt(2,idLote); p.executeUpdate();
                }
                c.commit();
            }catch(SQLException e){c.rollback();throw e;}
            finally{c.setAutoCommit(true);}
        }
    }
    public List<String> listar() throws SQLException {
        List<String> lista=new ArrayList<>();
        try(Connection c=Conexao.conectar(); PreparedStatement p=c.prepareStatement("SELECT * FROM controle_qualidade ORDER BY id_inspecao DESC"); ResultSet r=p.executeQuery()){
            while(r.next()) lista.add("Inspeção "+r.getInt("id_inspecao")+" | lote "+r.getInt("id_lote")+" | "+(r.getBoolean("aprovado")?"APROVADO":"REPROVADO")+" | "+r.getString("observacao"));
        } return lista;
    }
}
