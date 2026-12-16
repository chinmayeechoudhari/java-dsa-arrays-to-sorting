public class Main {
    public static void main(String[] args) {
        // Q. store a roll number
        int a = 12;
        // Q. store a person's name
        String name = "Chinmayee Choudhari";
        // Q. store 5 roll numbers
        int rno1 = 13;
        int rno2 = 14;
        int rno3 = 15;
          int[] roll_no = new int[5];
    // or directly
           int[] rnos2 = { 12, 15, 16, 17, 20 };
           System.out.println(roll_no[0]);
           System.out.println(rnos2[0]);
        //    STRING ARRAY 
           String[] arr = new String[4];

           System.out.println(arr[0]);
        
    }

    // syntax
    // datatype[] variable_name = new datatype[size];
    // store 5 roll no.
  
    
    // Array is the collection of values of same datatype. 
// the process of how declaring and initialising an array works :
// int[] ros; //declaration of array , ros is getting defined in the stack 
// ros = new int[5]; //intialisation : actually here object is being created in the memory(heap)
}
// according to java 
// array objects are in heap
// heap objects are not continuous
// // the defn of array says it is continuous but in java it may be  or may be not it depends on the JVM(Java Vitual Machine which is a runtime environment that can execute java bytecode)
// 'new' keyword is used to create an object
// Java arrays can store primitive data types 

//  Java arrays are always objects; C++ arrays are primitive data structures (unless explicitly using std::vector or similar wrappers). 
/*In Java , arrays are objects stored in the heap memory , while the variable 
holding the array is a reference(pointer) stored on the stack .
Because , Java arrays are objects , they are dynamically allocated using the new keyword 
include built in meta data like the .legth field , and are managed by the 
garbage collector which automatically reclaims the memory .


Q. What is Null in Java ? 
Ans : Null is a special literal used to represent the absence of an object or a reference .
 it indicates that a variable of a reference type (like String , array or custom class) is not
  pointing to any object in memory.
In Java Null is written as 'null'.(case sensitive)
and it can only be assigned to Reference types and not Primitive types 

*/