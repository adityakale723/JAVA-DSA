package java_8_Features;
public interface MyInterface {

    default void print(){
        System.out.println("This is default method!");
    }
}