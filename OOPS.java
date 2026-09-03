public class OOPS {
    public static void main(String args[]){
        // Pen p1 = new Pen();
        // p1.setcolor("blue");
       
        // p1.settip(5);
        // p1.color = "yellow";
        // System.out.println(p1.color + "  " + p1.tip);

        // BankAccount myAcc= new BankAccounf();
        // myAcc.username="prem";
        // // myAcc.passward="abcdej";
        // myAcc.setPassword("abcdej");


        // Pen p2 = new Pen();
        // p2.setcolor("blue");
        // System.out.println(p2.getcolor());
        // p2.settip(5);
        // System.out.println(p2.gettip());
        // p2.setcolor("pink");
        // System.out.println(p2.getcolor());

        // Student s1 = new Student();
        // Student s2 = new Student("prem");
        // Student s3 = new Student(123);

        // Student s1 = new Student();
        // s1.name = "prem";
        // s1.rollno = 31;
        // s1.password = "abc";
        // s1.marks[0] = 80;
        // s1.marks[1]= 90;
        // s1.marks[2] = 80;
        // s1.marks[2] = 100;
        // for(int i=0; i<3; i++){
        //     System.out.println("s1"+s1.marks[i]);
        // }

        // Student s2 = new Student(s1);
        //     s1.marks[2]=100;
        //     for(int i=0; i<3; i++){
        //         System.out.println(s2.marks[i]);
        //     }
        
        // INHERITANCE

        // Fish shark = new Fish();
        // shark.eat();


        // Mammals dolphin = new Mammals();
        // dolphin.eat();
        // dolphin.swim();
        // dolphin.egg();

        // Calculator calc = new Calculator();
        
        // System.out.println(calc.sum(4,5,6));


        // Deer lion = new Deer();
        // lion.eat();


        //ABSTRACTION   

        // Horse h = new Horse();
        // h.eat();
        // h.walk();
        // System.out.println(h.changecolor);

        // Chicken c = new Chicken();
        // c.eat();
        // c.walk();

        // Mushtang horse = new Mushtang();


        //INTERFACES
        // Queen q = new Queen();
        // q.moves();
        // King k = new King();
        // k.moves();

        //STATIC
        // Student s1 = new Student();
        // s1.schoolname = "pr";

        // Student s2 = new Student();
        // System.out.println(s2.schoolname);


        Complex c1 = new Complex(2,3);
        Complex c2 = new Complex(4,5);

        Complex result1 = Complex.sum(c1, c2);
        Complex result2 = Complex.diff(c1,c2);
        Complex result3 = Complex.mul(c1,c2);

        result1.print();
        result2.print();
        result3.print();
        

        

    }
    
}

class Complex{
    int real;
    int img;

    Complex(int r, int m){
        this.real = r;
        img = m;
    }

    static Complex sum(Complex c1,Complex c2 ){
        Complex c3 = new Complex(0,0);
        c3.real = c1.real + c2.real;
        c3.img = c1.img + c2.img;
        return c3;
        
    }
    static Complex diff(Complex c1, Complex c2){
        Complex c3 = new Complex(0,0);
        c3.real = c1.real - c2.real;
        c3.img = c1.img - c2.img;
        return c3;
    }

    static Complex mul(Complex c1, Complex c2){
        Complex c3 = new Complex(0,0);
        c3.real = (c1.real * c2.real)-(c1.img * c2.img);
        c3.img = (c1.real * c2.img )+(c2.real * c1.img);
        return c3;
    }

    void print(){
        System.out.println(real +"  " +img+"i");
    }
}
// class Pen{
//     String color;
//     int tip;
     
//     void setcolor(String newcolor){
//         color = newcolor;
//     }

//     void settip(int newtip){
//         tip=newtip;
//     }
// }



// class BankAccount{
//     public String username;
//     private String password;
//     public void setPassword(String pwd){
//         password = pwd;
//     }
// }


// class Pen{
//     private String color;
//     private int tip;

//     String getcolor(){
//         return this.color; // this refers to this value if the properties have same name
//     }

//     int gettip(){
//         return this.tip;
//     }

//     void setcolor(String newcolor){
//         color = newcolor;
//     }

//     void settip(int tip){
//         this.tip=tip;
//     }
// }
 
  



// class Student{
//     String name;
//     int rollno;
//     String password;
//     int marks[] ;

//     Student(){
//         marks = new int[3];
//     }

      // shallow copy constructor
    // Student(Student s1) {    //copy constructor
    //     marks = new int[3];
    //     this.name = s1.name;
    //     this.rollno = s1.rollno;
    //     this.marks = s1.marks;
    // }

    // deep copy constructor
    // Student(Student s1){
    //     marks = new int[3];
    //     this.name = s1.name;
    //     this.rollno = s1.rollno;
    //     for(int i=0; i<marks.length; i++){
    //         this.marks[i]=s1.marks[i];
    //     }

    // }

    // Student(){
    //     System.out.println("constructor is called");
    // }
    // Student(String name){
    //     this.name = name;
    // }

    // Student(int rollno){
    //     this.rollno = rollno;
    // }
// }



//INHERITANCE
//base class/ parent class
// class Animals{
//     String color;
//     void eat(){
//         System.out.print("eats");
//     }

//     void breathes(){
//         System.out.print("breathes");
//     }
// }

// //dervied / child class
// class Fish extends Animals{
//     int fins;
//     void swim(){
//         System.out.print("swims in water");
//     }

// }

// class Mammals extends Fish{
//     void egg(){
//         System.out.println("doesnt lay eggs");
//     }
// }


//POLYMORPHISM

//overloading

// class Calculator{
//     int sum(int a, int b){
//         return a + b;
//     }
//     float sum(float a, float b){
//         return a + b;
//     }

//     int sum(int a, int b, int c){
//         return a+b+c;
//     }
// }

//overriding

// class Animal{
//     void eat(){
//         System.out.println("eats everything");
//     }
// }

// class Deer extends Animal {
//     void eat(){
//         System.out.println("eats only grass");
//     }
// }

//ABSTRACTION 

//ABSTRACTION CLASS

// abstract class Animal{
//     String color;
//     Animal(){
//         System.out.println("animal constructor called");
//     }
//     void eat(){
//         System.out.println("eats");  //non abstract functions/method
//     }

//     abstract void walk();
// }

// class Horse extends Animal{
//     Horse(){
//         System.out.println("horse constructor called");
//     }
//     void changecolor(){
//         color = "dark brown";
//     }
//     void walk(){
//         System.out.println("walks on 4 legs");
//     }
// }

// class Chicken extends Animal{
//     void walk(){
//         System.out.println("ealks on 2 legs");
//     }

// }

// class Mushtang extends Horse{
//     Mushtang(){
//         System.out.println("Mustang constructor called");
//     }
// }


//INTERFACES

// interface ChessPlayer{
//     void moves();
// }
// class Queen implements ChessPlayer{
//     public void moves(){
//         System.out.println("all 4 directions and diagonals");
//     }
// }
// class King implements ChessPlayer{
//     public void moves(){
//         System.out.println("all 4 directions 1 step");
//     }
// }



//STATIC
// class Student{
//     String name;
//     int roll;

//     static String schoolname;
// }

public static void main(String args[]){
    Calc c = new Calc(2,3);
    System.out.println(c.sum);
}


class Clac{
   static int sum(int a, int b){
    return a + b;
   }
   static float sum(float a, float b){
    return a + b;
   }
   
}