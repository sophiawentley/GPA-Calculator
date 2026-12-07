# Sophia's GPA Calculator

An interactive GPA calculator that collects data from a user about their classes, credit hours, and grades, calculating a final GPA.

## What it does

This program helps college students easily calculate their semester GPA using a 4.0 scale. Users can enter as many classes as they like, credit hours, select grades, remove classes, calculate it, and reset the program.

I created this with two versions. First, I initially wrote the code to be a terminal based calculator (GPACalculator.java). Then, I used JavaFX to create an application of it (GPACalculatorFX.java).

##Screenshot 

![GPA Calculator Screenshot](screenshot.png)

## How to run it 

Terminal Version 
Open terminal in a project folder and enter:
javac GPACalculator.java
java GPACalculator

JavaFX Version (mac)
Open terminal in a project folder and enter:
-javac --module-path "$PATH_TO_FX" --add-modules javafx.controls GPACalculatorFX.java
java --module-path "$PATH_TO_FX" --add-modules javafx.controls --enable-native-access=javafx.graphics GPACalculatorFX

(Program requires JDK 26, JavaFX for the application version, and VS Code/IntelliJ or another terminal)

## What I'd add next

I would add a option that could include multiple semesters and a way to edit existing classes rather than removing them.

