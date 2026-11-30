<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Gestion des Inscriptions</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<header>
    <h1>Gestion des Inscriptions</h1>
    <p>Inscription des membres aux événements</p>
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

    <h2>Nouvelle inscription</h2>

    <form action="${pageContext.request.contextPath}/inscriptions"
          method="post">

        <input type="hidden" name="action" value="ajouter">

        <label>Membre :</label>
        <select name="membreId" required>
            <option value="">Choisir un membre</option>
            <c:forEach var="membre" items="${membres}">
                <option value="${membre.idMembre}">
                    ${membre.nom} ${membre.prenom}
                </option>
            </c:forEach>
        </select>

        <label>Événement :</label>
        <select name="evenementId" required>
            <option value="">Choisir un événement</option>
            <c:forEach var="evenement" items="${evenements}">
                <option value="${evenement.idEvenement}">
                    ${evenement.titre}
                </option>
            </c:forEach>
        </select>

        <label>Statut :</label>
        <select name="statut" required>
            <option value="EN_ATTENTE">En attente</option>
            <option value="CONFIRMEE">Confirmée</option>
            <option value="ANNULEE">Annulée</option>
        </select>

        <button type="submit">Inscrire le membre</button>
    </form>

    <h2>Liste des inscriptions</h2>

    <table>
        <thead>
            <tr>
                <th>ID</th>
                <th>Date d'inscription</th>
                <th>ID Membre</th>
                <th>ID Événement</th>
                <th>Statut</th>
                <th>Action</th>
            </tr>
        </thead>

        <tbody>
            <c:forEach var="inscription" items="${inscriptions}">
                <tr>
                    <td>${inscription.idInscription}</td>
                    <td>${inscription.dateInscription}</td>
                    <td>${inscription.membreId}</td>
                    <td>${inscription.evenementId}</td>
                    <td>${inscription.statut}</td>
                    <td>
                        <form action="${pageContext.request.contextPath}/inscriptions"
                              method="post">
                            <input type="hidden" name="action" value="supprimer">
                            <input type="hidden" name="id"
                                   value="${inscription.idInscription}">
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