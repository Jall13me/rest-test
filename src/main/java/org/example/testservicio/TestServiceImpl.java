package org.example.testservicio;

public class TestServiceImpl implements TestService{
    @Override
    public String getData(int id) {
        return "Dato con id " + id;
    }


    @Override
    public String createData(String data) {
        return "Dato creado: " + data;
    }


    @Override
    public String updateData(int id, String data) {
        return "Dato " + id + " actualizado a " + data;
    }


    @Override
    public boolean deleteData(int id) {
        return true;
    }
}
