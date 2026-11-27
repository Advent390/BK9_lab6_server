package ua.edu.nuos.bk9_lab6_server.exception;

public class CarNotFoundException extends RuntimeException {

    public CarNotFoundException(Integer id) {
        super("Car with id " + id + " not found");
    }
}
