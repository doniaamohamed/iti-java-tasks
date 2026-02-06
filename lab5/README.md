Java GUI & Multithreading Lab
This lab contains a set of exercises focused on Java Graphical User Interface (GUI) and Multithreading concepts using Swing and the Runnable interface.

Exercises
1. Real-time Digital Clock
Created a panel that displays the current date and time.

Implemented a background thread to refresh the time every second.

Used repaint() to update the UI dynamically without flickering.

Concepts used:

java.util.Date

Multithreading (Thread & Runnable)

paintComponent overrides

2. Animated Text Movement
Implemented a panel that renders a custom string.

Created logic to move the text horizontally across the screen.

Managed coordinate updates within a continuous loop.

Concepts used:

g.drawString()

Coordinate manipulation (X-axis)

Thread Sleep for animation pacing

3. Bouncing Ball Animation
Developed a full animation of a ball moving in a 2D space (X and Y axes).

Implemented collision detection logic to bounce the ball off the frame edges.

Used getWidth() and getHeight() to ensure the ball stays within the dynamic boundaries of the window.

Concepts used:

Collision Detection (Boundary Checking)

Velocity and Direction reversal

g.fillOval() for rendering

Technologies
Java SE (Swing & AWT)

Multithreading (Concurrency)

Object-Oriented Programming (Inheritance)

Notes
These exercises were implemented to demonstrate the ability to create interactive and animated desktop applications using Java, focusing on how background threads interact with the Main UI thread.