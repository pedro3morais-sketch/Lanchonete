package br.edu.ifsuldeminas.pedro.servico;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

@WebFilter("/*")
public class FiltroAutenticacao implements Filter {

    @Override
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest request = (HttpServletRequest) req;
        HttpServletResponse response = (HttpServletResponse) res;

        String uri = request.getRequestURI();
        String ctx = request.getContextPath();

        boolean recursoPublico = uri.equals(ctx + "/login.jsp")
                || uri.endsWith("/LoginControlador")
                || uri.contains("/css/")
                || uri.contains("/imagens/");

        HttpSession session = request.getSession(false);
        boolean logado = (session != null && session.getAttribute("usuarioLogado") != null);

        if (logado || recursoPublico) {
            chain.doFilter(req, res);
        } else {
            response.sendRedirect(ctx + "/login.jsp");
        }
    }
}