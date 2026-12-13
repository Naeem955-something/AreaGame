
# 📐 Abstract Shape Area Calculator

A **Java console application** to calculate **areas of different shapes** (Rectangle, Square, Circle) using **abstract classes** and **inheritance**.

---

## 🎬 Demo Video

<video src="https://github.com/Naeem955-something/AreaGame/raw/main/media/AreaGame_Showcase.mp4" controls preload="metadata" width="600"></video>

▶️ **[Watch the full demo video (≈2 min, AI-narrated)](media/AreaGame_Showcase.mp4)**

---

## ✨ Features

* 📏 **Rectangle** → Calculate area by length × breadth
* 🟥 **Square** → Calculate area by length²
* ⚪ **Circle** → Calculate area by π × radius²
* 🧩 Demonstrates **abstract class & method implementation**
* 🔄 Console-based menu input

---

## 📂 Structure

```
Abstract/
├── Shape.java       # Abstract class with area methods
├── Rectangle.java   # Abstract subclass for rectangles
├── Area.java        # Concrete class implementing area calculations
└── Main.java        # Main program for user interaction
```

**Relationships:**

* `Shape` → abstract base class
* `Rectangle` → abstract subclass
* `Area` → concrete class implementing `Shape` methods

---

## 🚀 How to Run

1. Compile all Java files:

```bash
javac Abstract/*.java
```

2. Run the main program:

```bash
java Abstract.Main
```

3. Follow prompts to select shapes and enter dimensions.

---

## 💡 Notes

* Uses **abstract methods** for flexibility.
* Supports **Rectangle, Square, and Circle**.
* Continuously accepts input until user exits.

---

## 🌟 Future Enhancements

* Add **more shapes** (Triangle, Trapezoid, etc.)
* Add **GUI interface**
* Validate **input values** (no negative lengths/radius)

---


