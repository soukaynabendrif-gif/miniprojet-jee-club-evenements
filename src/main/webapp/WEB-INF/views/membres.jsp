<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Gestion des Membres</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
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

    <form action="${pageContext.request.contextPath}/membres" method="post">
        <input type="hidden" name="action" value="ajouter">

        <label>Nom :</label>
        <input type="text" name="nom" placeholder="Entrez le nom" required>

        <label>Prénom :</label>
        <input type="text" name="prenom" placeholder="Entrez le prénom" required>

        <label>Email :</label>
        <input type="email" name="email" placeholder="exemple@etu.ma" required>

        <label>Téléphone :</label>
        <input type="text" name="telephone" placeholder="06XXXXXXXX">

        <label>Filière :</label>
        <input type="text" name="filiere" placeholder="Ex: GLR / ILR">

        <button type="submit">Ajouter le membre</button>
    </form>

    <%
        List<?> listeMembres = (List<?>) request.getAttribute("membres");
        int totalMembres = (listeMembres != null) ? listeMembres.size() : 0;
    %>

    <h2>Liste des membres (<%= totalMembres %>)</h2>

    <% if (totalMembres == 0) { %>
        <p>Aucun membre enregistré pour le moment.</p>
    <% } else { %>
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
                <% for (Object item : listeMembres) {
                       pageContext.setAttribute("membre", item);
                %>
                    <tr>
                        <td>${membre.idMembre}</td>
                        <td>${membre.nom}</td>
                        <td>${membre.prenom}</td>
                        <td>${membre.email}</td>
                        <td>${empty membre.telephone ? '-' : membre.telephone}</td>
                        <td>${empty membre.filiere ? '-' : membre.filiere}</td>
                        <td>${empty membre.clubId ? 'Aucun club' : membre.clubId}</td>
                        <td>
                            <form action="${pageContext.request.contextPath}/membres" method="post"
                                  onsubmit="return confirm('Voulez-vous vraiment supprimer ce membre ?');">
                                <input type="hidden" name="action" value="supprimer">
                                <input type="hidden" name="id" value="${membre.idMembre}">
                                <button type="submit">Supprimer</button>
                            </form>

                            <form action="${pageContext.request.contextPath}/membres" method="post"
                                  onsubmit="return confirm('Confirmer le retrait de ce membre du club ?');">
                                <input type="hidden" name="action" value="quitter">
                                <input type="hidden" name="id" value="${membre.idMembre}">
                                <button type="submit">Quitter le club</button>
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