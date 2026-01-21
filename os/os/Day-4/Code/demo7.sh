#!/bin/bash

# condition
#	written in [ ... ]
# 	internally it is evaluated using "test" command
#	terminal> man test

# relational operators (integer comparision)
#	-eq 	-ne		-gt		-lt		-ge		-le	
#    ==     !=       >       <        <=     >=  

# logical operator
#	-a		-o		!
#   &&     ||       !

#----------------------------------------------------

# if [ condition ]
# then
#	...
# fi

# if [ condition ]
# then
#	...
# else
#	...
# fi

# if [ condition ]
# then
#	...
# else
#	if [ condition ]
# 	then
#		...
# 	else
#		...
# 	fi
#	...
# fi

# if [ condition ]
# then
#	...
# elif [ condition ]
# then
#	...
# else
#	...
# fi
#-------------------------------------------------------
# max of two number

echo "Enter num1 : "
read n1

echo "Enter num2 : "
read n2

if [ $n1 -gt $n2 ] 
then
	echo "max = $n1 "
else
	echo "max = $n2 "
fi
#--------------------------------














