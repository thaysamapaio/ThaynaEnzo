/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import model.Banco;
import model.Item;

/**
 *
 * @author katia
 */
public class ItemDAO {

    public void gravar(Item item) throws Exception {

        Banco banco;

        try {

            banco = new Banco();

            banco.comando = Banco.conexao.prepareStatement(
                    "insert into item(qtde,precounit,codproduto,codvenda) values(?,?,?,?)");

            banco.comando.setInt(1, item.getQtde());
            banco.comando.setDouble(2, item.getPrecounit());
            banco.comando.setInt(3, item.getCodproduto());
            banco.comando.setInt(4, item.getCodvenda());

            banco.comando.executeUpdate();

            Banco.conexao.close();

        } catch (Exception ex) {

            throw new Exception("Erro ao gravar item: " + ex.getMessage());
        }
    }
}
