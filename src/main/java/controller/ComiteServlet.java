package controller;

import java.io.IOException;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import model.Comite;
import service.ComiteService;

@WebServlet("/comites")
public class ComiteServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private ComiteService comiteService = new ComiteService();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        request.setAttribute("comites", comiteService.lister());

        request.getRequestDispatcher("/WEB-INF/views/comites.jsp")
               .forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String action = request.getParameter("action");

        try {

            if ("ajouter".equals(action)) {

                Comite comite = new Comite();

                comite.setNom(request.getParameter("nom"));
                comite.setDescription(request.getParameter("description"));

                long clubId = Long.parseLong(request.getParameter("clubId"));
                comite.setClubId(clubId);

                comiteService.ajouter(comite);

            } else if ("supprimer".equals(action)) {

                long id = Long.parseLong(request.getParameter("id"));
                comiteService.supprimer(id);
            }

            response.sendRedirect(request.getContextPath() + "/comites");

        } catch (Exception e) {

            request.setAttribute("erreur", e.getMessage());
            request.setAttribute("comites", comiteService.lister());

            request.getRequestDispatcher("/WEB-INF/views/comites.jsp")
                   .forward(request, response);
        }
    }
}