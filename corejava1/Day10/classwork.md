# Day14 - classwork

## demo01 - Queue
* FIFO - Queue as (String) --ArrayDeque/LinkedList
    * offer() -- add 
    * poll()  -- remove 
    * peek()  -- element 

## demo02 - Deque
#Deque<Integer> q = new ArrayDeque<>() (only add and remove ) 
* Deque as Stack
    * offerFirst()
    * pollFirst()
    * peekFirst() *
* Deque as Queue
    * offerLast()
    * pollFirst()
    * peekFirst() *
* Time complexity --> O(1) , O(1) 

## demo03 - PriorityQueue(offer,poll ,String)(Elements are retrieved as per priority -- decided by Comparable (Natural Ordering)
* Comparable
* Comparator --- StringDescComparator(Elements are retrieved as per priority -- decided by given Comparator)
* Time complexity , heap sort , O(logn) 
## demo04 - Set of Strings
  #String
* HashSet
* LinkedHashSet
* TreeSet
* for-each loop

## demo05 - Set of Books
#set.add(new Book(4, "The Alchemist", "Novel", 493.23));
set.add(new Book(1, "The Archer", "Novel", 723.53));
set.add(new Book(5, "The Fountainhead", "Novel", 652.73));
set.add(new Book(2, "Atlas Shrugged", "Novel", 872.94));
set.add(new Book(6, "Harry Potter", "Novel", 423.68));
set.add(new Book(1, "The Archer", "Novel", 723.53));
set.add(new Book(3, "Lord of Rings", "Novel", 621.53));
System.out.println("Set Size: " + set.size());

* equals() and hashCode()
* Comparable TreeSet (Natural ordering) 
* TreeSet --- BookPriceComparator (Duplicates are removed) 

## demo06 - TreeSet
* print set
* first(), last()
* headSet(), tailSet(), subSet()
* higer(), lower()
* descendingIterator() (// traverse set in reverse direction)
* descendingSet() ( descSet) (set.descendingSet())  (// get the descending set (new set))

## demo07 - hashCode()
* Box class-- (set.add(new Box(1, 2, 3)); ( Set<Box> set = new HashSet<Box>( );) 

## demo08 - Maps
* HashMap --- Map<Integer,String> map = new HashMap<>();
map.put(415110, "Karad - Satara"); // retruns -- null
map.put(411052, "Hinjawadi - Pune"); // retruns -- null
map.put(411046, "Katraj - Pune"); // retruns -- null
map.put(400027, "Byculla - Mumbai"); // retruns -- null
map.put(411002, "Bajirao Rd - Pune"); // retruns -- null
map.put(411037, "Marketyard - Pune"); // retruns -- null
map.put(411007, "Aundh - Pune"); // retruns -- null
map.put(411052, "HINJEWADI - Pune"); // when key is duplicate, value is overwritten
* size()
* put()
* get() (Scanner) 
* map.keySet()
* map.values()
* entrySet() ( map.entrySet() ) 
* entrySet() ( en.getKey() , en.getValue() ) 

