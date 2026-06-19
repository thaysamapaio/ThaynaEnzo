/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Cliente;

/**
 *
 * @author katia
 */
@WebServlet(name = "Preencher", urlPatterns = {"/Preencher"})
public class Preencher extends HttpServlet {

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
        ClienteDAO dao;
        Cliente obj;
        int codigo=0;
        try {
            codigo=Integer.parseInt(request.getParameter("txtCodigo"));
            dao = new ClienteDAO();
            obj=dao.preencher(codigo);
            /* TODO output your page here. You may use following sample code. */
            if (obj== null) {
                response.sendRedirect("index.html");
                }else{
                out.println("<!DOCTYPE html>" +
"<html>" +
"    <head>" +
"        <title>TODO supply a title</title>" +
"        <meta charset='UTF-8'>" +
"        <meta name='viewport' content='width=device-width, initial-scale=1.0'>" +
"    </head>" +
"    <body>" +
"        <form action='Controlador' method='post'>" +
"            Codigo:<input type='text' name='txtCodigo' value='"+obj.getCodigo()+"' /><br/>" +
"            Nome:<input type='text' name='txtNome' value='"+obj.getNome()+"' /><br/>" +
"            Login:<input type='text' name='txtLogin' value='" + obj.getLogin()+"' /><br/>" +
"            Cidade:<input type='text' name='txtCidade' value='"+obj.getCidade()+"' /><br/>" +
"            <input type='submit' name='b1' value='Gravar'/>" +
"            <input type='submit' name='b1' value='Alterar'/>" +
"            <input type='submit' name='b1' value='Remover'/>" +
"            <input type='submit' name='b1' value='Preencher'/>" +
"            <input type='submit' name='b1' value='Listar'/>" +
"        </form>" +
"    </body>" +
"</html>");
            }
        } catch (Exception ex) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet Preencher</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Erro: " + ex.getMessage() + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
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
