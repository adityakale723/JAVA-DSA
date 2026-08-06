public class ChildOverride extends ParentOverride {
    public static void main(String[] args) {
        ChildOverride co = new ChildOverride();
        co.car();
    }
    @Override
    void car(){
       System.out.print(this.car());
    }
}
