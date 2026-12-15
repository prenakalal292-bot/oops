interface Parkingcharge {
void calculatecharge();
void displaydetails();

}

abstract class Vehicleparking implements Parkingcharge {
int number;
String type;
int hours;
int charge;

Vehicleparking( int no, String t, int h) 
{
number= no;
type= t;
hours= h;
}

 
public void displaydetails()
{
System.out.println(" number " +number);
System.out.println(" type" +type);
System.out.println(" hours" +hours);
System.out.println("charge " +charge);
}
}


class Twowheeler extends Vehicleparking {
Twowheeler (int no, int h) {
super(no, "two wheeler", h);
}
public void calculatecharge() {
if (hours <=1)
{
charge = 20;
}
else
{
charge = 20+(hours-1)*10;
}
}
}

class Fourwheeler extends Vehicleparking {
Fourwheeler (int no , int h) {
super(no, "four wheeler" , h);

}
public void calculatecharge() {
if (hours <=2)
{
charge = 50;
}
else
{
charge = 100+(hours-2)*30;
}
}
}

public class  Maiin {
public static void main (String[]args)
{
Vehicleparking parking;

parking = new Twowheeler(101, 2);
parking.calculatecharge();
parking.displaydetails();

parking  = new  Fourwheeler(102, 4);
parking.calculatecharge();
parking.displaydetails();
}
}