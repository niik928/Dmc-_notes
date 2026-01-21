#!/bin/bash


#check given num prime or not

echo -n "Enter num : "
read num
flag=0
i=2

while [ $i -lt $num ]
do

#              24 % 2  
#                0       
	if [ `expr $num % $i` -eq  0 ]
	then
		flag=1
		break
	fi
	i=`expr $i + 1`
done
#-----------------------------------------
echo "flag = $flag "

if [ $flag -eq 1 ]
then
	echo "$num : Not prime"
else
	echo "Prime "
fi
#--------------------------------
