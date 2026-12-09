package br.com.fabrica.model;
import java.math.BigDecimal;

/** Representa uma matéria-prima cadastrada no estoque. */
public class MateriaPrima {
    private int idMateria;
    private String nome;
    private BigDecimal quantidadeEstoqueKg;

    public MateriaPrima() { }
    public MateriaPrima(int id, String nome, BigDecimal estoque) {
        this.idMateria=id; this.nome=nome; this.quantidadeEstoqueKg=estoque;
    }
    public int getIdMateria(){return idMateria;}
    public void setIdMateria(int v){idMateria=v;}
    public String getNome(){return nome;}
    public void setNome(String v){nome=v;}
    public BigDecimal getQuantidadeEstoqueKg(){return quantidadeEstoqueKg;}
    public void setQuantidadeEstoqueKg(BigDecimal v){quantidadeEstoqueKg=v;}
    @Override public String toString(){return idMateria+" - "+nome+" | "+quantidadeEstoqueKg+" kg";}
}
