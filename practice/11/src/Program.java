public class Program{

    public static void main(String[] args) {

        Movable obj = new Car();
        System.out.println(obj);
    }

}
interface Movable{

    void move();

}

class Car implements Movable{

    public void move(){

        System.out.println("Едем на машине");
    }

}