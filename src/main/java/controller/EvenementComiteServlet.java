package controller;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import model.EvenementComite;
import service.EvenementComiteService;
import service.EvenementService;
import service.ComiteService;

@WebServlet("/evenement-comites")
public class EvenementComiteServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private EvenementComiteService service =
            new EvenementComiteService();

    private EvenementService evenementService =
            new EvenementService();

    private ComiteService comiteService =
            new ComiteService();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        // Charger les événements et les comités
        request.setAttribute("evenements", evenementService.lister());
        request.setAttribute("comites", comiteService.lister());

        String id = request.getParameter("idEvenement");

        // Si aucun événement n'est sélectionné
        if (id == null || id.trim().isEmpty()) {
            request.setAttribute("evenementComites",
                    java.util.Collections.emptyList());
        } else {
            try {
                long idEvenement = Long.parseLong(id);

                if (idEvenement <= 0) {
                    response.sendError(
                            HttpServletResponse.SC_BAD_REQUEST,
                            "ID invalide");
                    return;
                }

                request.setAttribute("idEvenement", idEvenement);

                request.setAttribute(
                        "evenementComites",
                        service.listerParEvenement(idEvenement));

            } catch (NumberFormatException e) {
                response.sendError(
                        HttpServletResponse.SC_BAD_REQUEST,
                        "ID invalide");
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
            String idEvent = request.getParameter("idEvenement");
            String idCom = request.getParameter("idComite");

            if (idEvent == null || idEvent.trim().isEmpty()
                    || idCom == null || idCom.trim().isEmpty()) {
                throw new IllegalArgumentException(
                        "Les identifiants sont obligatoires");
            }

            long idEvenement = Long.parseLong(idEvent);
            long idComite = Long.parseLong(idCom);

            if (idEvenement <= 0 || idComite <= 0) {
                throw new IllegalArgumentException(
                        "Identifiants invalides");
            }

            if ("ajouter".equals(action)) {

                String roleMission =
                        request.getParameter("roleMission");

                EvenementComite ec = new EvenementComite(
                        idEvenement,
                        idComite,
                        roleMission);

                service.ajouter(ec);

            } else if ("supprimer".equals(action)) {

                service.supprimer(idEvenement, idComite);

            } else {
                throw new IllegalArgumentException(
                        "Action inconnue");
            }

            response.sendRedirect(
                    request.getContextPath()
                    + "/evenement-comites?idEvenement="
                    + idEvenement);

        } catch (IllegalArgumentException e) {
            response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "Erreur : " + e.getMessage());
        }
    }
}