

========================================
- man grep
  - used for searching plain-text data for lines that match a specified pattern. The name stands for "Global Regular Expression Print."
- cat > taste.txt
- cat taste.txt 
- grep "cake" taste.txt 
  - used to search for the string "cake" in the file taste.txt. It will print all lines from the file that contain the word "cake."
- grep "is" taste.txt 
  
- grep -c "is" taste.txt 
  -  used to count the number of lines in taste.txt that contain the string "is."
- grep -n "is" taste.txt 
  - used to search for the string "is" in the file taste.txt and display the lines that contain it along with their line numbers
- grep -w "is" taste.txt
  -  used to search for the word "is" in the file taste.txt, ensuring that it matches whole words only.
- grep "Is" taste.txt 
  - used to search for the string "Is" in the file taste.txt. It will print all lines from the file that contain that exact string
- grep -i "Is" taste.txt
  -  used to perform a case-insensitive search for the string "Is" in the file taste.txt. It will return all lines that contain any variation of the word  
- grep -v "is" taste.txt
  -  used to search through taste.txt and print all the lines that do not contain the string "is."
- grep "^is" taste.txt 
  - used to search for lines in the file taste.txt that start with the string "is."
- grep "is$" taste.txt 
  - used to search for lines in the file taste.txt that end with the string "is."
- grep "^is$" taste.txt
  -  used to search for lines in the file taste.txt that contain only the word "is". In other words, it matches lines where "is" is the entire content of the line, with no other characters or spaces.
  - ^: Anchors the search to the start of the line.
  - is: The exact word being searched for.
  - $: Anchors the search to the end of the line.
    - Together, ^is$ specifies that the entire line must consist solely of the word "is", with no other characters on that line.

- cat > select.txt
- grep "dc" select.txt 
  - searches for the string "dc" in the file select.txt. It will return all lines that contain this string
- grep "dac" select.txt 
- grep "dmc" select.txt 
- grep "dec" select.txt 
  
- grep "d[ame]c" select.txt 
  -  is used to search for lines in the file select.txt that contain any of the following combinations: "dac", "dmc", or "dec". This is because the pattern [ame] matches any single character that is either "a", "m", or "e".
- grep "d[^ame]c" select.txt 
  - used to search for lines in the file select.txt that contain the string "d", followed by any character that is not "a", "m", or "e", followed by the character "c".
- grep "d.c" select.txt 
  - The command grep "d.c" select.txt searches for lines in the file select.txt that contain the letter "d", followed by any single character, followed by the letter "c".
    - grep: The command used for searching text.
    - d.c: The search pattern.
        - d and c are literal characters that must be matched exactly.
        - The dot . (period) is a wildcard character that matches any single character (except for newline characters).
        - 
- grep "d*c" select.txt 
  - The command will find and print lines in select.txt where the string includes "c" that may or may not have "d" before it.
- grep "d\*c" select.txt 
  - The command will return lines that include the exact sequence "d*c".
- grep "d[*]c" select.txt 
  - find exact string d*c.
- grep -F "d*c" select.txt 
  - When you run this command, grep will search through select.txt and return any lines that contain the exact substring d*c.

# fgrep, which is a variant of grep specifically designed to search for fixed strings.
- fgrep "dmc" select.txt 
  - "dmc": This is the fixed string being searched for in the file. Since fgrep does not interpret * as a wildcard, it searches for the exact substring d*c.
- cat repeat.txt
- cat > repeat.txt
- cat repeat.txt 
  
# --------------------------------------------------------------------------------
- grep "dc" repeat.txt 
  - used in Linux to search for the pattern "dc" in the file named repeat.txt.
- grep "dmc" repeat.txt 
- grep "dm?c" repeat.txt 
  - grep: A command-line utility used for searching plain-text data for lines that match a specified pattern.
  - "dm?c": This is the search pattern. Here's how it breaks down:
  - d: Matches the character d.
  - m?: The question mark (?) is a regex metacharacter that matches zero or one occurrence of the preceding character (m in this case). 
    - So this part matches either m or no m.
  - c: Matches the character c.
  - 
- grep -E "dm?c" repeat.txt 
====================================================================================
- egrep "dm?c" repeat.txt 
- egrep "dm+c" repeat.txt 
- --------------------------------------------------------
- egrep "dm{2}c" repeat.txt 
  - dm{2}c math exatly with dmmc
- egrep "dm{4}c" repeat.txt
  - matches with exactly dmmmc 
- egrep "dm{4,}c" repeat.txt
  - matches with exactly dmmmc 
- egrep "dm{,4}c" repeat.txt 
  - mather uptp 4 ocurances dmc,dmmc,dmmmmc,dmmmmmmmmm (no macth)
- egrep "dm{2,4}c" repeat.txt 
  - matches with dmmc ,dmmmm..
- egrep "d[m]c" repeat.txt 
- egrep "d(mm)c" repeat.txt 
- egrep "d(m){2}c" repeat.txt 
- egrep "d(m){3}c" repeat.txt 

=============================================================================

# multiuser command
- whoami     =>  used to display the current user's username
- who am i   =>  used to display information about your current terminal session
- w          =>  used to display information about users currently logged into the system and their processes
- who -w     => used to display information about all logged-in users, along with their login details and the terminal they are using
- tty        => used to print the file name of the terminal connected to standard input. 

- ps         => used to display information about the currently running processes on a system
- ps -e      => used to display all the processes currently running on the system
- 
=======================================================================================
# check threads
- ps -e -o pid,nlwp,cmd 
  -  used to display information about currently running processes. Here's a breakdown of the command:
  - ps: Displays information about active processes.
  - -e: Selects all processes.
  - -o: Specifies the output format, where you can define which columns to display.
  - pid: Displays the Process ID.
  - nlwp: Displays the number of lightweight processes (threads) associated with each process.
  - cmd: Displays the full command line of the process.
- ps -e -m -o pid,tid,nlwp
  - used to list all running processes with specific details about threads
  - ps: Displays information about processes.
  - e: Selects all processes.
  - m: Shows threads (TID) as if they were processes, listing them along with their parent process.
  - o: Specifies the output format.
    - pid: Displays the Process ID.
    - tid: Displays the Thread ID (each thread has a unique TID within a process).
    - nlwp: Displays the number of threads (Lightweight Processes) associated with each process.

==========================================================================











