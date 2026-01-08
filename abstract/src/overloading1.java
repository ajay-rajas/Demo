class addition{
    void add(int a ,int b){
        System.out.println("The sum of "+a+" and "+b+" is :"+(a+b));
    }
    void add  (int a,int b, int c){
        System.out.println("The sum of "+a+","+b+" and "+c+" is :"+(a+b+c));
    }
}
public class overloading1{
    public static void main (String[] args){
        addition a=new addition();
        a.add(200,99933);
        a.add(24455,3534545,54554);
    }
}