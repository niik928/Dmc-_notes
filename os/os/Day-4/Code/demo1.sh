#!/bin/bash
# 1st line is Shebang Line
# scipt should contain name of shell program which will execute that script followed by #!

#Shell script is collection of commands along with programming constructs.
#Shell script syntax will differ from shell to shell.




# Comments in shell script begin with # symbol.
echo "Printing Message on terminal"
echo "Good Morning"

echo "Printing factor"
factor 24

echo "Printing Calendar of current month"
cal 

echo "Printing Directory contents of /"
ls /

echo -e -n "\nPrinting Linux kernel version --> "
uname -a