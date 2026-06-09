package ir.ac.ut.ece.ie.dynamiccontentserver;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class ArticleRepository {

    private static List<Article> articles = new ArrayList<>();

    public static void addArticle(String title, String abstractText, String content, List<String> references) {
        Article article = new Article(title, abstractText, content, references);
        articles.add(article);

        articles.sort(
            Comparator
                .comparingInt((Article a) -> a.getReferences() == null ? 0 : a.getReferences().size())
                .reversed()
                .thenComparing(Article::getUploadTime, Comparator.reverseOrder())
        );
    }

    public static List<Article> getAllArticles() {
        return articles;
    }
}
