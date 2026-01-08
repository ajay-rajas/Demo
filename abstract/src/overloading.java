class multiple{
    void multi(int a, int b){
        System.out.println("product of "+a+" and "+b+" ="+(a*b));
    }
    void multi(int a,int b, int c){
        System.out.println("Product of "+a+" ,"+b+" and "+c+" ="+(a*b*c));
    }
}
public class overloading {
    public static void main (String[] args){
        multiple m =new multiple();
        m.multi(23,8);
        m.multi(5,6,7);
    }
}