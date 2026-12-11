package controller;

import java.io.IOException;
import java.util.Collections;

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

    private EvenementComiteService service;
    private EvenementService evenementService;
    private ComiteService comiteService;

    @Override
    public void init() throws ServletException {
        service = new EvenementComiteService();
        evenementService = new EvenementService();
        comiteService = new ComiteService();
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        request.setAttribute("evenements", evenementService.lister());
        request.setAttribute("comites", comiteService.lister());

        String id = request.getParameter("idEvenement");

        if (id == null || id.trim().isEmpty()) {

            request.setAttribute("evenementComites",
                    Collections.emptyList());

        } else {
            try {
                long idEvenement = Long.parseLong(id.trim());

                if (idEvenement <= 0) {
                    response.sendError(
                            HttpServletResponse.SC_BAD_REQUEST,
                            "ID invalide");
                    return;
                }

                request.setAttribute("idEvenement", idEvenement);

                request.setAttribute("evenementComites",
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

            long idEvenement = Long.parseLong(idEvent.trim());
            long idComite = Long.parseLong(idCom.trim());

            if (idEvenement <= 0 || idComite <= 0) {
                throw new IllegalArgumentException(
                        "Identifiants invalides");
            }

            if ("ajouter".equals(action)) {

                String roleMission =
                        request.getParameter("roleMission");

                EvenementComite ec = new EvenementComite(
                        idEvenement, idComite, roleMission);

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

        } catch (NumberFormatException e) {
            response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "Identifiants invalides");

        } catch (IllegalArgumentException e) {
            response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "Erreur : " + e.getMessage());
        }
    }
}