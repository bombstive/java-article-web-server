package ir.ac.ut.ece.ie.dynamiccontentserver;

import java.util.List;

public class AddArticlePage {

    public byte[] pageBody() {

        List<Article> articles = ArticleRepository.getAllArticles();
        StringBuilder html = new StringBuilder();

        html.append("<html>");
        html.append("<head>");
        html.append("<title>Add Article</title>");

        html.append("<style>"
            + "body {font-family: Arial; margin:0; padding:0;}"
            + "#top {background:black; color:white; text-align:center; padding:15px;}"
            + "#menu {background:#f0f0f0; width:200px; float:left; height:100vh; padding:15px;}"
            + "#menu a {display:block; margin-bottom:10px; font-weight:bold; text-decoration:none; color:black;}"
            + "#main {margin-left:220px; padding:20px;}"
            + "input, textarea {width:400px; margin-bottom:10px;}"
            + "</style>");

        html.append("<script>"
            + "function validateForm() {"
            + "  var t = document.forms['f']['title'].value;"
            + "  var a = document.forms['f']['abstractText'].value;"
            + "  var c = document.forms['f']['content'].value;"
            + "  if (t=='' || a=='' || c=='') {"
            + "    alert('Title, Abstract, and Content are required.');"
            + "    return false;"
            + "  }"
            + "  return true;"
            + "}"
            + "</script>");

        html.append("</head>");
        html.append("<body>");

        html.append("<div id='top'><h1>Add Article</h1></div>");

        html.append("<div id='menu'>");
        html.append("<a href='HomePage'>Home Page</a>");
        html.append("</div>");

        html.append("<div id='main'>");
        html.append("<h2>Add New Article</h2>");

        html.append("<form name='f' action='AddArticleResultPage' method='get' onsubmit='return validateForm()'>");

        html.append("Title:<br>");
        html.append("<input type='text' name='title'><br>");

        html.append("Abstract:<br>");
        html.append("<textarea name='abstractText'></textarea><br>");

        html.append("Content:<br>");
        html.append("<textarea name='content'></textarea><br>");

        html.append("<h3>References:</h3>");
        if (articles.isEmpty()) {
            html.append("<p>No existing articles.</p>");
        } else {
            for (Article a : articles) {
                String safeTitle = a.getTitle().replace("\"", "&quot;");
                html.append("<input type='checkbox' name='refs' value=\"" + safeTitle + "\"> "
                        + a.getTitle() + "<br>");
            }
        }

        html.append("<br><input type='submit' value='Add Article'>");
        html.append("</form>");
        html.append("</div></body></html>");

        return html.toString().getBytes();
    }
}
