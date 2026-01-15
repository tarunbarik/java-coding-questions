Q1 : What is JDK vs JRE vs JVM vs JIT? 
Ans : JDK - Jdk stands for java development kit it is responsible for developing java application. 
jdk contains several other tools like jre,  jvm and and other libraries. 

JRE - JRE stands for java runtime environment. Jre provides runtime environment to run our 
byte code (.class file)

JVM - JVM stands for java virtual machine it is part of jre software it is responsible for 
executing java program. jvm will allocate memory required for program execution and jvm will 
also deallocate the object when it(object) is not in use. jvm will convert byte code into machine 
code.

JIT stands for just in time, it is a compiler. Jit runs along with the interpretor.JIT is a part of 
execution engine in jvm architecture, jit runs the repeated code and interpreter runs the code line by 
line. it is also responsible to convert .class file into machine code, so the performance(of execution 
engine) become faster. 

for example : if a method is to be called more than once so first time interpreter will 
interprete this code line by line and from 2nd time when we call the method again 
jit will compile this whole method no need of interpretor.      

      

     ________________________________________
    |                                       | 
    |                                       |  
    |  ________________________________     |                                 
    |  |                              |     |  
    |  |  _________________________   |     |   
    |  |  |                        |  |     |
    |  |  | _________________      |  |     |
    |  |  | |                |     |  |     |
    |  |  | |      JIT       |     |  |     |
	|  |  | |________________|     |  |     |
    |  |  |       JVM              |  |     | 
    |  |  |________________________|  |     |               
    |  |                              |     |  
    |  |        JRE                   |     |  
    |  |______________________________|     |                     
    |                                       | 
    |           JDK                         | 
    |_______________________________________|                                        

    JVM architecture : - 
                                                              memory area 
															  allocated by jvm
        	            ______________                              | 
	                   |classloader   |                             |
	                   |______________|                             | 
	                      |                                         |
	                      |                                         |
	   ___________________|_________________________________________↓______________________
	  |                                                                                   |
	  |  ______________     ___________    _________    ___________     ______________    |
	  | |  class       |   | heap      |  | stack   |  |  pc       |   | native       |   |
      | |  area        |   |           |  |         |  |register   |   | method stack |   |
      | |______________|   |___________|  |_________|  |___________|   |______________|   |   
	  |                                                                                   |
	  |                                                                                   |
	  |___________________________________________________________________________________|
                 |
                 | 
                 |
          _______|_________         _________________
         |  Execution      |       | Native method   |
         |  Engine(jit)    |_______| interface       |___ java native libraries()
         |_________________|       |_________________|



 	
	 
 Class Loader : - it will load .class file from jre to jvm. 
     class loader are of three types
	 1 - BootStrap class loader 
	 2 - Extension class loader
	 3 - System/Application class loader
	 
 Class Area  : - it will store all the class code like method, nonstatic variables and static 
 variable also.

 Heap :- Object will be stored in heap area . 
 
 Stack :- method execution information will be stored here(means execution flow of code)
 
 Pc register :- it will maintain next line to execute.
 
 Native method stack :- it will allocate seperate memory for threads.

 Execution Engine :- it contains just in time (JIT) compiler and interpreter both  which 
 is responsible for executing the code and produce the output. 

 Native method interface /Java Native interface:- it will load other libraries into jvm which 
  is responsible to run the java code. 
 
 
Q2 : What is J2EE vs J2ME vs J2SE ? 
J2EE - J2EE stands for java enterprise edition.it is used for web development.
ex-spring boot, hibernate, jsp , servlet

J2SE - J2SE stands for java standard edition. it is a platform to create stand alone application
(that runs on the computer) like vlc ,antivirus. J2SE does not require server.

J2ME - J2ME stands for java micro edition. it is a platform that dedicated to mobile technology.
example android apps,ios apps.

Q3 : What is opps concept ? 
Ans : OOPS stands for obejct oriented programming.
      oops is a programming style that uses object to represent data and methods.
	  which helps us to design and build application.

