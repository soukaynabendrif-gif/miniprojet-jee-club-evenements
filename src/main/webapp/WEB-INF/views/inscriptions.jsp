<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>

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

    <form action="${pageContext.request.contextPath}/inscriptions" method="post">
        <input type="hidden" name="action" value="ajouter">

        <label>Membre :</label>
        <select name="membreId" required>
            <option value="">Choisir un membre</option>
            <%
                List<?> listeMembres = (List<?>) request.getAttribute("membres");
                if (listeMembres != null) {
                    for (Object item : listeMembres) {
                        pageContext.setAttribute("membre", item);
            %>
                <option value="${membre.idMembre}">${membre.nom} ${membre.prenom}</option>
            <%
                    }
                }
            %>
        </select>

        <label>Événement :</label>
        <select name="evenementId" required>
            <option value="">Choisir un événement</option>
            <%
                List<?> listeEvenements = (List<?>) request.getAttribute("evenements");
                if (listeEvenements != null) {
                    for (Object item : listeEvenements) {
                        pageContext.setAttribute("evenement", item);
            %>
                <option value="${evenement.idEvenement}">${evenement.titre}</option>
            <%
                    }
                }
            %>
        </select>

        <label>Statut :</label>
        <select name="statut" required>
            <option value="EN_ATTENTE">En attente</option>
            <option value="CONFIRMEE">Confirmée</option>
            <option value="ANNULEE">Annulée</option>
        </select>

        <button type="submit">Inscrire le membre</button>
    </form>

    <%
        List<?> listeInscriptions = (List<?>) request.getAttribute("inscriptions");
        int totalInscriptions = (listeInscriptions != null) ? listeInscriptions.size() : 0;
    %>

    <h2>Liste des inscriptions (<%= totalInscriptions %>)</h2>

    <% if (totalInscriptions == 0) { %>
        <p>Aucune inscription enregistrée pour le moment.</p>
    <% } else { %>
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
                <%
                    for (Object item : listeInscriptions) {
                        pageContext.setAttribute("inscription", item);
                %>
                    <tr>
                        <td>${inscription.idInscription}</td>
                        <td>${inscription.dateInscription}</td>
                        <td>${inscription.membreId}</td>
                        <td>${inscription.evenementId}</td>
                        <td>${inscription.statut}</td>
                        <td>
                            <form action="${pageContext.request.contextPath}/inscriptions" method="post"
                                  onsubmit="return confirm('Voulez-vous vraiment supprimer cette inscription ?');">
                                <input type="hidden" name="action" value="supprimer">
                                <input type="hidden" name="id" value="${inscription.idInscription}">
                                <button type="submit">Supprimer</button>
                            </form>
                        </td>
                    </tr>
                <% } %>
            </tbody>
        </table>
    <% } %>

</main>

<footer>
    <p>GestionClubs - EST Khénifra - ILR S3</p>
</footer>

</body>
</html>