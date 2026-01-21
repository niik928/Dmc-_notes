#!/bin/bash

# print following pattern
#         *
#        * *
#       * * *
#      * * * *
#     * * * * *
#    * * * * * *
#   * * * * * * *

echo -n "enter number of lines: "
read max

line=1
while [ $line -le $max ]
do
	# print spaces -- (max - line) times
	i=1
	while [ $i -le `expr $max - $line` ]
	do
		echo -n " "
		i=`expr $i + 1`
	done
	# print * -- line times
	i=1
	while [ $i -le $line ]
	do
		echo -n "* "
		i=`expr $i + 1`
	done
	# go to new line
	echo -e -n "\n"
	# increment line number
	line=`expr $line + 1`
done



