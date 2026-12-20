package org.skypro.skyshop.search;

public interface Searchable {

    String getSearchTerm();
    String getType();
    String getName();

    String toString();

    default void getStringRepresentation() {
        System.out.println(getName() + "-" + getType());
    }
}
