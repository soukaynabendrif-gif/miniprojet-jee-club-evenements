<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Gestion des Membres</title>
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<header>
    <h1>Gestion des Membres</h1>
    <p>Gestion des membres des clubs étudiants</p>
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

    <h2>Ajouter un membre</h2>

    <form action="${pageContext.request.contextPath}/membres"
          method="post">

        <input type="hidden" name="action" value="ajouter">

        <label>Nom :</label>
        <input type="text" name="nom" required>

        <label>Prénom :</label>
        <input type="text" name="prenom" required>

        <label>Email :</label>
        <input type="email" name="email" required>

        <label>Téléphone :</label>
        <input type="text" name="telephone">

        <label>Filière :</label>
        <input type="text" name="filiere">

        <button type="submit">Ajouter le membre</button>
    </form>

    <h2>Liste des membres</h2>

    <table>
        <thead>
            <tr>
                <th>ID</th>
                <th>Nom</th>
                <th>Prénom</th>
                <th>Email</th>
                <th>Téléphone</th>
                <th>Filière</th>
                <th>Club</th>
                <th>Actions</th>
            </tr>
        </thead>

        <tbody>
            <c:forEach var="membre" items="${membres}">
                <tr>
                    <td>${membre.idMembre}</td>
                    <td>${membre.nom}</td>
                    <td>${membre.prenom}</td>
                    <td>${membre.email}</td>
                    <td>${membre.telephone}</td>
                    <td>${membre.filiere}</td>
                    <td>${membre.clubId}</td>

                    <td>
                        <form action="${pageContext.request.contextPath}/membres"
                              method="post">
                            <input type="hidden" name="action"
                                   value="supprimer">
                            <input type="hidden" name="id"
                                   value="${membre.idMembre}">
                            <button type="submit">Supprimer</button>
                        </form>

                        <form action="${pageContext.request.contextPath}/membres"
                              method="post">
                            <input type="hidden" name="action"
                                   value="quitter">
                            <input type="hidden" name="id"
                                   value="${membre.idMembre}">
                            <button type="submit">Quitter le club</button>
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