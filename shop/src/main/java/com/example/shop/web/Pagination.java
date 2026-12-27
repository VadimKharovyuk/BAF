package com.example.shop.web;

import java.util.ArrayList;
import java.util.List;
import java.util.TreeSet;

// Какие номера страниц показать: 1 … 4 5 6 … 100
final class Pagination {

    private Pagination() {
    }

    // Номера с нуля; null означает пропуск «…».
    // Всегда есть первая, последняя, текущая и соседние с ней
    static List<Integer> numbers(int current, int totalPages) {
        TreeSet<Integer> shown = new TreeSet<>();
        for (int page : new int[]{0, current - 1, current, current + 1, totalPages - 1}) {
            if (page >= 0 && page < totalPages) {
                shown.add(page);
            }
        }
        List<Integer> result = new ArrayList<>();
        int previous = -1;
        for (int page : shown) {
            if (page - previous == 2) {
                result.add(page - 1); // вместо «…» ради одной страницы показываем её номер
            } else if (page - previous > 2) {
                result.add(null);
            }
            result.add(page);
            previous = page;
        }
        return result;
    }
}
