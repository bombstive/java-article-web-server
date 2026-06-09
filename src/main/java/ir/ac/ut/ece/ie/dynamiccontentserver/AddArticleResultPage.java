package ir.ac.ut.ece.ie.dynamiccontentserver;

import java.util.Map;
import java.util.List;
import java.util.ArrayList;

public class AddArticleResultPage {

    public byte[] pageBody() {

        Map<String, String[]> params = RequestContext.getParameters();

        String title = getParam(params, "title");
        String summary = getParam(params, "abstractText");
        String content = getParam(params, "content");

        String message;

        if (title.isEmpty() || summary.isEmpty() || content.isEmpty()) {
            message = "<h2 style='color: #B22222;'>All fields must be filled!</h2>";
        } else if (titleExists(title)) {
            message = "<h2 style='color: #B22222;'>This title already exists!</h2>";
        } else {
            List<String> references = new ArrayList<>();
            if (params != null && params.containsKey("refs")) {
                String[] refs = params.get("refs");
                for (String r : refs) {
                    references.add(r.trim());
                }
            }

            ArticleRepository.addArticle(title, summary, content, references);

            message = "<h2 style='color: #2E8B57;'>Article added successfully!</h2>";
        }

        StringBuilder html = new StringBuilder();

        html.append("<html>");
        html.append("<head>");
        html.append("<title>Add Article Result</title>");
        html.append("<style>");
        html.append("body { margin:0; font-family: Arial, sans-serif; background-color: #f9f9f9; }");
        html.append("#top { background-color: #222; color: white; padding: 15px; text-align: center; font-size: 24px; font-weight: bold; }");
        html.append("#content { display: flex; flex-direction: column; justify-content: center; align-items: center; height: 80vh; text-align: center; }");
        html.append("a { margin-top: 20px; text-decoration: none; background-color: #007BFF; color: white; padding: 10px 20px; border-radius: 5px; font-weight: bold; }");
        html.append("a:hover { background-color: #0056b3; }");
        html.append("</style>");
        html.append("</head>");
        html.append("<body>");

        // Header
        html.append("<div id='top'>Add Article Result</div>");

        // Content area with message and link centered
        html.append("<div id='content'>");
        html.append(message);
        html.append("<a href='HomePage'>Back to Home</a>");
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

    private boolean titleExists(String title) {
        List<Article> articles = ArticleRepository.getAllArticles();
        for (Article article : articles) {
            if (article.getTitle().equalsIgnoreCase(title)) {
                return true;
            }
        }
        return false;
    }
}