Q4 : What is class and Object ? 
Class : class is a template which is used for declaring variables and methods.
Object: object is a real time entity which has state(variable) and methods(behaviour/functionality)
think object is like a container which has some variable x,y,z and some methods.
example : think i have a hand now here hand is a state/variable and through this hand 
          in can cook ,play games so these are behaviours means our method or functionalities.

Q5 : what is variables ? Types of variables?
Variables are used to store some data 
  3 types of variable are there : 
   1 - local variables
   2 - static variable
   3 - nonstatic / instance variable
   
   local variable : declared inside body of the method. Initialising the local variable is
   necessary. 
   
   static variable : declared inside the class outside the methods. it belongs to class it can be 
   accessed anywhere in the code. Initialising the static variable is not necessary. 
   
   nonstatic / instance variable : declared inside the class outside the methods. it can be 
   accessed by object refrence variable. it is not mandatory to initialize the non static variable.
   
   Q : what is primitive and non-primitive datatypes  ? 
   Ans : primitive datatypes: are simple data types which stores actual values. ex : int,char,float,boolean etc. 
         non-primitive datatypes : refers to object and can store multiple values or provide functionalities 
                                   through methods. ex : String, Array etc.	 
    
Q6 : What is method ? 
method is a block of code to perform specefic task. which helps in code reuseability 
 
Q7 : difference between compile time and runtime execution? 
Compile time execution : time taken by compiler to convert .java file into .class file  
Run time execution :  the time at which byte code(.class file) is executed.

                compile time                                    runtime
   .java file ------------------> .class file/ byte code  --------------------> machine code
   
     Q : what is compile time error and runtime error ? 
	 Comile time error : when there is a mistake in the code that the compiler catches before the program 
	                     runs like syntax error,missing refrences. the program would not
						 run until you fix these errors.
	 Runtime error : this error occurs while the code is running .the code might be correct but something
                     unexpected occur during the execution like dividing by zero these error cause 
                     the program to crash or behave unexpectedly. this is called run time error.  					 
Q7 : what is new keyword ? 
it is used to create the object at runtime. objects are stored in heap memory.  

Q8 : how many ways to intialize the object? 
3 ways to intialize the object 
   1 - by refrence variable
   2 - by method
   3 - by contructors
think obejct is like a container which has some variables x,y now we have to initialize these 
variable in 3 different ways 
   1 - refrence variable 
       int x ; 
	   main(){
	     A a1 = new A();
         a1.x = 10 ;  		 
	   }
    2 - by method
        public void test(int x){
		   this.x = x;
		}     
    3 - by constructors
        A(int x){
		   this.x = x;
		}
 
Q9 : what are the different ways to create object in java ? 
Ans : 5 ways to create object in java  
        1 : by new keyword -> A a1 = new A();
		
        2 : by clone method of clonable class -> // object class have clone method 
		        A a1 = new A();
		        A a2 = (A) a1.clone();                   
        
		3 :	by factory method  -> calling a method and that method returns the object
		    class A {
               public static A test() {
                    return new A();
               }
			   main(){
			     A a1 = test();  
				 Syso(a1);
			   }
            } 
			
        4 : by deserialization -> Deserialize an object from a stream using ObjectInputStream.
		
		ObjectInputStream in = new ObjectInputStream(new FileInputStream("file.ser"));
        MyClass obj = (MyClass) in.readObject();
        
		5 : by new instance / reflection api -> A a1 = A.class.newInstance();		
   
 
Q10 : what is serialization and deserialization ? 
Serialization  - is a mechanism to convert object into byte stream 
Deserialization - convert bytes stream in to java object 
 
Q11 : why we need to use serialization and deserialization ? 
 for further use of the object we use serialization and deserilization . 
 for example serialization is used to save the state of object to a file so that it can be reuse 
 later through deserialization we use this because garbage collector destroys the object 
 when object is not in use.
 
Q12 : what is transient keyword ? 
we define transient keyword with the variable which tells the variable than not to be serialize.
for example we use transient keyword with password variable so that password variable 
cant be serialize.suppose if i did not use transient keyword with password and that password 
variable gets serialized and we can get that password through deserialization.      
 
					
Q13 : what is data hiding ? 
data hiding is used to achive data security we achieve data hiding by making variable private by 
this we cant achieve one class data into another class. 
  
