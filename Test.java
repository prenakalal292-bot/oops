abstract class Energysource
{
int sourceid;
String sourcename;
double energy;
 
Energysource(int id, String name, double en )
{
sourceid = id;
sourcename = name;
energy = en;
}

abstract double
calculateefficiency();

void display() 
{
System.out.println("id" +sourceid);
System.out.println("source name " +sourcename);
System.out.println("energy" +energy);
System.out.println("efficiency : " + calculateefficiency() + "%");
}
}

class Solar extends Energysource {
Solar(int id , String name, double en)
{
super( id, name, en);
}

double calculateefficiency()
{
return (energy/5000)*100;
}
}

class Wind extends Energysource {
Wind ( int id, String name, double en)
{
super(id , name , en);
}
double calculateefficiency()
{
return (energy/8000*100);
}
}

public class Test {
public static void main(String[]args)
{
Energysource source;

source = new Solar(1, "solar", 4000);
source.display();

source = new Wind(2, "wind" , 50000);
source.display();
}
}

