package controller;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import model.Membre;
import service.MembreService;

@WebServlet("/membres")
public class MembreServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private MembreService membreService = new MembreService();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");

        request.setAttribute("membres", membreService.lister());

        request.getRequestDispatcher("/WEB-INF/views/membres.jsp")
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

                Membre membre = new Membre();

                membre.setNom(request.getParameter("nom"));
                membre.setPrenom(request.getParameter("prenom"));
                membre.setEmail(request.getParameter("email"));
                membre.setTelephone(request.getParameter("telephone"));
                membre.setFiliere(request.getParameter("filiere"));

                membreService.ajouter(membre);

            } else if ("supprimer".equals(action)) {

                long id = Long.parseLong(request.getParameter("id"));
                membreService.supprimer(id);

            } else if ("rejoindre".equals(action)) {

                long idMembre = Long.parseLong(request.getParameter("idMembre"));
                long idClub = Long.parseLong(request.getParameter("idClub"));

                membreService.rejoindreClub(idMembre, idClub);

            } else if ("quitter".equals(action)) {

                long idMembre = Long.parseLong(request.getParameter("idMembre"));

                membreService.quitterClub(idMembre);

            } else {
                throw new IllegalArgumentException("Action non reconnue.");
            }

            response.sendRedirect(request.getContextPath() + "/membres");

        } catch (NumberFormatException e) {

            request.setAttribute("erreur", "Identifiant invalide.");
            request.setAttribute("membres", membreService.lister());

            request.getRequestDispatcher("/WEB-INF/views/membres.jsp")
                   .forward(request, response);

        } catch (Exception e) {

            request.setAttribute("erreur", e.getMessage());
            request.setAttribute("membres", membreService.lister());

            request.getRequestDispatcher("/WEB-INF/views/membres.jsp")
                   .forward(request, response);
        }
    }
}