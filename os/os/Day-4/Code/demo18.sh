#!/bin/bash

# demo of bash arrays
# array is collection of values
# to print all values: ${arr[*]} or ${arr[@]}

#    0  1  2  3  4
arr=(10 20 30 40 50)

echo "${arr[*]}"
echo "${arr[@]}"

#echo "${#arr[*]}"

echo "arr[0] = ${arr[0]}"
echo "arr[1] = ${arr[1]}"
echo "arr[2] = ${arr[2]}"
echo "arr[3] = ${arr[3]}"

for var in ${arr[*]}
do
	echo "elment : $var " 
done






