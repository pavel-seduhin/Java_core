package org.skypro.skyshop.search;

import org.skypro.skyshop.exception.BestResultNotFound;
import org.skypro.skyshop.product.Product;

import java.util.*;
import java.util.function.Supplier;
import java.util.stream.Collectors;

public class SearchEngine {

    private Set<Searchable> searchable = new HashSet<>();

    public void add(Searchable item) {
        searchable.add(item);
    }

    public Set<Searchable> foundedItems = new TreeSet<>(new SearchableComparator()) ;

    public void search(String searchPhrase) {
        foundedItems = searchable.stream()
                .filter(item ->  item.getSearchTerm().contains(searchPhrase))
                .collect(Collectors.toCollection(() -> new TreeSet<>(new SearchableComparator())));
    }

    public void printSearchResult(Set<Searchable> foundedItems) {
        for (Searchable result : foundedItems) {
                System.out.println(result);
        }
    }

    public Searchable searchBestResult(String search) throws BestResultNotFound {
        Searchable bestResult = null;
        int maxQty = 0;
        for (Searchable item : searchable) {
            int searchIndex = 0;
            int index = 0;
            int qty = 0;

            while (searchIndex != -1) {
                searchIndex = item.getSearchTerm().toLowerCase().indexOf(search.toLowerCase(), index);
                index = searchIndex + search.length();
                if (index >= search.length()) {
                    qty++;
                }
            }
            if (qty > maxQty) {
                maxQty = qty;
                bestResult = item;
            }
        }

        if (bestResult == null) {
            throw new BestResultNotFound("Поиск не принёс результата");
        }
        return bestResult;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        SearchEngine that = (SearchEngine) o;
        return Objects.equals(foundedItems, that.foundedItems);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(foundedItems);
    }
}