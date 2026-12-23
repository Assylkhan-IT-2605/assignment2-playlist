# Assignment 2 – Playlist

## 1. What the program does

This program implements the core of a simple music application using three classes: `Artist`, `Song` and `Playlist`.  
An `Artist` is immutable after creation — all its fields are final and there are no setters.  
A `Song` belongs to exactly one artist and keeps track of how many times it was played and liked.  
A `Playlist` stores songs in a fixed-order array of limited capacity; the same `Song` object can appear in several playlists at the same time.  
All fields are private (encapsulation), invalid input never crashes the program, and missing/impossible values are stored as neutral defaults (“Unknown artist”, 0, etc.).

**UML class diagram** (`docs/classes.png`):

![Class diagram](docs/classes.png)

- Aggregation (hollow diamond) between `Playlist` and `Song` — a song exists independently of any playlist.  
- Association between `Song` and `Artist` (many songs → one artist).

## 2. How to compile and run

```bash
javac -d out src/*.java
java -cp out Main
java -cp out LabTests
```

## 3. Screenshots of Tests
![Start](docs/screenshots/LabTests.png)
![Finish](docs/screenshots/Main2.png)


