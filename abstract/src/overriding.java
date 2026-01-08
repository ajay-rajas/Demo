class animal{
    public void animal(){
        System.out.println("The animals are tasty");
    }
}
class cows extends animal{
    public void cow(){
        System.out.println("Cow give milk and meat and it is tasty also");
    }
}
class goats extends cows{
    public void goat(){
        System.out.println("Goat give milk and meat also");
    }
}
public class overriding {
    public static void main (String[] args){
        goats g =new goats();
        g.animal();
        g.cow();
        g.goat();
    }
}