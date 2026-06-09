package ir.ac.ut.ece.ie.dynamiccontentserver;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class HomePage {

    public byte[] pageBody() {

        Map<String, String[]> params = RequestContext.getParameters();
        String[] searchParam = params.get("search");
        String searchText = (searchParam != null && searchParam.length > 0) ? searchParam[0].trim().toLowerCase() : "";

        boolean isSearch = !searchText.isEmpty();

        List<Article> allArticles = ArticleRepository.getAllArticles();
        List<Article> matchedInTitle = new ArrayList<>();
        List<Article> matchedInAbstract = new ArrayList<>();

        if (isSearch) {
            for (Article a : allArticles) {
                String titleLower = a.getTitle().toLowerCase();
                String abstractLower = a.getAbstractText().toLowerCase();

                if (titleLower.contains(searchText)) {
                    matchedInTitle.add(a);
                } else if (abstractLower.contains(searchText)) {
                    matchedInAbstract.add(a);
                }
            }
        }

        StringBuilder html = new StringBuilder();

        html.append("<html>");
        html.append("<head>");
        html.append("<title>Home Page</title>");
        html.append(
            "<style>" +
            "body {font-family: Arial, sans-serif; margin: 0; padding: 0;}" +
            "#top {background-color: black; color: white; text-align: center; padding: 15px;}" +
            "#menu {background-color: #f0f0f0; width: 200px; float: left; height: 100vh; padding: 15px; box-sizing: border-box;}" +
            "#menu a {display: block; color: black; text-decoration: none; margin-bottom: 10px; font-weight: bold;}" +
            "#menu a:hover {color: blue;}" +
            "#main {margin-left: 220px; padding: 20px;}" +
            ".article {border-bottom: 1px solid #ccc; margin-bottom: 15px; padding-bottom: 10px;}" +
            ".article-title {font-size: 20px; font-weight: bold;}" +
            ".article-abstract {font-size: 14px; color: #555; margin-top: 5px;}" +
            ".search-box {margin-bottom: 20px;}" +
            ".search-info {margin-bottom: 20px; font-style: italic;}" +
            "</style>"
        );
        html.append("</head>");
        html.append("<body>");

        // TOP
        html.append("<div id='top'><h1>Home Page</h1></div>");

        // LEFT MENU
        html.append("<div id='menu'>");
        html.append("<a href='AddArticlePage'>Add Article</a>");
        html.append("</div>");

        // MAIN CONTENT
        html.append("<div id='main'>");

        // SEARCH BOX
        html.append("<div class='search-box'>");
        html.append("<form action='HomePage' method='get'>");
        html.append("<input type='text' name='search' placeholder='Search articles...' value='" + escapeHtml(searchText) + "'>");
        html.append("<input type='submit' value='Search'>");
        html.append("</form>");
        html.append("</div>");

        if (isSearch) {
            html.append("<div class='search-info'>");
            html.append("Search Results for: <strong>" + escapeHtml(searchText) + "</strong>");
            html.append("</div>");

            if(matchedInTitle.isEmpty() && matchedInAbstract.isEmpty()) {
                html.append("<p>No articles found matching your search.</p>");
            } else {

                if (!matchedInTitle.isEmpty()) {
                    html.append("<h3>Matches in Titles</h3>");
                    for (Article a : matchedInTitle) {
                        html.append(renderArticle(a));
                    }
                }

                if (!matchedInAbstract.isEmpty()) {
                    html.append("<h3>Matches in Abstracts</h3>");
                    for (Article a : matchedInAbstract) {
                        html.append(renderArticle(a));
                    }
                }
            }

        } else {

            if (allArticles.isEmpty()) {
                html.append("<p>No articles available.</p>");
            } else {
                for (Article a : allArticles) {
                    html.append(renderArticle(a));
                }
            }
        }

        html.append("</div>"); 
        html.append("</body>");
        html.append("</html>");

        return html.toString().getBytes();
    }

    private String renderArticle(Article a) {
        StringBuilder sb = new StringBuilder();
        sb.append("<div class='article'>");
        sb.append("<div class='article-title'>" + escapeHtml(a.getTitle()) + "</div>");
        sb.append("<div class='article-abstract'>" + escapeHtml(a.getAbstractText()) + "</div>");
        sb.append("<a href='ViewArticlePage?title=" + urlEncode(a.getTitle()) + "'>View Article</a>");
        sb.append("</div>");
        return sb.toString();
    }

    private String escapeHtml(String s) {
        if (s == null) return "";
        return s.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#39;");
    }

    private String urlEncode(String s) {
        if (s == null) return "";
        try {
            return java.net.URLEncoder.encode(s, "UTF-8");
        } catch (Exception e) {
            return "";
        }
    }
}
