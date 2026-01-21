

## demo01
# same file 
* class Person (name, age) (ctor , showRecord) 
* class Employee (name , age , empid ,salary)  (ctor , printRecord) 

## demo02 
# multiple file(single inheritance) 
* class Person (name, age) (ctor , showRecord) 
* class Employee (name , age , empid ,salary)  (ctor , printRecord) 

## demo03 (upcasting , downcasting ) 
# Single file(single inheritance) (no access modifier for fields)  
* class Person (name, age) (ctor(empty) , para-ctor , showRecord) 
* class Employee (name , age , empid ,salary)  (ctor(empty) , para-ctor , displayRecord) 

## demo04 --- refer directly 
* class A (showRecord() , printRecord()) 
* class B (printRecord() , displayRecord() )

## demo05
* class Shape (protected area) (acceptRecord() , calculateArea() , printRecord(print area))
* class Rectangle extends Shape(Float ->length , breadth)  (acceptRecord() , calculateArea()) 
* class Circle extends Shape(radius) (acceptRecord() , calculateArea() )


## demo06 
* class Shape( protected float area) (parmaless ctor , toString , getter, calculateArea())
* class Rectangle ( float -- length , breadth) (parmaless ctor , calculateArea() , setter )
* class Circle(radius) (parmaless ctor , setter , calculateArea)   



