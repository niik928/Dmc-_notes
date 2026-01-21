# Classwork

## demo01 - Data streams
* DataOutputStream(List<Movie> list = new ArrayList<Movie>( ) )(read)
* DataInputStream
List<Movie> list = new ArrayList<>();
list.add(new Movie(1, "Star Wars", 7.5));
list.add(new Movie(2, "Godfather", 8.0));
list.add(new Movie(3, "Hidden Figures", 7.0));
list.add(new Movie(4, "Bruce Almighty", 6.5));
list.add(new Movie(5, "Forest Gump", 8.5));
	



## demo02 - Object streams
* ObjectOutputStream
* ObjectInputStream
* Serializable, serialVersionUID 

## demo03 - Buffered streams
* BufferedOutputStream
* BufferedInputStream

## demo04 - PrintStream
* formatted output

## demo05 - Reader/Writer
* Character encoding i.e. Charset ( Charset.availableCharsets();)
* FileReader

## demo06 - FileNio (metadata) (Path path = Paths.get(srcPath))


##demo07
*Creating the process (Runtime rt = Runtime.getRuntime(); , rt.exec())

##demo08
*Creating the thread in java 
*// thread creation - method 1
// step1: create a new class inherited from thread class and override its run() method.
// step2: create object of that thread class and call its start() method.


*// thread creation - method 2
// step1: create a new class inherited from Runnable interface and implement its run() method.
// step2: create object of Thread class with the object of above Runnable class and call thread's start() method
