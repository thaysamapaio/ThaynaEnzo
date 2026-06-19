/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import java.sql.ResultSet;
import model.Banco;
import model.Cliente;
import java.sql.*;

public class ClienteDAO {

    public int gravar(Cliente cliente) throws Exception {

        Banco banco;
        int qtde = 0;

        try {

            banco = new Banco();

            banco.comando = Banco.conexao.prepareStatement(
                    "insert into cliente(nome,login,senha,cidade,bairro,rua,numero)"
                    + " values(?,?,md5(?),?,?,?,?)");

            banco.comando.setString(1, cliente.getNome());
            banco.comando.setString(2, cliente.getLogin());
            banco.comando.setString(3, cliente.getSenha());
            banco.comando.setString(4, cliente.getCidade());
            banco.comando.setString(5, cliente.getBairro());
            banco.comando.setString(6, cliente.getRua());
            banco.comando.setInt(7, cliente.getNumero());

            qtde = banco.comando.executeUpdate();

            Banco.conexao.close();

            return qtde;

        } catch (Exception ex) {

            throw new Exception(
                    "Erro ao gravar: "
                    + ex.getMessage());
        }
    }

    public int alterar(Cliente cliente) throws Exception {

        Banco banco;
        int qtde = 0;

        try {

            banco = new Banco();

            banco.comando = Banco.conexao.prepareStatement(
                    "update cliente set "
                    + "nome=?,login=?,cidade=?,bairro=?,rua=?,numero=? "
                    + "where codigo=?");

            banco.comando.setString(1, cliente.getNome());
            banco.comando.setString(2, cliente.getLogin());
            banco.comando.setString(3, cliente.getCidade());
            banco.comando.setString(4, cliente.getBairro());
            banco.comando.setString(5, cliente.getRua());
            banco.comando.setInt(6, cliente.getNumero());
            banco.comando.setInt(7, cliente.getCodigo());

            qtde = banco.comando.executeUpdate();

            Banco.conexao.close();

            return qtde;

        } catch (Exception ex) {

            throw new Exception(
                    "Erro ao alterar: "
                    + ex.getMessage());
        }
    }

    public int remover(Cliente cliente) throws Exception {

        Banco banco;
        int qtde = 0;

        try {

            banco = new Banco();

            banco.comando = Banco.conexao.prepareStatement("delete from cliente where codigo=?");

            banco.comando.setInt(
                    1, cliente.getCodigo());

            qtde = banco.comando.executeUpdate();

            Banco.conexao.close();

            return qtde;

        } catch (Exception ex) {

            throw new Exception(
                    "Erro ao remover: "
                    + ex.getMessage());
        }
    }

    public ResultSet listar() throws Exception {

        Banco banco;

        try {

            banco = new Banco();

            banco.comando = Banco.conexao.prepareStatement(
                    "select * from cliente "
                    + "order by nome");

            banco.tabela
                    = banco.comando.executeQuery();

            return banco.tabela;

        } catch (Exception ex) {

            throw new Exception(
                    "Erro ao listar: "
                    + ex.getMessage());
        }
    }

    public Cliente autenticar(String login, String senha) throws Exception {

        Banco banco;

        Cliente cliente = null;

        try {

            banco = new Banco();

            banco.comando = Banco.conexao.prepareStatement(
                    "select * from cliente "
                    + "where login=? and senha=md5(?)");

            banco.comando.setString(1, login);
            banco.comando.setString(2, senha);

            banco.tabela
                    = banco.comando.executeQuery();

            if (banco.tabela.next()) {

                cliente = new Cliente();

                cliente.setCodigo(
                        banco.tabela.getInt("codigo"));

                cliente.setNome(
                        banco.tabela.getString("nome"));

                cliente.setLogin(
                        banco.tabela.getString("login"));

                cliente.setCidade(
                        banco.tabela.getString("cidade"));

                cliente.setBairro(
                        banco.tabela.getString("bairro"));

                cliente.setRua(
                        banco.tabela.getString("rua"));

                cliente.setNumero(
                        banco.tabela.getInt("numero"));
            }

            Banco.conexao.close();

            return cliente;

        } catch (Exception ex) {

            throw new Exception(
                    "Erro ao autenticar: " + ex.getMessage());
        }
    }

    public Cliente preencher(int codigo)
            throws Exception {

        Banco banco;

        Cliente cliente = null;

        try {

            banco = new Banco();

            banco.comando = Banco.conexao.prepareStatement(
                    "select * from cliente "
                    + "where codigo=?");

            banco.comando.setInt(1, codigo);

            banco.tabela
                    = banco.comando.executeQuery();

            if (banco.tabela.next()) {

                cliente = new Cliente();

                cliente.setCodigo(
                        banco.tabela.getInt("codigo"));

                cliente.setNome(
                        banco.tabela.getString("nome"));

                cliente.setLogin(
                        banco.tabela.getString("login"));

                cliente.setCidade(
                        banco.tabela.getString("cidade"));

                cliente.setBairro(
                        banco.tabela.getString("bairro"));

                cliente.setRua(
                        banco.tabela.getString("rua"));

                cliente.setNumero(
                        banco.tabela.getInt("numero"));
            }

            Banco.conexao.close();

            return cliente;

        } catch (Exception ex) {

            throw new Exception(
                    "Erro ao preencher: " + ex.getMessage());
        }
    }
}
