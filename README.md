🎮 Static Factory – Object-Oriented Game System

A modular, extensible Java-based game system built using object-oriented design principles. This project focuses on designing scalable game mechanics, implementing reusable components, and applying clean architecture practices to support future feature expansion.

🚀 Overview

Static Factory is a text-based rogue-like game where the player navigates an environment, collects resources, interacts with dynamic entities, and survives against hostile creatures.

The system is designed with a strong emphasis on:
- Object-Oriented Design (OOP)
- Extensibility and maintainability
- Separation of concerns
- Behaviour-driven architecture

⚙️ Tech Stack
- Java – Core implementation
- OOP Principles – Abstraction, inheritance, polymorphism
- UML – Class diagrams & design modelling
- Git – Version control

🧩 Core Features

📦 Inventory & Resource System
- Dynamic item system supporting pickup, drop, and storage
- Handles multiple item types (scraps, consumables, weapons)
- Designed for easy extension of new item behaviours

  
🌱 Event-Driven Environment
- Time-based entity lifecycle (e.g. plant growth stages)
- Probabilistic spawning of items within the environment
- Encapsulated logic for environment updates per game tick

  
🤖 Behaviour-Based AI System
- Modular AI behaviours (e.g. wandering, attacking)
- Context-aware enemy interactions based on proximity
- Easily extendable for new enemy types and behaviours

  
⚔️ Combat & Interaction System
- Multiple interaction modes (weapon-based and unarmed combat)
- Accuracy-based damage system
- Consumables affecting player state (e.g. health restoration)

  
🏗️ System Design Highlights
- Applied SOLID principles to ensure modular and maintainable architecture
- Leveraged polymorphism to eliminate rigid conditional logic
- Designed extensible entity and behaviour systems to support future features
- Reduced coupling between components through clear responsibility separation
- Avoided common design issues (e.g. excessive instanceof, tight coupling)


📁 Project Structure
```
FIT2099_A2r/
│
├── docs/                         # Design documents and diagrams
│   └── design/
│       ├── assignment1/
│       ├── assignment2/
│       ├── assignment3/
│       ├── AttackAction.png
│       ├── engine.png
│       └── game.png
│
├── src/                          # Source code
│   └── edu.monash.fit2099/
│       ├── demo/                 # Demo implementations
│       │   ├── conwayslife/
│       │   └── mars/
│       │       ├── actions/
│       │       ├── actors/
│       │       ├── behaviours/
│       │       ├── grounds/
│       │       ├── items/
│       │       ├── Application.java
│       │       └── DemoCapabilities.java
│       │
│       ├── engine/               # Core game engine
│       │   ├── actions/
│       │   ├── actors/
│       │   │   ├── attributes/
│       │   │   ├── Actor.java
│       │   │   ├── ActorLocationsIterator.java
│       │   │   ├── Behaviour.java
│       │   │   └── Wallet.java
│       │   ├── capabilities/
│       │   ├── displays/
│       │   ├── items/
│       │   ├── positions/
│       │   ├── weapons/
│       │   └── GameEntity.java
│       │
│       └── game/                 # Game-specific logic
│           ├── actions/
│           ├── behaviours/
│           ├── enemies/
│           ├── grounds/
│           ├── items/
│           ├── monologues/
│           ├── sellables/
│           ├── utilities/
│           ├── Ability.java
│           ├── Application.java
│           ├── Humanoid.java
│           ├── Player.java
│           └── Status.java
│
├── out/                          # Compiled output files
├── .gitignore
├── README.md
└── FIT2099_A2r.iml

```


▶️ Running the Project
```
Run the Application class using IntelliJ IDEA or any Java IDE
```
- Terminal-based interface
- No additional setup required beyond Java environment


💡 Key Engineering Takeaways
- Designed a scalable system architecture supporting incremental feature expansion
- Translated UML designs into production-level code structure
- Built reusable and modular components using clean OOP practices
- Improved ability to design systems that balance flexibility and simplicity

  
📌 Note

This project was developed as part of a software engineering course, with a focus on applying industry-relevant design principles to a medium-scale system.
