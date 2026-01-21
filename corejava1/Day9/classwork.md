# Day 13 - classwork

## demo01 - List (of Strings ArrayList())
* add() , size , toString
* add() -- at index ( random access -- at element at index 3 ) 
* get()  --(int index = 5 random access -- get element at index , String e5 )  
* set()	---(random access --- set overwrite element at the index --, e5=e5.toUppercase) 
* remove() ---- random access - delete the element at index 
* contains()----( Imp :String "find" ,check if element is present in the list ) inherited from collection
* indexOf() , lastIndexOf() ---(find the element and access it ) (eg.find)
* ListIterator -- Bi-directional traversal (Both)
* clear() 
* Collections.addAll() 
* sort() (natural ordering ) (Collections.sort) 
* Collections.shuffle()
* StringComparator
* Collections.sort()


## demo02 - List (of Book)
*List<Book> list = new ArrayList<>();
* Collections.addAll() 
    ```java
    new Book(4, "The Alchemist", "Novel", 493.23),
    new Book(1, "The Archer", "Novel", 723.53),
    new Book(5, "The Fountainhead", "Novel", 652.73),
    new Book(2, "Atlas Shrugged", "Novel", 872.94),
    new Book(6, "Harry Potter", "Novel", 423.68),
    new Book(3, "Lord of Rings", "Novel", 621.53)
    ```
* random access -- get() ( int index = 3 ) 
* Bidirectional traversal using listIterator (REV) 
* note : // searching -- find given element -- indexOf(), lastIndexOf(), contains(), remove(obj)
		//	to function these methods correctly, the element class (like Book) must have overridden equals() method
		//	and equals() should compare on desired fields (like id).
* indexOf() -- needs equals() method to be overridden in Book class.(int id=5) 
* Collections.sort(list); 
* BookNameComparator --( using Comparator -- Collections.sort())) 
* BookPriceComparator -- (using list.sort) 
* Collections.max() 	

## demo03 - Fail-fast Iterator vs Fail-safe Iterator(use iterator) 
* `List-ArrayList<Integer>`(use List) 
* `CopyOnWriteArrayList<Integer>`

## demo04 - List Traversal (Imp use separate classes )
* for-each loop (Since Java 1.2) ( works for all Collections) 
* Using Iterator (Since Java 1.2) ( works for all Collections) (list) (FWD)
* For loop(works for all "List") 
* Using Enumeration (Since Java 1.0)(Vector) (elements(), nextElement()) (works for "Vector")
* Lambda

## demo05 - Vector vs ArrayList (IMP : use separate indiv classes) 
* capacity()
* size()
* Collections.synchronizedList()

## demo06 - Stack
* push()
* pop()
* peek()


