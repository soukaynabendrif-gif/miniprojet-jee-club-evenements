<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Gestion des Clubs</title>
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<header>
    <h1>Gestion des Clubs</h1>
    <p>Ajouter et gérer les clubs étudiants</p>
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

    <h2>Ajouter un club</h2>

    <form action="${pageContext.request.contextPath}/clubs"
          method="post">

        <input type="hidden" name="action" value="ajouter">

        <label>Nom du club :</label>
        <input type="text" name="nom" required>

        <label>Description :</label>
        <textarea name="description" rows="4"></textarea>

        <label>Date de création :</label>
        <input type="date" name="dateCreation" required>

        <button type="submit">Ajouter le club</button>
    </form>

    <h2>Liste des clubs</h2>

    <table>
        <thead>
            <tr>
                <th>ID</th>
                <th>Nom</th>
                <th>Description</th>
                <th>Date de création</th>
                <th>Action</th>
            </tr>
        </thead>

        <tbody>
            <c:forEach var="club" items="${clubs}">
                <tr>
                    <td>${club.idClub}</td>
                    <td>${club.nom}</td>
                    <td>${club.description}</td>
                    <td>${club.dateCreation}</td>
                    <td>
                        <form action="${pageContext.request.contextPath}/clubs"
                              method="post">
                            <input type="hidden" name="action"
                                   value="supprimer">
                            <input type="hidden" name="id"
                                   value="${club.idClub}">
                            <button type="submit">Supprimer</button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>

</main>

<footer>
    <p>GestionClubs - EST Khénifra - ILR S3</p>
</footer>

</body>
</html>