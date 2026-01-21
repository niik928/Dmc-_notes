#!/bin/bash

# check if given number is prime or not.

# To come out of loop (while, until or for) use "break" keyword.
# To continue with next iteration of the loop use "continue" keyword.

echo -n "enter a number: "
read num

i=2
while [ $i -lt $num ]
do
	if [ `expr $num % $i` -eq 0 ]
	then
		echo "Not prime number"
		break
	fi
	i=`expr $i + 1`
done

if [ $i -eq $num ]
then
	echo "Prime number"
fi

# Prime number using factor command

if [ `factor $num | wc -w` -eq 2 ]
then
	echo "Prime number"
else
	echo "Not prime number"
fi





