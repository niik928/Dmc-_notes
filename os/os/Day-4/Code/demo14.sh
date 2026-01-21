#!/bin/bash


# initialization
# until [ condition ]
# do
#	...
#	modification
# done

# In until loop, if condition is false, loop body is repeated.
# If condition is true, it comes out of loop.

echo -n "Enter num :"
read num

i=1
#      1  ==  11
until [ $i -eq 11 ]
do
	res=`expr $i \* $num`
	echo "$res"
	i=`expr $i + 1`
done









