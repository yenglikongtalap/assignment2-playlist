# Assignment 2: Playlist

This project implements the core logic of a small music application in Java. It consists of three main classes: an immutable Artist, a Song that tracks its own plays and likes, and a Playlist backed by a fixed-size array. Every class protects its data with private fields and safe default values, so invalid inputs like empty names, null references, or out-of-range numbers never crash the program. Songs can also be placed into multiple playlists at the same time while keeping a single shared play and like count.

![UML Class Diagram](docs/classes.png)

## How to Compile and Run
Open a terminal in the project root folder (assignment2-playlist) and run:

javac -d out src/*.java
java -cp out Main
java -cp out LabTests
## Screenshots

### Main Program Output

![Main output](docs/screenshots/main.png)

### Lab Tests

![LabTests output](docs/screenshots/tests.png)


Reflections
Why getArtist() can return the object itself, while getSongs() must return a new array:
An Artist object cannot be changed after creation because all of its fields are final and there are no setters. Returning it directly is completely safe since outside code has no way to modify it. On the other hand, Playlist stores its tracks in a regular array Song[], and arrays in Java are mutable. If getSongs() returned the original array, anyone could overwrite an element with null or swap songs around from outside the class, breaking the playlist's internal state. Returning a new array copy prevents that.

Why the link between Playlist and Song is an aggregation:
A song does not depend on a playlist to exist. In Main, for example, the same Stateside song object is added to both the Midnight and Sunrise playlists. Removing it from one playlist or discarding a playlist altogether does not delete the song itself, and its plays and likes stay in sync everywhere it appears.

One bug I ran into and how I fixed it:
While setting up and testing the program in Windows PowerShell, the em-dash (—) inside Song.toString() printed as a question mark (?) in the console output because of character encoding. Also, I had to be careful to run the commands from the right inner assignment2-playlist directory where src/ lives so javac could find the Java files. Switching to a plain hyphen (-) and checking the working directory solved those issues cleanly.

AI Use
I used an AI chat assistant outside the IDE (inline AI code completion in IntelliJ IDEA was disabled) to better understand OOP topics such as immutability, encapsulation, and object relationships, to double-check parts of the code I was unsure about, and to check the correctness of my UML class diagram. I wrote and ran the project, captured the screenshots, and pushed the repository to GitHub myself.