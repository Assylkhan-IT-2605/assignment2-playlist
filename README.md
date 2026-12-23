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

## 3. Questions

### Why may getArtist() return the object itself, while getSongs() must return a new array?

Artist is completely immutable (final fields, no setters). Returning the same reference is safe since the caller cannot change the artist’s state.

The internal array of a Playlist is mutable. If we returned the original array, the caller could insert nulls, change the order or break the count invariant. Therefore getSongs() always creates and returns a defensive copy of length count.

### Why is the link between Playlist and Song an aggregation?

A song continues to live even if it is removed from every playlist (or never added to any). The playlist only holds references to songs; it does not control their lifetime. That is the classic meaning of aggregation (shown with a hollow diamond in the UML diagram).

### One bug I met and how I fixed it

In the first version of `remove(int index)` I shifted the songs left but forgot to set the last occupied cell to `null`. I fixed it by adding `songs[count - 1] = null;` after decreasing `count`.


## 4. Screenshots of Tests
![LAbtests](docs/screenshots/LabTests.png)
![main1](docs/screenshots/Main1.png)
![main2](docs/screenshots/Main2.png)
