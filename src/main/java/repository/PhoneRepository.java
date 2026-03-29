package repository;

import model.SearchResult;

import java.util.ArrayList;
import java.util.List;

public class PhoneRepository {

    public List<SearchResult> getAllEmployees() {

        List<SearchResult> list = new ArrayList<>();

        list.add(new SearchResult(101, "John", "Doe", "9880200345", "IT"));
        list.add(new SearchResult(102, "Jane", "Smith", "9123456780", "HR"));
        list.add(new SearchResult(103, "Raj", "Kumar", "9988776655", "Finance"));

        return list;
    }

}
