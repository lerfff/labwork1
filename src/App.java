public class App {
    public static void main(String[] args) {
        Car car = new Car(100, 100);  
        Bicycle bike = new Bicycle(20, 50); 
        Airplane plane = new Airplane(800, 3200); 
        Train train = new Train(80, 500); 

        System.out.println(car.name + ": швидкість = " + car.speed +" км/год, дистанція = " + car.distance +" км, час = " + car.calculateTime() + " год");
        System.out.println(bike.name + ": швидкість = " + bike.speed +" км/год, дистанція = " + bike.distance +" км, час = " + bike.calculateTime() + " год");
        System.out.println(plane.name + ": швидкість = " + plane.speed +" км/год, дистанція = " + plane.distance +" км, час = " + plane.calculateTime() + " год");
        System.out.println(train.name + ": швидкість = " + train.speed +" км/год, дистанція = " + train.distance +" км, час = " + train.calculateTime() + " год");
    }
}

class Car {
    String name;
    double speed;
    double distance;  

    Car(double speed, double distance) {
        this.name = "Автомобіль";
        this.speed = speed;
        this.distance = distance;
    }

    double calculateTime() {
        return distance / speed;
    }
}

class Bicycle {
    String name;
    double speed;
    double distance;

    Bicycle(double speed, double distance) {
        this.name = "Велосипед";
        this.speed = speed;
        this.distance = distance;
    }

    double calculateTime() {
        return distance / speed;
    }
}
class Airplane {
    String name;
    double speed;
    double distance;

    Airplane(double speed, double distance) {
        this.name = "Літак";
        this.speed = speed;
        this.distance = distance;
    }

    double calculateTime() {
        return distance / speed;
    }
}

class Train {
    String name;
    double speed;
    double distance;

    Train(double speed, double distance) {
        this.name = "Потяг";
        this.speed = speed;
        this.distance = distance;
    }

    double calculateTime() {
        return distance / speed;
    }
}

