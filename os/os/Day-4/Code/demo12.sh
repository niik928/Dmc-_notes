#!/bin/bash


# print table of given number.

# initialization
# while [ condition ]
# do
#	...
#	modification
# done

# In while loop, if condition is true, loop body is repeated.
# If condition is false, it comes out of loop.

echo -n "Enter num : "
read num

i=1
while [ $i -le 10 ]
do
	res=`expr $i \* $num`
	echo "$res"
	i=`expr $i + 1`
done





