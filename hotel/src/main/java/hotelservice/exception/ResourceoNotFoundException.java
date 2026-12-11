package hotelservice.exception;

public class ResourceoNotFoundException extends RuntimeException {

    public ResourceoNotFoundException(String s) {
        super(s);
    }

    public ResourceoNotFoundException(){
        super("ResourceNot found");

    }

}
