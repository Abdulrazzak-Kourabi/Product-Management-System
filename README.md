The system models a simplified business inventory scenario where products are created, modified, categorized, and queried efficiently.

Each class has one well-defined role.

Example:

Product → stores product attributes

Category → represents classification

ProductManager → handles product operations

The Input was validated and all common exceptions like Null objects, negative input are handled.

* Architecture:

1) UI layer:
 Handles user interaction (Swing based)
 Collects input 
 Displays output
 Delegates operations to logic components 

2) Domain Layer (Core Logic)


Contains business rules (add/remove products, modify, add tasks....etc)
Manages products and categories
Validates constraints
Executes operations


collections like Hashmaps and arraylists were used to store and manage input.

future improvements could include:

1) Hash-based indexing → O(1) average

2) Binary search (sorted lists) → O(log n)

3) buidling a service or middle layer to reduce logic-UI coupling issues which as a result prevents manual modification in the UI classes.
for example, you could see inside of the Supervisorframe and the directorframe, direct object creation, validation and calls to core logic classes like Factory Class, which could have been done inside of additional added service classes in order to separate the UI logic from the validation and transition code.

The Username and Password were hardcoded since the project main goal is to apply OOP principles and exception handling and Java I/O (CSV)
Supervisor@gamial.com
Supervisor

Director@gmail.com
Director







