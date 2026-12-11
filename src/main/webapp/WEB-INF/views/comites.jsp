<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List, model.Club, model.Comite" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Gestion des Comités</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <header>
        <h1>Gestion des Comités</h1>
        <p>Organisation des comités des clubs étudiants</p>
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
        <h2>Ajouter un comité</h2>
        <form action="${pageContext.request.contextPath}/comites" method="post">
            <input type="hidden" name="action" value="ajouter">

            <label>Nom du comité :</label>
            <input type="text" name="nom" required>

            <label>Description :</label>
            <textarea name="description" rows="4"></textarea>

            <label>Club :</label>
            <select name="clubId" required>
                <option value="">Choisir un club</option>
                <%
                    List<Club> clubs = (List<Club>) request.getAttribute("clubs");
                    if (clubs != null) {
                        for (Club club : clubs) {
                            request.setAttribute("clubCourant", club);
                %>
                <option value="${clubCourant.idClub}">${clubCourant.nom}</option>
                <%
                        }
                    }
                %>
            </select>

            <button type="submit">Ajouter le comité</button>
        </form>

        <h2>Liste des comités</h2>
        <table>
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Nom</th>
                    <th>Description</th>
                    <th>ID Club</th>
                    <th>Action</th>
                </tr>
            </thead>
            <tbody>
                <%
                    List<Comite> comites = (List<Comite>) request.getAttribute("comites");
                    if (comites != null) {
                        for (Comite comite : comites) {
                            request.setAttribute("comiteCourant", comite);
                %>
                <tr>
                    <td>${comiteCourant.idComite}</td>
                    <td>${comiteCourant.nom}</td>
                    <td>${comiteCourant.description}</td>
                    <td>${comiteCourant.clubId}</td>
                    <td>
                        <form action="${pageContext.request.contextPath}/comites" method="post">
                            <input type="hidden" name="action" value="supprimer">
                            <input type="hidden" name="id" value="${comiteCourant.idComite}">
                            <button type="submit">Supprimer</button>
                        </form>
                    </td>
                </tr>
                <%
                        }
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