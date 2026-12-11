<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<%@ page import="java.util.List" %>
<%@ page import="model.Evenement" %>
<%@ page import="model.Comite" %>
<%@ page import="model.EvenementComite" %>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Comités des Événements</title>
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<header>
    <h1>Comités des Événements</h1>
    <p>Associer les comités aux événements</p>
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

    <h2>Associer un comité à un événement</h2>

    <form action="${pageContext.request.contextPath}/evenement-comites"
          method="post">

        <input type="hidden" name="action" value="ajouter">

        <label>Événement :</label>

        <select name="idEvenement" required>
            <option value="">Choisir un événement</option>

            <%
                List<Evenement> evenements =
                    (List<Evenement>) request.getAttribute("evenements");

                if (evenements != null) {
                    for (Evenement evenement : evenements) {
            %>

                <option value="<%= evenement.getIdEvenement() %>">
                    <%= evenement.getTitre() %>
                </option>

            <%
                    }
                }
            %>
        </select>

        <label>Comité :</label>

        <select name="idComite" required>
            <option value="">Choisir un comité</option>

            <%
                List<Comite> comites =
                    (List<Comite>) request.getAttribute("comites");

                if (comites != null) {
                    for (Comite comite : comites) {
            %>

                <option value="<%= comite.getIdComite() %>">
                    <%= comite.getNom() %>
                </option>

            <%
                    }
                }
            %>
        </select>

        <label>Rôle / Mission :</label>

        <input type="text"
               name="roleMission"
               placeholder="Exemple : Organisation, Communication"
               required>

        <button type="submit">Associer le comité</button>

    </form>

    <h2>Liste des associations</h2>

    <table>
        <thead>
            <tr>
                <th>ID Événement</th>
                <th>ID Comité</th>
                <th>Rôle / Mission</th>
                <th>Action</th>
            </tr>
        </thead>

        <tbody>

            <%
                List<EvenementComite> associations =
                    (List<EvenementComite>) request.getAttribute("evenementComites");

                if (associations != null && !associations.isEmpty()) {
                    for (EvenementComite ec : associations) {
            %>

                <tr>
                    <td><%= ec.getIdEvenement() %></td>
                    <td><%= ec.getIdComite() %></td>
                    <td><%= ec.getRoleMission() %></td>

                    <td>
                        <form action="${pageContext.request.contextPath}/evenement-comites"
                              method="post">

                            <input type="hidden"
                                   name="action"
                                   value="supprimer">

                            <input type="hidden"
                                   name="idEvenement"
                                   value="<%= ec.getIdEvenement() %>">

                            <input type="hidden"
                                   name="idComite"
                                   value="<%= ec.getIdComite() %>">

                            <button type="submit">Supprimer</button>
                        </form>
                    </td>
                </tr>

            <%
                    }
                } else {
            %>

                <tr>
                    <td colspan="4">Aucune association trouvée.</td>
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