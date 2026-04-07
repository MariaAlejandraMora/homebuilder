package structures;

public interface Iterable <E>{

    public default Iterator<E> iterator(){
        return null ;
    }
}
