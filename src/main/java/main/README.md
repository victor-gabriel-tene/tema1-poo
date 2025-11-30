# TerraBot

An intelligent robot that navigates a grid-based ecosystem, interacts with
other entities, gathers data about the environment and contributes to the
improvement of life conditions on the new plant.

---

## Table of Contents

1. [Package Hierarchy](#package-hierarchy)
2. [Class Hierarchy](#class-hierarchy)
3. [Class Responsabilties](#class-responsibilities)
4. [Data Structures](#data-structures)
5. [Advanced Java Mechanisms](#advanced-java-mechanisms)

---

## Package Hierarchy

```
fileio/                     → JSON Data Models
main/                       → The application
├── Main.java               → Entry point
├── entities/               → Entity hierarchy
│   ├── Entity.java         → Basic entity
│   ├── Air.java            → Air specialized entity
│   ├── Soil.java           → Soil specialized entity
│   ├── Water.java          → Water specialized entity
│   ├── Plant.java          → Plant specialized entity
│   ├── Animal.java         → Animal specilized entity
│   ├── airtypes/           → Air implementations
│   ├── soiltypes/          → Soil implementations
│   ├── planttypes/         → Plant implementations
│   └── animaltypes/        → Animal implementations
└── computing/              → Processing engine
    ├── Handler.java        → Command dispatcher
    ├── commands/           → Command implementations
    ├── io/                 → Input/output handlers
    └── map/                → Grid management
```

---

## Class Hierarchy

### Entity Inheritance Tree

```
Entity
  │
  ├── Air → [DesertAir, MontainAir, PolarAir, TemperateAir, TropicalAir]
  │
  ├── Soil → [DesertSoil, ForestSoil, GrasslandSoil, SwampSoil, TundraSoil]
  │
  ├── Water
  │
  ├── Plant → [Algae, Fern, FloweringPlant, GymnospermsPlant, Moss]
  │
  └── Animal → [Carnivores, Detritivores, Herbivores, Omnivores, Parasites]
```

## Class Responsibilities

### fileio - JSON Data Parsing
- **InputLoader**:
	- Reads JSON data and parses it into SimulationInput objects.
- **Input classes**:
	- Represents the data for each specific input type.
- **PairInput**:
	- Represents (x, y) coordinates.

### main - The Application
- **Main**: 
	- Represents the entry point of the application.
	- Uses the *Handler* to run the application.

### main/computing - Processing engine
- **Handler**:
    - Represents the command dispatcher of the application.
    - Environmental interactions and weather modifications are handled before
    any commands are executed at each timestamp.
    - Routes the execution to the appropriate handlers based on the received
    command.
- **Simulation**:
  - Initializes a simulation.
  - Stores the internal data for the running simulation.
  - Terminates a simulation and resets the internal data.
- **TerraBot**:
  - Implements the TerraBot's behavior and functionality: 
    1. moving (the robot moves to a new cell on the map)
    2. recharging (the robot's battery charges and thus the simulation halts)
    3. scanning entities (the robot scans entities enabling them to interact
    with each other)
    4. learning facts (the robot learns new facts that can help him improve
    the environment)
    5. improving the environment (the robot improves the environment using the
    items in his inventory and his knowledge database)
- **Environment**: 
  - Handles the ecosystem interactions during each timestamp:
    - Air → Animal (the animal becomes sick when the air is toxic)
    - Soil → Plant (the plant grows)
    - Water → Air (the air humidity increases)
    - Water → Soil (the soil water retention increases)
    - Water → Plant (the plant grows)
    - Plant → Air (the oxygen level increases)
    - Animal → Soil (the soil organic matter increases if the animal is fed)
    - Animal → Water (the animal drinks water)
    - Animal → Plant (the animal eats the plant)
    - Animal → Animal (the animal eats another animal)
- **Weather**: 
  - Brings weather modifications to the current simulation affecting the
  environment.
  - Updates the environment (the air quality) based on the current weather
  conditions during each timestamp.
- **Printer**: 
  - Implements the printing commands.
  - Can print the environment conditions of a cell, the entire map, 
  the TerraBot's battery capacity and the TerraBot's knowledge database.
- **InputHandler**: 
  - Loads and converts the JSON data into the internal data of the current
  simulation using Jackson.
  - Loads map dimensions, the maximum TerraBot's battery capacity and each cell
  of the map (all entities that reside on that cell).
- **OutputHandler**:
  - Creates the JSON object for different kinds of output using Jackson.
  - Has specialized output methods for:
    - basic output
    - environment conditions output
    - map output
    - knowledge database output
- **Cell**: 
  - Defines the map cell holding up to 5 entity types:
    1. Air
    2. Soil
    3. Water
    4. Plant
    5. Animal

### main/entities/ - Entity Implementations
- **Entity**: 
  - Abstract base class defining all the common functionality.
- **Air - Soil - Water - Plant - Animal**: 
  - Abstract/concrete implementations of Entity.
- **Type-specific subclasses**:
  - Specialized classes that implement specific behaviour per entity type.

---

## Data Structures

The TerraBot uses two primary data structures for managing its items and 
knowledge:

- **ArrayList\<Entity\> inventory**:
  - Stores every scanned entity that the robot has encountered throughout the
  current simulation.
  - Uses these items together with the gathered knowledge in order to improve 
  the environment.

- **HashMap<String, ArrayList\<String\>> facts**: 
  - Represents a knowledge database where each key represents an entity name
  and the associated value is a list of specific facts regarding that entity.
  - Allows the TerraBot to accumulate data over time and make informed 
  decisions about environment improvements.

---

## Advanced Java Mechanisms

- **Encapsulation**: 
  - Implemented through private fields with public getter/setter methods across 
  all classes.
  - Offered restricted access, while also protecting the internal state of each
  object from unintended modifications.

- **Inheritance**:
  - Implemented through the multi-level inheritance chain of the entities.
  - Improves code reusability and provides a hierarchical organization.

- **Polymorphism**: 
  - Implemented through the entity hierarchy which uses method overriding for
  type-specific behavior.
  - Each entity type has both common and unique properties and computing 
  algorithms.

- **Abstract Classes**: 
  - Implemented through Entity, Air, Soil, Plant and Animal classes
  - They define abstract contracts that subclasses must implement,
  enforcing consistent interfaces across the hierarchy.

---
