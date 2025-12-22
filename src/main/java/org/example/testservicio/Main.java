package org.example.testservicio;

public class Main {
    public static void main(String[] args) {


        TestService service = new TestServiceImpl();
        TestController controller = new TestController(service);


        System.out.println(controller.get(1));
        System.out.println(controller.post("Hola"));
        System.out.println(controller.put(1, "Nuevo dato"));
        System.out.println(controller.delete(1));
    }
}
