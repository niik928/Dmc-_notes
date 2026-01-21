#!/bin/bash

# circumfernce  of circle

# floating point calculation -- bc commmand

echo -n "Enter Radius : "
read rad

res=`echo "3.142 * 2 * $rad" | bc` 

echo " res = $res "





