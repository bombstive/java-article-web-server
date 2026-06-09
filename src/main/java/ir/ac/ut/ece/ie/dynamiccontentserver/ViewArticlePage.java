package ir.ac.ut.ece.ie.dynamiccontentserver;

import java.util.List;
import java.util.Map;

public class ViewArticlePage {

    public byte[] pageBody() {

        Map<String, String[]> params = RequestContext.getParameters();
        String title = getParam(params, "title");

        Article target = null;

        List<Article> articles = ArticleRepository.getAllArticles();

        for (Article a : articles) {
            if (a.getTitle().equalsIgnoreCase(title)) {
                target = a;
                break;
            }
        }

        StringBuilder html = new StringBuilder();

        html.append("<html>");
        html.append("<head>");
        html.append("<title>Article View Page</title>");

        html.append("<style>");

        html.append("body{font-family:Arial;margin:0;background:#f5f5f5;}");

        html.append("#top{background:black;color:white;text-align:center;padding:15px;}");

        html.append("#menu{background:#eeeeee;width:200px;float:left;height:100vh;padding:20px;}");
        html.append("#menu a{display:block;margin-bottom:10px;font-weight:bold;text-decoration:none;color:black;}");

        html.append("#main{margin-left:220px;padding:40px;}");

        html.append(".title{font-size:32px;font-weight:bold;text-align:center;margin-bottom:30px;}");

        html.append(".section{margin-bottom:30px;}");

        html.append(".section h2{border-bottom:2px solid #ccc;padding-bottom:5px;}");

        html.append(".content{line-height:1.7;font-size:16px;}");

        html.append(".refs a{display:block;margin-top:5px;color:blue;text-decoration:none;}");

        html.append("</style>");

        html.append("</head>");
        html.append("<body>");

        html.append("<div id='top'><h1>Article View Page</h1></div>");

        html.append("<div id='menu'>");
        html.append("<a href='HomePage'>Home Page</a>");
        html.append("<a href='AddArticlePage'>Add Article</a>");
        html.append("</div>");

        html.append("<div id='main'>");

        if (target == null) {

            html.append("<h2>Article not found</h2>");

        } else {

            html.append("<div class='title'>" + target.getTitle() + "</div>");

            html.append("<div class='section'>");
            html.append("<h2>Abstract</h2>");
            html.append("<div class='content'>" + target.getAbstractText() + "</div>");
            html.append("</div>");

            html.append("<div class='section'>");
            html.append("<h2>Content</h2>");
            html.append("<div class='content'>" + target.getContent() + "</div>");
            html.append("</div>");

            List<String> refs = target.getReferences();

            if (refs != null && !refs.isEmpty()) {

                html.append("<div class='section'>");
                html.append("<h2>References</h2>");
                html.append("<div class='refs'>");

                for (String r : refs) {
                    html.append("<a href='ViewArticlePage?title=" + r + "'>" + r + "</a>");
                }

                html.append("</div>");
                html.append("</div>");
            }
        }

        html.append("</div>");
        html.append("</body>");
        html.append("</html>");

        return html.toString().getBytes();
    }

    private String getParam(Map<String, String[]> params, String key) {

        if (params != null && params.containsKey(key)) {
            return params.get(key)[0];
        }

        return "";
    }
}
