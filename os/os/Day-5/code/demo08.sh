#!/bin/bash

packages=("ncal", "vim", "rename", "gcc", "jdk")

echo "Updating package sources list...."
sudo apt-get update

#$?
#An exit status of 0 means the command was successful.
#A non-zero exit status (typically 1 or higher) indicates that an error occurred

if [ $? -ne 0 ]
then
	echo "Package sources list is not upadated..."
	exit
fi

echo "Installing packages from list....."
for pkg in ${packages[*]}
do
	echo "$pkg is installing...."
	sudo apt-get install $pkg
	if [ $? -ne 0 ]
	then
		echo "$pkg is not installed"
	fi
done