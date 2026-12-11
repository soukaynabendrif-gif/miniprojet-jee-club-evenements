<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="model.Evenement" %>
<%@ page import="model.Club" %>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Gestion des Événements</title>
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<header>
    <h1>Gestion des Événements</h1>
    <p>Organisation des activités et événements étudiants</p>
</header>

<nav>
    <a href="${pageContext.request.contextPath}/accueil">Accueil</a>
    <a href="${pageContext.request.contextPath}/clubs">Clubs</a>
    <a href="${pageContext.request.contextPath}/membres">Membres</a>
    <a href="${pageContext.request.contextPath}/comites">Comités</a>
    <a href="${pageContext.request.contextPath}/evenements">Événements</a>
    <a href="${pageContext.request.contextPath}/inscriptions">Inscriptions</a>
</nav>

<main>

    <h2>Ajouter un événement</h2>

    <p>${erreur}</p>

    <form action="${pageContext.request.contextPath}/evenements"
          method="post">

        <input type="hidden" name="action" value="ajouter">

        <label>Titre :</label>
        <input type="text" name="titre" required>

        <label>Description :</label>
        <textarea name="description" rows="4"></textarea>

        <label>Date et heure :</label>
        <input type="datetime-local" name="dateEvenement" required>

        <label>Lieu :</label>
        <input type="text" name="lieu" required>

        <label>Capacité maximale :</label>
        <input type="number" name="capacite" min="1" required>

        <label>Club :</label>
        <select name="clubId" required>
            <option value="">Choisir un club</option>

            <%
                List<Club> clubs =
                    (List<Club>) request.getAttribute("clubs");

                if (clubs != null) {
                    for (Club club : clubs) {
            %>
                <option value="<%= club.getIdClub() %>">
                    <%= club.getNom() %>
                </option>
            <%
                    }
                }
            %>
        </select>

        <button type="submit">Ajouter l'événement</button>
    </form>

    <h2>Liste des événements</h2>

    <table>
        <thead>
            <tr>
                <th>ID</th>
                <th>Titre</th>
                <th>Description</th>
                <th>Date</th>
                <th>Lieu</th>
                <th>Capacité</th>
                <th>ID Club</th>
                <th>Action</th>
            </tr>
        </thead>

        <tbody>

            <%
                List<Evenement> evenements =
                    (List<Evenement>) request.getAttribute("evenements");

                if (evenements != null && !evenements.isEmpty()) {
                    for (Evenement evenement : evenements) {
            %>

            <tr>
                <td><%= evenement.getIdEvenement() %></td>
                <td><%= evenement.getTitre() %></td>
                <td><%= evenement.getDescription() %></td>
                <td><%= evenement.getDateEvenement() %></td>
                <td><%= evenement.getLieu() %></td>
                <td><%= evenement.getCapacite() %></td>
                <td><%= evenement.getClubId() %></td>

                <td>
                    <form action="${pageContext.request.contextPath}/evenements"
                          method="post">

                        <input type="hidden" name="action"
                               value="supprimer">

                        <input type="hidden" name="id"
                               value="<%= evenement.getIdEvenement() %>">

                        <button type="submit">Supprimer</button>
                    </form>

                    <a href="${pageContext.request.contextPath}/evenement-comites?idEvenement=<%= evenement.getIdEvenement() %>">
                        Gérer les comités
                    </a>
                </td>
            </tr>

            <%
                    }
                } else {
            %>
                <tr>
                    <td colspan="8">Aucun événement trouvé.</td>
                </tr>
            <%
                }
            %>

        </tbody>
    </table>

</main>

<footer>
    <p>GestionClubs - EST Khénifra - ILR S3</p>
</footer>

</body>
</html>