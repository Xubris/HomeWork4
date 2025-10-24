public class Main {
    public static void main(String[] args) {
        //Задание№1
        byte age = 27;
        if (age >= 18) {
            System.out.println("Если возраст человека равен " + age + ", то он совершеннолетний.");
        } else {
            System.out.println("Если возраст человека равен " + age + ", то он не достиг човершеннолетия, нужнно немного подождать.");
        }
        //Задание№2
        byte temperature = -3;
        if (temperature > 5) {
            System.out.println("На улице " + temperature + " градусов, можно идти без шапки.");
        }
        if (temperature < 5) {
            System.out.println("На улице " + temperature + " градусов, нужно надеть шапку.");
        }
        //Задание№3
        byte sped=90;
        if (sped>60){
            System.out.println("Если скорость "+sped+", то придеться заплатить штраф.");}
        else {
            System.out.println("Если скорость "+sped+", то можно ездить спокойно.");
        }
        //Задание№4
        byte babyAge=9;
        if (babyAge >=6 && babyAge <=6){
            System.out.println("Если возраст человека равен "+babyAge+", то ему нужно ходить в детский сад.");
        }
        else if (babyAge >=7 && babyAge <=17){
            System.out.println("Если возраст человека равен "+babyAge+", то ему нужно ходить в школу.");
        }
        else if (babyAge >=18 && babyAge <=24){
            System.out.println("Если возраст человека равен "+babyAge+", то ему нужно ходить в университет.");
        }
        else if (babyAge >24){
            System.out.println("Если возраст человека равен "+babyAge+", то ему нужно ходить на работу.");
        }
        //Задание№5
        byte years=15;
        if (years <=5){
            System.out.println("Если возраст ребенка равен "+years+", то ему нельзя кататься на аттракционе.");
        }
        else if (years >5 && years <=14){
            System.out.println("Если возраст ребенка равен "+years+", то ему можно кататься на аттракционе в сопровождение взрослого.");
        }
        else {
            System.out.println("Если возраст ребенка равен "+years+", то ему можно кататься на аттракционе.");
        }
        //Задание№6
        final byte totalSeats=102;
        final byte seats=60;
        final byte standingPlaces=(byte)(totalSeats-seats);
        byte peopleInTheCar=33;
        if (peopleInTheCar<=seats){
            System.out.println("Если в вагоне "+peopleInTheCar+" пассажира, то есть сидячие местаю");
        }
        else if (peopleInTheCar<totalSeats){
            System.out.println("Если в вагоне "+peopleInTheCar+" пассажира, то есть только стоячие места.");
        }
        else if (peopleInTheCar==totalSeats){
            System.out.println("Если в вагоне "+peopleInTheCar+" пассажира, то вагон полностью забит.");
        }
        else {
            System.out.println("Если в вагоне "+peopleInTheCar+" пассажира, то в вагоне нет больше мест.");
        }
        //Задание№7
        byte one=1;
        byte two=2;
        byte three=3;
        if (one>=two && one>=three){
            System.out.println("Наибольшое число:"+one);
        }
        else if (two>=one && two>=three){
            System.out.println("Наибольшое число:"+two);
        }
        else {
            System.out.println("Наибольшое число:"+three);
        }
    }
}