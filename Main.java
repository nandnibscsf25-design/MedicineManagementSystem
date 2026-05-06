class Car{

private String model;

// construtor
public Car(String model){  
this.model=model;
}

//Getter
public String getModel(){
return model;
}
}
class Person{

private String name;
private Car car; // person has a car

public  Person(String name){
this.name=name;
this.car=null;  // initially no car
}

public void setCar(Car car){ // assigning car
this.car=car;
}

public Car getCar(){
return car;
}

public String getName(){
return name;
}
}
public class Main{
public static void main(String args[]){

Car c1=new Car("honda");

Person p1= new Person("Nandni");

p1.setCar(c1); // assigning car to person 

System.out.println("person name:"+p1.getName());

if(p1.getCar() !=null){

System.out.println("Car model:"+p1.getCar().getModel());  // p1.getCar() returns  reference of car object c1 then it become c1.getModel() which returns honda

}
else {
System.out.println("not assigned car");
}
}
}













