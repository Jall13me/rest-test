package org.example.testservicio;


import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;


import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;


@ExtendWith(MockitoExtension.class)
public class TestControllerTest {
    @Mock
    private TestService testService;


    @InjectMocks
    private TestController testController;


    @Test
    void testGet() {

        when(testService.getData(1)).thenReturn("Dato mockeado");



        String result = testController.get(1);



        assertEquals("Dato mockeado", result);
    }


    @Test
    void testPost() {

        when(testService.createData("Hola")).thenReturn("Creado");



        String result = testController.post("Hola");



        assertEquals("Creado", result);
    }


    @Test
    void testPut() {

        when(testService.updateData(1, "Nuevo")).thenReturn("Actualizado");



        String result = testController.put(1, "Nuevo");



        assertEquals("Actualizado", result);
    }


    @Test
    void testDelete() {

        when(testService.deleteData(1)).thenReturn(true);



        boolean result = testController.delete(1);



        assertTrue(result);
    }
}
