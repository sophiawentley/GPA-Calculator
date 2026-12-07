## Tools I Used

I used Claude to create the Java FX interface and help with parts of the original Java code I did not know how to do. I ran through a series of debugging, testing functionality, and customizing the application appearence to TCU's colors.

## What it got right

AI correctly calculated the GPA formating based on credit hours and letter grades using the switch method scale I input. It also taught me about writing different exceptaion handling to avoid errors without the program crashing. Additionally, it transformed my terminal program by writing the code for the visual application through JavaFX.

## What it got wrong

Initially, I wrote my code without exception handling which when debugging, the agent said would work. But when entering string instead of an integer value for the menu options, the program would result in erros. To fix this, I learned to used Integer.parseInt() and a continue statement to fix the issue. The agent also provided lots of errors when creating the FX version based on my original code, shown when Java couldn't find the JavaFX libraries. This was fixed by using a different path line to compile and run it. 

## What I had to understand myself

I learned about exception handling, try-catch blocks, array lists, and how JavaFX worked. I also manually verified the GPA calculation to ensure accuracy, especially when adding/removing classes.

## What I would do differently 

Next time, I would debug more often to find errors immediately instead of having them pile up. That delayed me during this project making it harder to complete. 