Q 14 : what is non subclass ? 
if there is no inheritance between the class but we can create object of one class into another 
class. this non subclass does not have any relation except has-a relationship between them.


Q15 : types of oops concept ? 
     1 - abstraction
     2 - encapsulation 
     3 - inheritance
     4 - polymorphism 

inheritance - whatever is there in parent class child class can aquire functionality of parent class 
through extends keyword is called inheritance .  

-  Derived class/ Subclass /Child Class 
-  Base Class / Superclass /Parent Class 

there are two types of relationship between classes 
1 : is-a relationship(extends keyoword is necessary)
2 : has-a relationship(no need of extends keyoword)

is-a relationship(normal inheritance) : by using extend keyword we achive is-a relationship between
classes 

suppose i have 2 classes A and B. A is parent class and B is child class 
 	 class B extends A {
	    test(){
		}
	    main(){
		  A a1 = new B();//so here refrence of  class A a1 can access the methods of child and 
		                 // parent class both  
		   a1.test();
		}
	 }
	 
	 or 
			 
			 class A {
			void test() {
				System.out.println("Saurav");  // Output "Saurav"
			}
		}

		class B extends A {
			@Override
			void test() {
				System.out.println("Manisha");  // Output "Manisha"
			}

			public static void main(String[] args) {
				A a1 = new B();  // Here, 'a1' is a reference to class A, but it points to an instance of class B.
				a1.test();  // Calls the test() method from class B due to method overriding.
			}
		}

	 
	 but sometimes parent class cant access specefic methods of child class 
	 for example  : here Object class is parent and String is child class 
	     Object o = new String("saurav");
         Syso(o.length());//cant access the specefic methods of child class 		 

 has-a relationship : we achieve has-a realtionship through association  
 
 association means it is a relationship between objects of two seperate classes.
 
 composition and aggregation are two forms of association 
 
 Aggregation -  aggregation repesents has-a relationship.
                in aggregation one class can have obejct of another class .
                each class can exist independently.
                both the classes are not fully dependent 				
                
 Composition - composition repesents has-a relationship. one class object contains another class 
               object and that object is fully dependent on it. 

              
Types of inheritance  : 
              A
              |
              |----->single inheritance
              |
              B
              |
              |----->multilevel inheritance 
			  |
			  | 
              C
              /\
             /  \------> hierarichal inheritance
            /    \
           /      \ 
           D      E
           \     /
            \   /-----> multiple inheritance
             \ /
              F
              
			  
	-> java supports single ,multilevel and hierarical inheritance 
      
	  Q : why java does not support multiple inheritance or what is diamond problem? 
      because it cause ambiguity problem for example when two classes methods are of same name so it is 
	  difficult to identify which method is inherited so this problem is known as ambiguity problem.
	  so by using interface we can resolve this ambiguity problem.
	  so in interface we can call default/complete method from interface name this will resolve the 
	  ambiguity problem.
      call like this  - A.super.test(); // here A is a interface and test() is a default/complete method 
      in interface  	  
	  
	  code  : 
		  interface A {
			default void test() {
				System.out.println("Test method from Interface A");
			}
	      }

			interface B {
				default void test() {
					System.out.println("Test method from Interface B");
				}
			}

		class C implements A, B {
			// Overriding the test method in class C to avoid ambiguity
			@Override
			public void test() {
				System.out.println("Test method from Class C");
				A.super.test();  // Explicitly calling the test method from Interface A
				B.super.test();  // Explicitly calling the test method from Interface B
			}
		}

		public class Main {
			public static void main(String[] args) {
				C obj = new C();
				obj.test();  // Calls the overridden method in C and also calls A.super.test() and B.super.test()
			}
		}

	  
	  Q : if two interfaces with the same method having the same method signature but different return 
         types can a java class implement?	  
       ans - No it is impossible to implement because it will voilate method overloading concept.
     	        interface InterfaceA {
					String getData();  // Return type String
				}

				interface InterfaceB {
					int getData();  // Return type int
				}

				class MyClass implements InterfaceA, InterfaceB {
					// Compilation error: conflicting return types
					public String getData() {  // Which return type to use: String or int?
						return "Hello";
					}
				}

       	   
	  Q : if two interfaces with the same method having the same method signature and having same
	     return type can a java class implement ?
       ans - yes it will implement only one method.
	   code  : 
		interface InterfaceA {
			void show();  // Same method signature
		}

		interface InterfaceB {
			void show();  // Same method signature
		}

		class MyClass implements InterfaceA, InterfaceB {
			// Implementing the method for both interfaces
			@Override
			public void show() {
				System.out.println("Method from MyClass");
			}
		}

		public class Main {
			public static void main(String[] args) {
				MyClass obj = new MyClass();
				obj.show();  // Calls the single implementation of show()
			}
		}

	  

