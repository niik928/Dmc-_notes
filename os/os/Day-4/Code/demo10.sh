#!/bin/bash

#switch case
# case $var in
# c1|const1|case1)
#	...
#	;;
# c2|case2)
#	...
#	;;
# c3)
#	...
#	;;
# *)
# esac

echo -n "Enter Month : "
read m

case $m in
1 | JAN | jan ) echo "Jan has 31 Days "
				;; 
2 | FEB | feb ) echo "Feb has 28 / 29"
				;;
3 | MAR |mar ) echo "March has 31 Days"
				;;
*) echo "I dont know"
esac






