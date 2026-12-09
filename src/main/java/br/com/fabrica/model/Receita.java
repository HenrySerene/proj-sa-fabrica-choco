package br.com.fabrica.model;
import java.math.BigDecimal;

/** Representa uma receita de chocolate. */
public class Receita {
    private int idReceita;
    private String nomeChocolate;
    private BigDecimal porcentagemCacau;

    public Receita() { }
    public Receita(int id,String nome,BigDecimal percentual){
        idReceita=id; nomeChocolate=nome; porcentagemCacau=percentual;
    }
    public int getIdReceita(){return idReceita;}
    public void setIdReceita(int v){idReceita=v;}
    public String getNomeChocolate(){return nomeChocolate;}
    public void setNomeChocolate(String v){nomeChocolate=v;}
    public BigDecimal getPorcentagemCacau(){return porcentagemCacau;}
    public void setPorcentagemCacau(BigDecimal v){porcentagemCacau=v;}
    public boolean percentualValido(){
        return porcentagemCacau!=null && porcentagemCacau.compareTo(BigDecimal.ZERO)>=0
            && porcentagemCacau.compareTo(new BigDecimal("100"))<=0;
    }
    @Override public String toString(){return idReceita+" - "+nomeChocolate+" | cacau "+porcentagemCacau+"%";}
}