Polymorphism - same name with many forms is called polymorphism 

         there are two types of polymorphism 
         1 - compile time polymorphism / method overloading
         2 - runtime polymorphism / method overriding 

    method overloading - two methods are set to be overloaded if both the method are having same name
                         but different arguments types in the same class . No inheritance is required          
                         to achieve method overloading.
    Q : why method overloading also called as compile time polymorphism?
    	which method is to be called is decided by compile time. suppose i have a method 
        i overload that method during the overload before running the code if the method is 
        properly overloaded than it will not show error and if the method is not properly overloaded
        than it will show the error before running the code.		
		
    method overriding - whatever is there in the parent class is available to child class but if child 
	                    class is not satisfied with the parent class methods so it can so it will
                        override the method but will implement different logic. 
                        Note - private ,static ,final methods cannot be overrided 						
    
Abstraction  - abstraction hides the implementation details .we can achieve abstraction by using 
               abstract class or interface 
               for ex - ATM screen is visible to you but it hides the logic from you.
               
    Abstract class - abstract class is declared with abstract keyword.
                     to make method incomplete/abstract in abstract class abstract keyword is necessary. 
                     variable in abstract class can be private,public,final,non-static,static.
                     you can initialize the variable directly or you can initialize through 
					 contructor
                     we cant create object in abstract class.
					 we can create main method in abstract class. 
                     we can create complete method in abstract class.
                     Abstract class does not support multiple inheritance 
                                abstract class A {
									// Abstract class A
								}

								abstract class B {
									// Abstract class B
								}

								// This is not allowed in Java
								class C extends A, B {
									// Compilation error
								}
  					 
                     
// initializing the variable through constructor like this             
// you can initialize the variable directly or you can initialize through contructor
   
abstract class Animal {
    String name;

    // Constructor in abstract class
    public Animal(String name) {
        this.name = name;
    }
}

class Dog extends Animal {
    public Dog(String name) {
        super(name); // Passing the value to the abstract class constructor
    }

    public void display() {
        System.out.println("Dog's name: " + name);
    }
}

public class Main {
    public static void main(String[] args) {
        Dog dog = new Dog("Buddy");
        dog.display();
    }
}
 
    Interface - interface in java is used to achieve abstraction there can only be incomplete methods
                in interface before java 8  but after java 8  we can have both complete and incomplete
                methods we can make complete method through static keyword and through default keyword
                (non static method). by default variable in interface is final and static so 
				initialization of variable is must.Interface does not have constructor because 
                variable is final and static.
                In interface you can achieve multiple inheritance 
                //like this 
						interface X {}
						interface Y {}

						class Z implements X, Y {
							// Multiple inheritance via interfaces
						}
 				
	
    Q : why we use abstract class / interface in java ? 
    Ans - 1 : to achieve abstraction
          2 : to support multiple inheritance (only for interface)
          3 : to achieve loose coupling - 
                                         interface / abstract class 
                                                   /\
                                                  /  \
												 /    \
												/      \
          		                            class B    class C
                B and C are loosely coupled as they are not directly dependent on each other also
                if we change in B will not reflect to C (because they are not inherited or 
				tightly coupled)

        Q : Difference between abstract class and interface ? 
                       abstract class            |        Interface             		
		1 . abstract class can have abstarct and |  1.interface can have only abstract method   
		    non abstract method                  |    Since java 8 it can have non abstract method
         		                                 |    through default and static keyoword. 
        2 . abstract class does not support      |  2.Interface support multiple inheritance.  
            multiple inheritance.                |
        3.  abstract class can have final,       |  3.interface can have only final and staic variable  
            non final,static and nonstatic       |
			variable                             |
		4.	an abstract class can have members   |  4. members of interface are public bydefault. 
            like private and protected.          |
            members(members are method and       |
		    variable)			                 |
       	5.	an abstract class can extends another|  5. an interface can extends another interface
            java class and can implement multiple|     and implement multiple interfaces in class.
            interfaces because that class has    |
            implemented multiple interfaces. 	 | 		
		6. abstract class can provide the        |   6. interface cant provide the implementation of 
			implementation of interface			 |	   abstract class.
		   										 | 
        7. abstract class can implement the      |   7. interface cant implement the incomplete method of   
		   incomplete method 					 |		another interface incomplete method.					       
											
	Q : why we use static complete method in interface ? 
    ans  :because we dont want to share the implemetation with other classes.

