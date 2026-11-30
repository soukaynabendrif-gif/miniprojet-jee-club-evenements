package controller;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import service.ClubService;
import service.MembreService;
import service.EvenementService;
import service.ComiteService;
import service.InscriptionService;

@WebServlet("/accueil")
public class AccueilServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private ClubService clubService = new ClubService();
    private MembreService membreService = new MembreService();
    private EvenementService evenementService = new EvenementService();
    private ComiteService comiteService = new ComiteService();
    private InscriptionService inscriptionService = new InscriptionService();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        request.setAttribute("nombreClubs", clubService.lister().size());
        request.setAttribute("nombreMembres", membreService.lister().size());
        request.setAttribute("nombreEvenements", evenementService.lister().size());
        request.setAttribute("nombreComites", comiteService.lister().size());
        request.setAttribute("nombreInscriptions", inscriptionService.lister().size());

        request.getRequestDispatcher("/WEB-INF/views/accueil.jsp")
               .forward(request, response);
    }
}