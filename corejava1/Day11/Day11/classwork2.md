## demo01 - Stream/Optional
* `Stream<Double>`(Arrays.Stream) 
    * Double arr[]	
    * skip()
    * limit()
* `Stream<String>`(list.stream) (Arrays.stream -- split) 
    * List<String> list = new ArrayList<>();
    * list.add("A sequence of elements supporting sequential and parallel aggregate operations.");
      list.add("In addition to Stream, which is a stream of object references, there are primitive specializations for IntStream.");
      list.add("To perform a computation, stream operations are composed into a stream pipeline.");	
    * map -> toLowerCase()
    * flatMap()
    * distinct 
    
* `Stream<Integer>`
    * reduce()(use set Integer -> treeset) (set.stream) 
* `Stream<Integer> strm = Stream.iterate(1, i -> i + 1);`
    * print table of number
* `Stream<Integer> 
    * random number stream (Random r = new Random(); )
    * strm = Stream.generate(() -> r.nextInt(100));` ==> Random r = new Random(); 	
    * collect (distinct) in a set


*Convert Stream to list (Collectors.toList()) (use limit ** distinct  ) 
//Collectors.toList() returns a Collector object that can collect stream elements into a List.

*Convert Stream to set(Collectors.toSet())
//Collectors.toSet() returns a Collector object that can collect stream elements into a Set.