Encapsulation  - making the variable private and access it through methods(getter and setter).
                 we cant access varible directly we access through getter and setter methods.	
												 
Q16 : what is constructor?
Ans  - the constructor is a special type of object which does not have return type. Constructor 
       is used to initialize an object. when we are creating object constructor will be called.
       constructor can public ,private ,default and protected.        
	   
	   Q:what is constructor chaining? 
        -> calling a constructor from another consructor using this() and super() calling statement or by
		   creating obejct.
       Q:this() vs super()  
        -> this() and super() constructor calling statement in java. 
           this() - calls another constructor within the same class.
                    it must be first statement in the constructor.
           super() - calls the constructor of parent class.
                     it must be first statement in the constructor of child class.
                     inheritance is must for using super() calling statement. 
        Q:super vs this keyword?
          super keyword : super keyword is used to access parent class members(variable and methods).
                          can be used in the non static methods and the constructor.
                          super keyword can be used at any number of line in method or constructor.
                          cant use super keyword in  static methods.
						  inheritance is must for using super keyword. 
          this keyword  : this keyword is used to access child class members.
                          can be used in the non static methods and the constructor.		  
                          this keyword can be used at any number of line in method or constructor.
                          cant use this keyword in static methods.
		
    Note : We can use this and super keyword and this() and super() calling statement in constructors and non 
           static methods. we cant use this and super keyword and this() and super() calling statement in 
           static methods.		   
Q: types of constructor?
Ans : 1.Default constructor
      2.Parameterized constructor
      3.Copy constructor	  
        
Q: what is copy constructor?
 - it is used to create new object by using the copying of existing object.
  ex : 
   class Student {
	private String name;
	private int age;

	// Default constructor
	public Student() {
		this.name = "";
		this.age = 0;
	}

	// Parameterized constructor
	public Student(String name, int age) {
		this.name = name;
		this.age = age;
	}

	// Copy constructor
	public Student(Student student) { //here we pass object 
		this.name = student.name;    // and it gets the value 
		this.age = student.age;
	}

	// Method to display student details
	public void display() {
		System.out.println("Name: " + name + ", Age: " + age);
	}

	public static void main(String[] args) {
		Student student1 = new Student("John", 20);  // Using parameterized constructor
		Student student2 = new Student(student1);    // Using copy constructor, here we pass student1

		student1.display(); // Output: Name: John, Age: 20
		student2.display(); // Output: Name: John, Age: 20
	}
}		   

   		
Q17 : what is default constructor? 
Ans - if you are not writing any constructor then compiler will generate default constructor which will
      be added in .class file.
      the access modifier of the constructor is same as the class modifer means class can be public 
	  or default so constructor can also be public or default but only in case of default constructor
	  or else constructor can be of any access modifiers.
       	  
