package controller;

import java.io.IOException;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import model.Club;
import service.ClubService;

@WebServlet("/clubs")
public class ClubServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private ClubService clubService = new ClubService();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        request.setAttribute("clubs", clubService.lister());

        request.getRequestDispatcher("/WEB-INF/views/clubs.jsp")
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

                Club club = new Club();

                club.setNom(request.getParameter("nom"));
                club.setDescription(request.getParameter("description"));

                String date = request.getParameter("dateCreation");

                club.setDateCreation(java.sql.Date.valueOf(date));

                clubService.ajouter(club);

            } else if ("supprimer".equals(action)) {

                long id = Long.parseLong(request.getParameter("id"));

                clubService.supprimer(id);
            }

            response.sendRedirect(request.getContextPath() + "/clubs");

        } catch (Exception e) {

            request.setAttribute("erreur", e.getMessage());
            request.setAttribute("clubs", clubService.lister());

            request.getRequestDispatcher("/WEB-INF/views/clubs.jsp")
                   .forward(request, response);
        }
    }
}