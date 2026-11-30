
# FoodSaver: Food Waste Management System

## 1. Introduction

FoodSaver is a Java-based desktop application developed to address food waste and promote responsible food management. The system helps users manage food inventory, record food donations, track food waste, and generate sustainability reports.

The project supports **United Nations Sustainable Development Goal 12 (SDG 12): Responsible Consumption and Production**, which encourages sustainable resource use and waste reduction.

## 2. Objectives

- Manage food inventory efficiently.
- Monitor food expiry dates.
- Record food donations and track donated quantities.
- Record and monitor food waste.
- Generate sustainability reports.
- Encourage responsible food consumption and waste reduction.

## 3. Technologies Used

- **Programming Language:** Java
- **GUI Framework:** Java Swing
- **Data Storage:** Text files (.txt)
- **Date Handling:** Java LocalDate
- **Collections:** ArrayList
- **IDE:** Visual Studio Code

## 4. Main Features

### Dashboard
Displays an overview of food inventory, total donations, food waste, and items nearing expiry.

### Food Inventory
Allows users to add, view, and delete food items while monitoring their quantities and expiry status.

### Donation Management
Records food donations, identifies recipients, and automatically reduces the available inventory quantity.

### Waste Tracking
Records wasted food, including the quantity and reason for waste, while updating the inventory.

### Sustainability Reports
Generates reports containing:
- Total remaining food inventory
- Total donated food
- Total wasted food
- Food rescue rate
- Near-expiry inventory
- Expired inventory

The system also provides recommendations based on the recorded data.

## 5. Object-Oriented Programming

FoodSaver demonstrates the following OOP concepts:

- **Encapsulation:** Private attributes and public getter/setter methods.
- **Inheritance:** PerishableFood and PackagedFood inherit from FoodItem.
- **Polymorphism:** Subclasses override methods such as getFoodType() and getStorageAdvice().
- **Abstraction:** FoodItem is an abstract class containing abstract methods.
- **Collections:** ArrayList is used to manage food, donation, and waste records.

## 6. Data Persistence

FoodSaver uses text files to store application records:

- `foods.txt` - Food inventory records.
- `donations.txt` - Donation records.
- `waste.txt` - Food waste records.

The application loads saved records when it starts and updates the files when records are modified. This allows data to remain available after closing and reopening the application.

## 7. Project Structure

```text
FoodSaver/
├── src/
│   └── foodsaver/
│       ├── Main.java
│       ├── model/
│       ├── manager/
│       ├── storage/
│       ├── reports/
│       ├── gui/
│       └── utils/
├── data/
│   ├── foods.txt
│   ├── donations.txt
│   └── waste.txt
├── docs/
│   └── UML/
├── .gitignore
└── README.md
```

## 8. How to Run

### Requirements
- Java Development Kit (JDK) installed.
- Java-compatible IDE or terminal.

### Compile

Open the terminal in the FoodSaver project directory and run:

```bash
javac -d out $(find src -name "*.java")
```

### Run

```bash
java -cp out foodsaver.Main
```

## 9. Testing

The following functions were tested:

- Adding and deleting food inventory records.
- Recording donations using food IDs.
- Automatically reducing inventory after donations.
- Recording food waste.
- Updating inventory after recording waste.
- Generating sustainability reports.
- Saving and loading records after restarting the application.

## 10. Limitations

- The application uses local text files instead of a database.
- It does not connect to real food donation organizations.
- It does not include online user authentication.
- It does not provide automatic notifications for expiring food.

## 11. Conclusion

FoodSaver demonstrates how a Java-based application can help manage food resources, encourage food redistribution, and monitor food waste. By providing inventory management, donation tracking, waste monitoring, and sustainability reporting, the system supports the objectives of SDG 12: Responsible Consumption and Production.
```

---

## Final folder check

Your root folder should look like this:

```text
FoodSaver/
├── src/
├── data/
├── docs/
├── .gitignore
└── README.md
```

**One important note:** The README describes the features currently implemented. Don't claim online authentication, database integration, or real charity connections.

Once these two files are saved, we can move to the GitHub upload and final repository check.