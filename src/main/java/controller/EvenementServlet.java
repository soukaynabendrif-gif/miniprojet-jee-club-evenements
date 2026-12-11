package controller;

import java.io.IOException;
import java.sql.Timestamp;
import java.time.LocalDateTime;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import model.Evenement;
import service.EvenementService;
import service.ClubService;

@WebServlet("/evenements")
public class EvenementServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private EvenementService evenementService = new EvenementService();
    private ClubService clubService = new ClubService();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        request.setAttribute("evenements", evenementService.lister());
        request.setAttribute("clubs", clubService.lister());

        request.getRequestDispatcher("/WEB-INF/views/evenements.jsp")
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

                Evenement evenement = new Evenement();

                evenement.setTitre(request.getParameter("titre"));
                evenement.setDescription(request.getParameter("description"));
                evenement.setLieu(request.getParameter("lieu"));

                String dateTexte = request.getParameter("dateEvenement");

                if (dateTexte == null || dateTexte.trim().isEmpty()) {
                    throw new IllegalArgumentException("La date est obligatoire");
                }

                Timestamp date = Timestamp.valueOf(
                    LocalDateTime.parse(dateTexte)
                );

                evenement.setDateEvenement(date);

                int capacite = Integer.parseInt(
                    request.getParameter("capacite")
                );

                evenement.setCapacite(capacite);

                long clubId = Long.parseLong(
                    request.getParameter("clubId")
                );

                evenement.setClubId(clubId);

                evenementService.ajouter(evenement);

            } else if ("supprimer".equals(action)) {

                long id = Long.parseLong(request.getParameter("id"));
                evenementService.supprimer(id);

            } else {
                throw new IllegalArgumentException("Action invalide");
            }

            response.sendRedirect(request.getContextPath() + "/evenements");

        } catch (Exception e) {

            request.setAttribute("erreur", "Erreur : " + e.getMessage());
            request.setAttribute("evenements", evenementService.lister());
            request.setAttribute("clubs", clubService.lister());

            request.getRequestDispatcher("/WEB-INF/views/evenements.jsp")
                   .forward(request, response);
        }
    }
}