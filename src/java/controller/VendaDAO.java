/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;
import java.sql.*;
import model.Banco;
import model.Venda;
/**
 *
 * @author katia
 */

public class VendaDAO {

    public int gravar(Venda venda) throws Exception {

        Banco banco;
        int codigo = 0;

        try {

            banco = new Banco();

            banco.comando = Banco.conexao.prepareStatement(
                    "insert into venda(total,codcli) values(?,?) returning codigo");

            banco.comando.setDouble(1, venda.getTotal());
            banco.comando.setInt(2, venda.getCodcli());

            banco.tabela = banco.comando.executeQuery();

            if (banco.tabela.next()) {
                codigo = banco.tabela.getInt(1);
            }

            Banco.conexao.close();

            return codigo;

        } catch (Exception ex) {

            throw new Exception("Erro ao gravar venda: " + ex.getMessage());
        }
    }
}
