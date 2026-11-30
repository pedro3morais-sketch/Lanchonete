package br.edu.ifsuldeminas.pedro.controlador;

import br.edu.ifsuldeminas.pedro.dao.UsuarioDao;
import br.edu.ifsuldeminas.pedro.modelo.entidade.Usuario;
import br.edu.ifsuldeminas.pedro.servico.WebConstante;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import org.mindrot.jbcrypt.BCrypt;

@WebServlet(WebConstante.USER_BASE + "/LoginControlador")
public class LoginControlador extends HttpServlet {

    private final UsuarioDao usuarioDao = new UsuarioDao();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String opcao = request.getParameter("opcao");
        if ("cadastrar".equals(opcao)) {
            cadastrar(request, response);
        } else {
            logar(request, response);
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String opcao = request.getParameter("opcao");
        if ("sair".equals(opcao)) {
            HttpSession session = request.getSession(false);
            if (session != null) {
                session.invalidate();
            }
            response.sendRedirect(request.getContextPath() + "/login.jsp");
        }
    }

    private void logar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String nomeusuario = request.getParameter("nomeusuario");
        String senha = request.getParameter("senha");

        Usuario usuario = usuarioDao.buscarPorNomeUsuario(nomeusuario);

        if (usuario != null && BCrypt.checkpw(senha, usuario.getSenhahash())) {
            HttpSession session = request.getSession();
            session.setAttribute("usuarioLogado", usuario);
            response.sendRedirect(request.getContextPath() + "/Home.jsp");
        } else {
            request.setAttribute("mensagem", "Usuário ou senha inválidos.");
            request.getRequestDispatcher("/login.jsp").forward(request, response);
        }
    }

    private void cadastrar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String nomeusuario = request.getParameter("nomeusuario");
        String email = request.getParameter("email");
        String senha = request.getParameter("senha");

        if (usuarioDao.buscarPorNomeUsuario(nomeusuario) != null) {
            request.setAttribute("mensagem", "Nome de usuário já existe.");
            request.getRequestDispatcher("/login.jsp").forward(request, response);
            return;
        }

        Usuario novo = new Usuario();
        novo.setNomeusuario(nomeusuario);
        novo.setEmail(email);
        novo.setSenhahash(BCrypt.hashpw(senha, BCrypt.gensalt()));
        usuarioDao.salvar(novo);

        request.setAttribute("mensagem", "Usuário cadastrado! Faça login.");
        request.getRequestDispatcher("/login.jsp").forward(request, response);
    }
}