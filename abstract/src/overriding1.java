class vehicle{
    void type(){
        System.out.println("The vehicle has different types");
    }
}
class Cars extends vehicle {
    void Car  (){
        System.out.println("The maruti is famous for cars");
    }
}
class Bikes extends vehicle{
    void Bike(){
        System.out.println("The yamaha was famous for bikes");
    }
}
class Cycle extends Bikes{
    void cycle (){
        System.out.println("Cycle is a fuel free version of bike");
    }
}
public class overriding1 {
    public static void main (String[] args){
        Cycle a =new Cycle();
        Cars c =new Cars();
        a.type();
        a.cycle();
        a.Bike();
        c.Car();
        c.type();
    }
}