<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Comités des Événements</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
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
            <c:forEach var="evenement" items="${evenements}">
                <option value="${evenement.idEvenement}">
                    ${evenement.titre}
                </option>
            </c:forEach>
        </select>

        <label>Comité :</label>
        <select name="idComite" required>
            <option value="">Choisir un comité</option>
            <c:forEach var="comite" items="${comites}">
                <option value="${comite.idComite}">
                    ${comite.nom}
                </option>
            </c:forEach>
        </select>

        <label>Rôle / Mission :</label>
        <input type="text" name="roleMission"
               placeholder="Exemple : Organisation, Communication">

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
            <c:forEach var="ec" items="${evenementComites}">
                <tr>
                    <td>${ec.idEvenement}</td>
                    <td>${ec.idComite}</td>
                    <td>${ec.roleMission}</td>
                    <td>
                        <form action="${pageContext.request.contextPath}/evenement-comites"
                              method="post">
                            <input type="hidden" name="action" value="supprimer">
                            <input type="hidden" name="idEvenement"
                                   value="${ec.idEvenement}">
                            <input type="hidden" name="idComite"
                                   value="${ec.idComite}">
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