Q18: what is IIB and SIB?	   
Ans - IIB :   IIB stands for instance initialization block it is used to place all instance / nonstatic
              variable at one place(in block). so the readability of code will be improved. as many times
              we create object same number of times iib(block) will be called.
              order will be like this first we create object in main method from here first iib will be 
			  called then constructor and then rest main method will be executed.
			  in iib we can write static variable also. 
      
      SIB :   SIB stands for static initialization block it is used to place all the static variable 
              at one place. it runs before the main method. it will execute when the class is loaded.
              SIB will run before constructor ,iib and main method. before java 1.5 main method is 
			  not required to run the static block but after java 1.5 we require main method to run
              static block.
				
Q19:Difference between java util package vs java lang package? 
ans - 
            java util package                    |         java lang package
_________________________________________________|__________________________________________________			
1.java util is a utility package consist         |1.java lang package is a core that includes  
of various classes and interfaces designed       |fundamental classes and it does not require  
for performing advance programming task. it      |explicit import statement 
require explicit import statement.               |ex : String class, Exception class, Object class 
ex : ArrayList,Scanner class                     |  
 

Q20 : What are access specifiers/modifiers.
Ans : access specifiers/modifiers in programming language determines the visibility and accesibility of a 
      class ,variable , method.
	  
	  Four types of access specifiers are there 

	  1 : private - private will work within the class,it will not work outside the class and this is called as 
                    data hiding. When you make a variable private and that variable cannot be accessed outside 
				    the class that is termed as data hiding.
                    So if you make variable,method and constructor private you cannot access outside the class					
      
	  2 : default - if you dont write any access specifiers with variable ,class and methods than that is 
	                default.If you make the variable,method,constructor and class  default then you can access 
					inside the same package and class only.

      3 : protected - If you make a variable,method and constructor protected then you can access inside same 
	                  package, class only and in different package through inheritance only(means subclass).

      4 : public -  If you make a varibale,method,constructor and class public then you can access inside 
	                same package,class only and in different package also.	  
                    
					

                               private   default   protected   public
_______________________________________________________________________            
same class                    |  yes   |   yes  |    yes    | yes     | 
______________________________|________|________|___________|_________|            
same package sub class        |  no    |   yes  |    yes    | yes     | 
______________________________|________|________|___________|_________|       
same class non subclass       |  no    |   yes  |    yes    | yes     | 
______________________________|________|________|___________|_________|            
differnt package sub class    |  no    |   no   |    yes    | yes     | 
______________________________|________|________|___________|_________|            
differnt package non subclass |  no    |   no   |    no     | yes     |
______________________________|________|________|___________|_________|


Q21 : What are sub-class and non subclass?
Ans - Subclass :  sub-class is nothing but just an inheritance and you can access the parent class variable 
                  through child class objects/variables.
            				  
        for ex: 
		code  : 
		        class A {
		           int x = 10; 
				   public void test(){
				     Syso("test");
				   } 
		        }
          _________________________
		  
                class B extends A{
				  
				  psvm(){
				    B b1 = new B();
					Syso(b1.x);
					b1.test();
					
				  }
				   
				}				
				
	NonSubclass : A NonSubclass refers to a class that does not extend or inherit from another class, but still 
	              accesses the variables and methods of another class by creating an instance (object) of that 
				  class.
     
    for ex : 
    code - class A {
		           int x = 10; 
				   public void test(){
				     Syso("test");
				   } 
		        }
          _________________________
		  
                class B {
				  
				  psvm(){
				    A a1 = new A();
					Syso(a1.x);
					a1.test();
					
				  }
				   
				}	
          	
     Access specifer on class  - a class cannot be private and protected it can be only pulic and default.
	 Access specifer on constructor - constructors are never inherited thats why they can be accessed using 
	                                  super().
									  
									  
Q 22 : Which method is used to convert string into integer and integer into string  ?
Ans  : String to int: Use Integer.parseInt(String) method.

       String str = "123";
       int num = Integer.parseInt(str);  // Converts string to int
	   
	    int to String: Use String.valueOf(int) or Integer.toString(int) methods.
		
   	    int num = 123;
		String str = String.valueOf(num);  // Converts int to string
		// OR
		String str2 = Integer.toString(num);  // Converts int to string
		

