# Assignment 1 - OOP (Java)

Simple Java program that reads 10 point coordinates from `src/source.txt`, creates a `Shape`, and calculates its perimeter, average side length, and longest side length.

## Project Structure

```
assignment1/
├── src/
│   ├── models/
│   │   ├── Point.java
│   │   └── Shape.java
│   ├── MyApplication.java
│   └── source.txt
├── .gitignore
└── README.md
```

## How to Run

```bash
javac -d out src/models/Point.java src/models/Shape.java src/MyApplication.java
java -cp out MyApplication
```
