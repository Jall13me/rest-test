package org.example.testservicio;

public class TestController {
    private TestService testService;


    public TestController(TestService testService) {
        this.testService = testService;
    }



    public String get(int id) {
        return testService.getData(id);
    }



    public String post(String data) {
        return testService.createData(data);
    }



    public String put(int id, String data) {
        return testService.updateData(id, data);
    }



    public boolean delete(int id) {
        return testService.deleteData(id);
    }
}