Q 23 : What is Wrapper class ? 
Ans :  it is a class which convert primitive datatype into non primitive data type and vice versa. we can use 
       inbuilt methods with non-primitive datatype.
       
   Integer---------
   Float          |
   Long           |----> these are basically objects(so wrapper class converts primitive datatype into objects) 
   Double         |----> these are wrapper classes and it is immutable(we cant change)
   Byte           |----> these are non-primitive datatype
   Character      |---->   
   Boolean________|

    Q : is wrapper class is non-primitive datatype ? 
	Ans -  Yes , because with non-primitive datatype we can use in built methods.
	
    Q : why we use wrapper class ? 
    Ans - because we need wrapper class in Collection. Collection can only work with non-primitive datatype
          (like wrapper class or string class).
          Wrapper class and string class are basically objects.
          		  
	
	Q : How to convert primitive to non-primitive -->(this is also called boxing)  ?
	Ans - int x = 20; // primitive datatype
          // ways to convert primitive datatype to non-primitive datatype
		  Integer y = x ; 
          Integer y1 = Integer.valueOf(x); 		  
		  Integer y2 = new Integer(x);// this is deprecated since java 9 but it will work 
		  
	Q : How to convert non-primitive/wrapper  to primitive -->(this is also called unboxing) ? 
	Ans -         
	            Integer x = 20;
				// Method 1: Using intValue() method
				int y1 = x.intValue();
				// Method 2: Using Autounboxing
				int y2 = x;
				// Printing the results
				System.out.println("Using intValue(): " + y1);   // Output: 20
				System.out.println("Using Autounboxing: " + y2); // Output: 20
          		  
Q22 : What is marker interface ? 
Ans : Marker interface is a interface which has not any methods or fields(variable).
      we can say it is a interface which is empty.
	  
	  It is used to indicate that the class which implements marker interface has some specefic task or behaviour
	  ex : clonable interface , serializable interface
      
      Clonable interface does not have any method or fields(variable) but it mark the class a capable of being 
      cloned but it is using clone method of Object class(Object.clone).

      for serializable interface we use file handling method, serializable interface does not have any method
      or variable.
	  
Q23 : final vs finally vs finalize ? 
Ans : final - final is a keyword which can be use with variable, class and method .when it is used with variable
              we cant change the variable value once the value is assigned. 
              final int a = 10; 
                      a =20 ;// we cant do this 
             
        and when final keyword is used with methods then we cant override that method . 
        and when final keyword is used with class then we cant inherit that class.
		
      finally - finally is a block which is extension of try-catch block. finally block is used to keep the 
	            necessary code. this code will be executed wheather exception occurs or not. whatever is there
                in finally block will run for sure.

      finalize - finalize is method which is available in object class used by garbage collector before 
	             destryoing the used object.
                 finalise() method first clean up the resource/value which is assigned to object. then garbage 
                 collector comes into picture to destroy the object . finalize() method is used by garbage 
                 collector only.
                 The finalize() method was used in Java to clean up resources/value before an object is deleted 
				 from memory. then garbage collector comes into picture to destroy the object.finalise() method 
				 is used by garbage collector.

Q24 : What is Object class ?
Ans : Object class is supermost class for all the classes available in java. Every class in java inherit from 
      Object class.
      
      Methods of Object class : 
      1 - toString() - convert object into string.

      code -
	        class Person {
			String name;
			int age;

			Person(String name, int age) {
				this.name = name;
				this.age = age;
			}

			@Override
			public String toString() {
				return "Person{name='" + name + "', age=" + age + "}";
			}
		    }

			public class Main {
				public static void main(String[] args) {
					Person p = new Person("Alice", 30);
					System.out.println(p.toString());  // Output: Person{name='Alice', age=30}
				}
			}
 	  
	  2 - equals() - compare two objects memory address.
        
        code -
                public class Main {
   
				public static void main(String[] args) {
					// Non-primitive (Wrapper class)
					Main m1 = new Main();
					Main m2 = new Main();
				System.out.println(m1.equals(m2));//false(because it is comparing memory addresses of m1 and m2)
				}


			} 		
        
        string class has .equals() method also but it compares content.
		== - > if we use in string then it compares the address.

        String str1 = new String("hello");
		String str2 = new String("hello");

		System.out.println(str1.equals(str2)); // true (String's .equals() compares content)
		System.out.println(str1 == str2);      // false (== compares memory addresses)
		

      3 - hashcode() - convert memory refrence to integer values. hashCode is used to find bucket number in 
	                   hashmap which is used in hashing technique.

      4 - clone() - create and returns a copy of object

      5 - getClass() - returns the runtime class of the object.	  
	      
		  code  - 
                  import java.util.*;

					public class Main {
					   
						public static void main(String[] args) {
							// Non-primitive (Wrapper class)
        					Main hotel = new Main();
		        			System.out.println(hotel.getClass());//class Main
							System.out.println(hotel.getClass().getName());//Main
					}


					}		  
					
	  6 - wait() - will learn in multithreading
      
	  7 - notify() - will learn in multithreading

      8 - notifyAll() - will learn in multithreading	  
	  
	  9 - finalize()
	  
