REM  File: run.bat
REM  Purpose:
REM      This automated batch script compiles and runs your Java program.
REM      It works with the following project structure:
REM
REM          PeopleSimulator/
REM              run.bat
REM              src/
REM                  Person.java
REM                  MainApp.java
REM
REM      Double-click this file to compile and run the program instantly.

REM STEP 1: Move into the "src" folder where .java files are located.

REM The "cd" (change directory) command enters the folder that stores
REM Person.java and MainApp.java so the compiler can find them.
cd src

REM STEP 2: Compile both Java source files.
REM javac = Java Compiler
REM The following files must be compiled:
REM     - Person.java      (contains Person, Professor, Student classes)
REM     - MainApp.java     (contains the main method to run the program)
REM If there are compilation errors, they will appear here.
javac Person.java MainApp.java

REM STEP 3: Run the Java program.
REM java MainApp
REM     - Runs the MAIN CLASS containing the main() method.
REM     - The MainApp class uses Person, Professor, and Student classes.
java MainApp

REM STEP 4: Pause the terminal so you can read the program output.
REM Without "pause", the window closes instantly after running,
REM and you wouldn't be able to see the results.
pause