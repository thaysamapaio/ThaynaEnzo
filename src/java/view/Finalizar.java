/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package view;

import controller.ItemDAO;
import controller.VendaDAO;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.Cliente;
import model.Item;
import model.Produto;
import model.Venda;

/**
 *
 * @author katia
 */
@WebServlet(name = "Finalizar", urlPatterns = {"/Finalizar"})
public class Finalizar extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        request.setCharacterEncoding("UTF-8");
        PrintWriter out = response.getWriter();

        HttpSession sessao = request.getSession(true);
        Cliente cliente = (Cliente) sessao.getAttribute("cliente");
        ArrayList<Produto> listaProduto = (ArrayList<Produto>) sessao.getAttribute("listaProduto");

        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<link rel='stylesheet' href='CSS/style.css'>");
        out.println("<title>Servlet Finalizar</title>");
        out.println("</head>");
        out.println("<body class='pagina-formulario'>");
        out.println("<div class='card-formulario'>");

        try {
            if (cliente == null) {
                out.println("<h2>Você precisa fazer login para finalizar a compra.</h2>");
                out.println("<div class='rodape-links'><a href='login.html'>Fazer login</a></div>");
            } else if (listaProduto == null || listaProduto.isEmpty()) {
                out.println("<h2>Seu carrinho está vazio.</h2>");
            } else {
                double total = 0;
                for (Produto produto : listaProduto) {
                    total += produto.getTotal();
                }

                Venda venda = new Venda();
                venda.setTotal(total);
                venda.setCodcli(cliente.getCodigo());

                VendaDAO vendaDAO = new VendaDAO();
                int codVenda = vendaDAO.gravar(venda);

                ItemDAO itemDAO = new ItemDAO();
                for (Produto produto : listaProduto) {
                    Item item = new Item();
                    item.setQtde(produto.getQtde());
                    item.setPrecounit(produto.getPreco());
                    item.setCodproduto(produto.getCodigo());
                    item.setCodvenda(codVenda);
                    itemDAO.gravar(item);
                }

                sessao.removeAttribute("listaProduto");

                out.println("<h2>Compra finalizada com sucesso!</h2>");
                out.println("<p>Pedido nº " + codVenda + " — Total: R$ " + total + "</p>");
                out.println("<div class='rodape-links'><a href='departamento.html'>Continuar comprando</a></div>");
            }
        } catch (Exception ex) {
            out.println("<h2>Erro ao finalizar compra: " + ex.getMessage() + "</h2>");
        }

        out.println("</div>");
        out.println("</body>");
        out.println("</html>");
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
