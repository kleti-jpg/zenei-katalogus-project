package kivetel;

public class ErvenytelenKiadvanyException extends RuntimeException{
    public ErvenytelenKiadvanyException(String uzenet){
        super(uzenet);
    }
}
