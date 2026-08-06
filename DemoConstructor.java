public class DemoConstructor {

    int age;
    public static void main(String[] args) {
        DemoConstructor dm = new DemoConstructor();
        
    }
    DemoConstructor(){
       this(10);
    }

    DemoConstructor(int age){
        this.age= age;
        System.out.println(age);
    }

}
