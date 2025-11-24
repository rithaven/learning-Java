class Car{
    String carName;
    int year;

    void isDriving(){
        System.out.println(carName + " was manufactured in " + year);

    }
    public static void main(String[] args) {
        Car myCar = new Car();

        myCar.carName= "MOVE";
        myCar.year=2012;
        myCar.isDriving();
    }

    }
