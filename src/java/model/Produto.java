/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author katia
 */
public class Produto {
    private String descricao;
    private int qtde;
    private double preco;
    private int codigo;  
    private String imagem; //
    private int coddep; 

    /**
     * @return the descricao
     */
    public String getDescricao() {
        return descricao;
    }

    /**
     * @param descricao the descricao to set
     */
    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    /**
     * @return the qtde
     */
    public int getQtde() {
        return qtde;
    }

    /**
     * @param qtde the qtde to set
     */
    public void setQtde(int qtde) {
        this.qtde = qtde;
    }
    
     public void setQtde(String qtde) {
        this.setQtde(Integer.parseInt(qtde));
    }

    /**
     * @return the preco
     */
    public double getPreco() {
        return preco;
    }

    /**
     * @param preco the preco to set
     */
    public void setPreco(double preco) {
        this.preco = preco;
    }
    
     public void setPreco(String preco) {
        this.setPreco(Double.parseDouble(preco));
    }

    /**
     * @return the codigo
     */
    public int getCodigo() {
        return codigo;
    }

    /**
     * @param codigo the codigo to set
     */
    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public void setCodigo(String codigo) {
        this.setCodigo(Integer.parseInt(codigo));
    }

    /**
     * @return the imagem
     */
    public String getImagem() {
        return imagem;
    }

    /**
     * @param imagem the imagem to set
     */
    public void setImagem(String imagem) {
        this.imagem = imagem;
    }

    /**
     * @return the coddep
     */
    public int getCoddep() {
        return coddep;
    }

    /**
     * @param coddep the coddep to set
     */
    public void setCoddep(int coddep) {
        this.coddep = coddep;
    }
     public double getTotal() {
        return(this.qtde*this.preco);
    }
}
