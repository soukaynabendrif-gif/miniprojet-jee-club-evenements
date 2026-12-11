package controller;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import model.Inscription;
import service.InscriptionService;

@WebServlet("/inscriptions")
public class InscriptionServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private InscriptionService inscriptionService =
            new InscriptionService();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");

        request.setAttribute("inscriptions", inscriptionService.lister());

        request.getRequestDispatcher("/WEB-INF/views/inscriptions.jsp")
               .forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");

        String action = request.getParameter("action");

        try {

            if ("ajouter".equals(action)) {

                Inscription inscription = new Inscription();

                long membreId = Long.parseLong(
                    request.getParameter("membreId")
                );

                long evenementId = Long.parseLong(
                    request.getParameter("evenementId")
                );

                inscription.setMembreId(membreId);
                inscription.setEvenementId(evenementId);
                inscription.setStatut("CONFIRMEE");

                inscriptionService.ajouter(inscription);

            } else if ("supprimer".equals(action)) {

                long id = Long.parseLong(request.getParameter("id"));

                inscriptionService.supprimer(id);

            } else {
                throw new IllegalArgumentException("Action non reconnue.");
            }

            response.sendRedirect(request.getContextPath() + "/inscriptions");

        } catch (NumberFormatException e) {

            request.setAttribute("erreur", "Identifiant invalide.");
            request.setAttribute("inscriptions", inscriptionService.lister());

            request.getRequestDispatcher("/WEB-INF/views/inscriptions.jsp")
                   .forward(request, response);

        } catch (Exception e) {

            request.setAttribute("erreur", e.getMessage());
            request.setAttribute("inscriptions", inscriptionService.lister());

            request.getRequestDispatcher("/WEB-INF/views/inscriptions.jsp")
                   .forward(request, response);
        }
    }
}