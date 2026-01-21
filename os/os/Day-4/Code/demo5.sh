#!/bin/bash

# expr command -- integer arithmetic
#	terminal> expr 12 + 5
#	terminal> expr 12 - 5
#	terminal> expr 12 / 5
#	terminal> expr 12 \* 5


# assign output of command to variable
#	varname=`command ...`
# OR
#	varname=$(command ...)

#Arithmatic operation

echo -n "Enter num : "
read n1
echo -n "Enter num2 : "
read n2

# res=`expr $n1 + $n2`
# res=`expr $n1 - $n2`
# res=`expr $n1 /  $n2`
res=`expr $n1 \* $n2`

echo "res = $res "






