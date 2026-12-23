# Assignment 2 - Playlist

## 1. Project Description

This project is a simple music playlist management system written in Java.
It allows users to create artists, songs and playlists, track plays and likes,
and calculate the total duration of a playlist. Songs can be added, removed
and moved within playlists. The same song object can belong to multiple
playlists. The project demonstrates encapsulation, immutability, association
and aggregation in object-oriented programming.

### UML Class Diagram

![UML Class Diagram](docs/classes.png)

## 2. How to Compile and Run

Requirements: Java 17 or newer.

Compile the project:

```bash
javac -d out src/*.java
```

Run the main program:

```bash
java -cp out Main
```

Run the tests:

```bash
java -cp out LabTests
```

### Main Program Output

![Main Output part1](docs/screenshots/main1.png)
![Main Output part2](docs/screenshots/main2.png)
![Main Output part3](docs/screenshots/main3.png)

### LabTests Output

![Test Results](docs/screenshots/tests.png)

## 3. OOP Concepts

### Encapsulation and Immutability

All fields in the classes are private, so they cannot be changed directly
from outside the class. The Artist class is immutable because all its fields
are final, and it has no setters.

The getArtist() method can return the original Artist object because its
fields cannot be changed after creation.

However, getSongs() must return a new array because arrays are mutable.
If it returned the original array, someone could change or remove its
elements without using the Playlist methods. The returned array contains
the same Song objects, but changing the array itself does not affect
the original playlist.

### Aggregation

The relationship between Playlist and Song is aggregation because a song
can exist independently of a playlist. The same Song object can be added
to multiple playlists. When its play count changes, the change is visible
in all playlists containing that song. Removing a song from one playlist
does not remove it from another playlist.

### Bug and Solution

Because of the problem with authentication in GitHub in Goggle, I could not push local commits to repository. I used ChatGPT to remove my second/personal account, used Microsoft Edge and log in inro my corporative account, and successfully pushed local commits. I also ran into typographical error in LabTests. To solve it I looked closely into code, to see why it outputs 3 fails.   

## 4. AI Usage

I used ChatGPT to help me understand the assignment requirements,
set up Git and GitHub, prepare artist and song information, review
the Playlist class, create the UML diagram and prepare the README.

AI code completion in the IDE is disabled.
