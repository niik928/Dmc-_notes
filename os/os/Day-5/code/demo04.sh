#!/bin/bash


# File Conditionals
#	-e $path	:	true if path exist
#	-f $file	:	true if file is regular file
#	-d $file	:	true if file is directory file
#	-l
#	-p
#	-s
#	-c
#	-b
#	-r $file	:	true if file has read permissions
#	-w $file	:	true if file has write permissions
#	-x $file	:	true if file has execute permissions

echo -n "Enter path : "
read path

if [ -e $path ]
then
	echo "$path : exist"
	if [ -f $path ]
	then
		echo "path is regular file"
	elif [ -d $path ]
	then
		echo "path is directory file"
	else
		echo "path is something else"
	fi
else
	echo "$path : doesn't exist"
fi










