package service;

import formatter.FormatterFactory;
import formatter.IphoneFormatter;
import model.SearchResult;
import repository.PhoneRepository;

import java.util.ArrayList;
import java.util.List;

public class PhoneBookService {

    private PhoneRepository repository = new PhoneRepository();

    public List<SearchResult> search(String search, String country) {

        if (search == null) {
            throw new RuntimeException("Search input cannot be null");
        }

        List<SearchResult> list = repository.getAllEmployees();
        List<SearchResult> result = new ArrayList<>();

        for (SearchResult emp : list) {

            if (String.valueOf(emp.getEmpId()).equals(search) ||
                    emp.getPhone().equals(search) ||
                    emp.getFirstName().toLowerCase().contains(search.toLowerCase()) ||
                    emp.getLastName().toLowerCase().contains(search.toLowerCase()) ||
                    emp.getDepartment().toLowerCase().contains(search.toLowerCase())) {

                IphoneFormatter formatter = FormatterFactory.getFormatter(country);

                // Create new object (avoid modifying original)
                SearchResult formattedEmp = new SearchResult(
                        emp.getEmpId(),
                        emp.getFirstName(),
                        emp.getLastName(),
                        formatter.format(emp.getPhone()),
                        emp.getDepartment()
                );

                result.add(formattedEmp);
            }
        }

        return result;
    }


}
