Builder Design Pattern
The Builder Design Pattern is a creational design pattern that allows for the step-by-step 
construction of complex objects. It separates the construction of an object from its 
representation, enabling the same construction process to create different representations.

Why use the Builder Pattern?
In Java, when a class has many attributes (some required, some optional),
we often face the "Telescoping Constructor" problem. This results in multiple 
constructors with varying parameters, making the code hard to read and maintain.

The Solution (Builder)
The Builder pattern provides a way to build the object using a fluent API (method chaining),
making the code much more readable.

Pros,Cons
Immutability: The resulting object can be made immutable.,Code Duplication: You have to mirror fields in both the Class and the Builder.
Readability: Method chaining is easy to follow.,Boilerplate: Requires significantly more lines of code.
Flexibility: You can vary the parameters passed to the object.,Complexity: Might be overkill for simple objects.