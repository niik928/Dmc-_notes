#!/bin/bash


# write a function to print fibonacci series
# write a function to do sum of two integers

# function definition:
# function fn_name()
# {
#	args are accessed as $1, $2, $3, ...
#	...
# }

# function call:
# fn_name arg1 arg2 arg3 

# function definition:
# function fn_name()
# {
#	args are accessed as $1, $2, $3, ...
#	...
#	echo result
# }

# function call:
# var=${fn_name arg1 arg2 arg3) 

#function defination
function msg()
{
	echo "Hello DMC"
}

#function defination
function number()
{
	echo "$1  $2"
}

#function defination
function sqr()
{
	x=`expr $1 \* $1`
	echo $x
}


#function call
msg

#function call
number 10 20

#function call
res=$(sqr 5)
echo "sqr = $res"





