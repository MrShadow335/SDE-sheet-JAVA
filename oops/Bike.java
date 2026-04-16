abstract class Vechile{
    abstract void start();
}
class Car extends Vechile{
    @Override
    void start(){
        System.out.println("Car Started..");
    }

}
class Bike extends Vechile{
    @Override
    void start(){
        System.out.println("Bike Started..");
    }
    public static void main(String args[]){
        Bike b1 = new Bike();
        b1.start();
        Car c1 = new Car();
        c1.start();
    }
}