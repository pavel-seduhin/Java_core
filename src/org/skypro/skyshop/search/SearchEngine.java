package org.skypro.skyshop.search;

import org.skypro.skyshop.exception.BestResultNotFound;

import java.util.*;

public class SearchEngine {

    private List<Searchable> searchable = new LinkedList<>();

    public void add(Searchable item) {
        searchable.add(item);
    }

    public Map<String, String> foundedItems = new TreeMap<>();


    public void search(String searchTerm) {
        Iterator<Searchable> iterator = searchable.iterator();
        while (iterator.hasNext()){
            Searchable item = iterator.next();
            if (item.getSearchTerm().contains(searchTerm)) { foundedItems.put(item.getName(), item.getSearchTerm()); }
        }
    }

    public void printSearchResult(Map<String, String> foundedItems) {
        for (Map.Entry<String, String> result : foundedItems.entrySet()) {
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
