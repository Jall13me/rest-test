package org.example.testservicio;

public interface TestService {
    String getData(int id);
    String createData(String data);
    String updateData(int id, String data);
    boolean deleteData(int id);
}
