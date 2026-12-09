package br.com.fabrica.model;
import java.math.BigDecimal;
import java.time.LocalDate;

/** Representa um lote fabricado. */
public class LoteProducao {
    private int idLote, idReceita;
    private LocalDate dataFabricacao, validade;
    private BigDecimal quantidadeProduzidaKg;
    public int getIdLote(){return idLote;}
    public void setIdLote(int v){idLote=v;}
    public int getIdReceita(){return idReceita;}
    public void setIdReceita(int v){idReceita=v;}
    public LocalDate getDataFabricacao(){return dataFabricacao;}
    public void setDataFabricacao(LocalDate v){dataFabricacao=v;}
    public LocalDate getValidade(){return validade;}
    public void setValidade(LocalDate v){validade=v;}
    public BigDecimal getQuantidadeProduzidaKg(){return quantidadeProduzidaKg;}
    public void setQuantidadeProduzidaKg(BigDecimal v){quantidadeProduzidaKg=v;}
}
