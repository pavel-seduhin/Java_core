package org.skypro.skyshop.article;

import org.skypro.skyshop.search.Searchable;

import java.util.Objects;

public class Article implements Searchable {

    private final String articleName;
    private final String articleText;

    public Article(String articleName, String articleText) {
        this.articleName = articleName;
        this.articleText = articleText;
    }

    @Override
    public String toString() {
        return getName() + ": " +  this.articleText;
    }

    @Override
    public String getSearchTerm() {return (this.articleName + " " + this.articleText); }

    @Override
    public String getName() {
        return this.articleName;
    }
    @Override
    public String getType() {
        return "ARTICLE";
    }

    @Override
    public void getStringRepresentation() {
        System.out.println(getName() + " " + this.articleText);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Article article = (Article) o;
        return Objects.equals(articleName, article.articleName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(articleName);
    }
}
