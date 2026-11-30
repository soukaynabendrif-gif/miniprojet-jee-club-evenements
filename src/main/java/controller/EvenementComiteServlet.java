package controller;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import model.EvenementComite;
import service.EvenementComiteService;

@WebServlet("/evenement-comites")
public class EvenementComiteServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private EvenementComiteService service =
            new EvenementComiteService();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        String id = request.getParameter("idEvenement");

        if (id != null && !id.trim().isEmpty()) {
            try {
                long idEvenement = Long.parseLong(id);

                request.setAttribute(
                    "evenementComites",
                    service.listerParEvenement(idEvenement)
                );

            } catch (NumberFormatException e) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST);
                return;
            }
        }

        request.getRequestDispatcher(
            "/WEB-INF/views/evenement-comites.jsp"
        ).forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String action = request.getParameter("action");

        try {

            long idEvenement = Long.parseLong(
                request.getParameter("idEvenement")
            );

            long idComite = Long.parseLong(
                request.getParameter("idComite")
            );

            if ("ajouter".equals(action)) {

                EvenementComite ec = new EvenementComite();

                ec.setIdEvenement(idEvenement);
                ec.setIdComite(idComite);
                ec.setRoleMission(
                    request.getParameter("roleMission")
                );

                service.ajouter(ec);

            } else if ("supprimer".equals(action)) {

                service.supprimer(idEvenement, idComite);
            }

            response.sendRedirect(
                request.getContextPath()
                + "/evenement-comites?idEvenement=" + idEvenement
            );

        } catch (Exception e) {

            response.sendError(
                HttpServletResponse.SC_BAD_REQUEST,
                "Erreur : " + e.getMessage()
            );
        }
    }
}