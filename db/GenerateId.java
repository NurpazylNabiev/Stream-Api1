package db;

public class GenerateId {
    private static Long id = 0L;

    public static Long generateId(){
        return ++id;
    }
}
