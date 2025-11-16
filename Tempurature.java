package Lab03;

public class Tempurature {
    //variable 
    double temp;
    String city;

    //constructor
    public Tempurature(String city,double temp){
        this.city = city;
        this.temp = temp;
    }
    
    //methods
    public void Convert(){
        double F = (this.temp *9.0/5) + 32;
        System.out.println("City: " + this.city + "\nCelsius: " +  this.temp + "\nFehrenheit: " + F);
    }

}
