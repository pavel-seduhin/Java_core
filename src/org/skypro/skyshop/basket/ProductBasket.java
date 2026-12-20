package org.skypro.skyshop.basket;

import org.skypro.skyshop.product.Product;
import java.util.*;

public class ProductBasket {
    private Map<String, List<Product>> productBasket = new HashMap<>();


    public void addProductToBasket(Product product) {
        productBasket.computeIfAbsent(product.getName(), k -> new ArrayList<>()).add(product);
    }

    public int calculateBasketPrice() {
        int basketPrice = 0;
        for (List<Product> productList : productBasket.values()){
            Iterator<Product> iterator = productList.iterator();
            while (iterator.hasNext()) {
                Product item = iterator.next();
                basketPrice += item.getProductPrice();
            }
        }
        return basketPrice;
    }

    private boolean isBasketEmpty() { return productBasket.isEmpty(); }

    public void printBasketContents() {
        int specialProducts = 0;
        if (isBasketEmpty()) {
            System.out.println("В корзине пусто");
        } else {
            for (List<Product> productList : productBasket.values()) {
                for (Product product : productList) {
                    if (product == null) {
                        break;
                    }
                    if (product.isSpecial()) {
                        specialProducts++;
                    }
                    System.out.println(product);
                }

            }
            System.out.println("Итого: " + calculateBasketPrice());
            System.out.println("Специальных товаров: " + specialProducts);
        }
    }

    public boolean searchProductInBasket(String itemName) {
        if (isBasketEmpty()) {
            return false;
        } else {
            return productBasket.containsKey(itemName);
        }
    }

    public void makeBasketEmpty() {
        productBasket.clear();
    }

    public Map<String, List<Product>> removedProducts = new TreeMap<>();

    public void removeProduct(String name) {
        int removedProductsCount = 0;
        if (productBasket.containsKey(name)) {
            removedProducts.put(name, productBasket.get(name));
            productBasket.remove(name);
            removedProductsCount++;
        }
        if (removedProductsCount == 0) {
            System.out.println("Такого продукта нет в корзине");
        }
    }

    public void printRemovedProducts(Map<String, List<Product>> removedProducts) {
        if (removedProducts.isEmpty()) {
            System.out.println("Список удалённых продуктов пуст");
        } else {
            for (Map.Entry<String, List<Product>> product: removedProducts.entrySet()) {
                System.out.println(product.getValue());
            }
        }
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        ProductBasket that = (ProductBasket) o;
        return Objects.equals(productBasket, that.productBasket);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(productBasket);
    }
}