Q25 : difference between map vs flatmap ? 
Ans : map() and flatmap() both are methods of stream interface and both perform intermediate operation.
      
      map()                                   |                      flatmap()
______________________________________________|___________________________________________________________________ 
1 - one to one map occurs in map.             |  1 - one to many occurs flatmap.   
2 - only performs mapping                     |  2 - perform mapping as well as flattening(bring all to one place)	  

Q26 : What is class up casting ? 
Ans : here we store object of child class into parent class refrence value. class up casting is only possible 
      when inheritance is there between the classes. 
     
	 code - 
	    
	     class Animal {
			void sound() {
				System.out.println("Animal makes a sound");
			}
		}

		class Dog extends Animal {
			void sound() {
				System.out.println("Dog barks");
			}
		}

		public class Main {
			public static void main(String[] args) {
				Animal obj = new Dog(); // Upcasting
				obj.sound(); //Dog barks
			}
		}
		
     //here in this example Object class is the parent class of StringBuilder class but Object class  
	 //cant call specefic methods of child class.
	  Obejct o = new StringBuilder("saurav");
	  Syso(o.length);//we cant  access child class methods
	  
	  ex : 
	      package p18;

			public class A {
				 public void m() {
					 System.out.println("A");
				 }
			}
_______________________________________________________________________
	  
	     package p18;

			public class B extends A {
				 public void m() {
					 System.out.println("B");
				 }
			}
_______________________________________________________________________


       package p18;

		public class C extends B{
			public void m() {
			 System.out.println("C");
			}
		}
_______________________________________________________________________

package p18;

public class Test extends C{
	public void m() {
		System.out.println("Test");
	}
    public static void main(String[] args) {
		A a1 = new A();
		a1.m();
		// through parent class refrence we can call child class methods or variable 
		// because object is made of child class. 
		A a2 = new B();
		a2.m();
		A a3 = new C();
		a3.m();
		
	    C c1 = new C();
	    c1.m();
	    ((B)c1).m();// calling from B class refrence like this B b1 = new C();// because object is made of C
	    ((A)(B)c1).m();// A a1 = new C();// this typecasting is only possible when inheritance is there between
		                                 //   classes 
	    
	    Test t1 = new Test();
	    t1.m();
	    ((B)(C)t1).m();//B a1 = new Test();
	    ((A)(B)(C)t1).m();//A a1 = new Test();		
	}
}
	  
 	  output -  A
				B
				C
				C
				C
				C
				Test
				Test
				Test

Q27 : What is method chaining? 
Ans : In method chaining through only one object we can call more than one method in a class and it form chain 
      like structure. 

      ex :
      code - 
                package p19;

				public class A {
					public A m() {
						return this;
					}
					public A n() {
						return this;
					}
					public void test() {
						System.out.println("saurav");
					}
					public static void main(String[] args) {
					  A a1 = new A();
					  a1.m().n().test();
						
					}
				}
  	  
	  output - saurav

Q28 : is java Fully object-oriented programming language?
Ans : Java is not fully object-oriented because it uses primitive types (like int, char, etc.) which are not       
      objects. However, most of its features, like classes, inheritance, and polymorphism, follow object-oriented
	  principles.

	  
