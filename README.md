# Design Patterns

## Principles

### Identify the aspects of your application that vary and seperate them from what stays the same.
- Take the parts that vary and encapsulate them, so that later you can alter or extend the parts that vary without affecting those that don't.

### Program to interfaces not an implementation
- When creating an instance of a class we should declare the type to be a supertype of the class we want to instantiate. This ensures that we are not locked into using a specific implementation and that there is room for changing the implementation.
- “Program to an interface” really means “Program to a supertype.”
- Example:
    ```java
      //Programming to an implementation
      Dog d= new Dog();
      d.bark();
    ```
    ```java
      //Programming to an interface
      Animal animal= new Dog();
      animal.makeSound();
    ```

### Favour composition over inheritance
- Creating systems using composition gives you a lot of flexibility. Not only does it let you encapsulate a family of algorithms into their own set of classes, but it also lets you change behavior at runtime as long as the object you’re composing with implements the correct behavior interface.

### Strive for loosely coupled design between objects that interact.
- Loosely coupled designs allow us to build flexible OO systems that can handle change because they minimize the interdependency between objects.

### Classes should be open for extension but closed for modification (Open/Closed Principle).
- When building OO systems we should design it in such a way that it is easy to extend the system to add new features in future without having to modify existing code. This principle ensures that we don't accidentally break existing functionality by modifying working code.

### Higher level modules should not depend on lower level modules instead both should depend on abstraction (Dependency inversion principle).
- The dependency principle simply means that a higher level component shouldn't directly be interacting with a concrete low level component but it should be interacting with an interface of the low-level component. The “inversion” in the name Dependency Inversion Principle is there because it inverts the way you typically might think about your OO design.
  ![](./assets/dependency_inversion.png)

Notice that the low-level components now depend on a higher-level abstraction. Likewise, the high-level component is also tied to the same abstraction. So, the top-to-bottom dependency chart we drew a couple of pages back has inverted itself, with both high-level and low-level modules now depending on the abstraction.

### Talk only to your friends.
- When designing a system for any object, one has to be careful of the number of classes it interacts with and how it comes to interact with those classes.
- This principle prevents us from creating designs that have a large number of classes coupled together so that changes in one part of the system cascade to other parts. When you build a lot of dependencies between many classes, you are building a fragile system that will be costly to maintain and complex for others to understand.
- We should not call methods on objects that were returned from calling other methods. 

  ![](./assets/talk_only_to_friends.png)

### Don't call us we'll call you(The Hollywood Principle).
> The Hollywood Principle gives us a way to prevent “dependency rot.” Dependency rot happens when you have high-level components depending on low-level components depending on high-level components depending on sideways components depending on low-level components, and so on. When rot sets in, no one can easily understand the way a system is designed.

- With the Hollywood Principle, we allow low-level components to hook themselves into a system, but the high-level components determine when they are needed, and how. In other words, the high-level components give the low-level components the “don’t call us, we’ll call you” treatment.

- The template method pattern is a good example of implementing the Hollywood principle because the high level component, the abstract class that implements the template method controls the algorithm and only calls on the when they're needed for an implementatin of a method. 

### Single responsibility principle.
> A class should have only one reason to change.
- Every responsibility of a class is an area of potential change. More than one responsibility means more than one area of change. This priciple guides us to keep each class to a single responsibility.
>Cohesion is a term you’ll hear used as a measure of how closely a class or a module supports a single purpose or responsibility.
>We say that a module or class has high cohesion when it is designed around a set of related functions, and we say it has low cohesion when it is designed around a set of unrelated functions.
>Cohesion is a more general concept than the Single Responsibility Principle, but the two are closely related. Classes that adhere to the principle tend to have high cohesion and are more maintainable than classes that take on multiple responsibilities and have low cohesion.

## Strategy Pattern
> The startegy pattern defines a family of algorithms, encapasulates each one and makes them interchangeable. Strategy lets the algorithm vary independently from clients that use it.

- Favour composition over inheritance to assign behaviours to ojects. Composition allows for code reuse, avoiding duplicate code while with inheritance you have the same implementation of the method spread across subclasses. This means a slight change in the method would require you to track down all the classes that use it make changes in all of them.

  ![strategy pattern](./assets/strategy.png)
  ![](./assets/strategy_summary.png)

## Observer Pattern
> Observer defines one-to-many dependency between objects so that when one object changes state, all its dependents are notified and updated automatically.

- The observer pattern is a good example of loose coupling between objects.
  - The only thing the subject knows about the observers is that they implement the `Obeserver` interface. It doesn't need to know anything else about the observers.
  - We can add and remove observers at anytime without needing to make any changes to the subject.
  - We can reuse subjects and observers independently of each other.
  - Changes to either subject or observer will nor affect the other.
- In many cases it's better to allow the observer to pull data from the subject rather that the subject passing all the data to the observers via the `update()` method because some observers might not need all the data the subject is providing and if the `update()` method needs to be changed than you need to make the changes in all the observer classes too.

  ![](./assets/observer.png)
  ![](./assets/observer_summary.png)

## Decorator Pattern
> The decorator pattern attaches responsibilities to an object dynamically. Decorators provide a flexible alternative to subclassing for extending functionality.

The image below shows an example of decorating a `Beverage` object with codiments, things to note:
- `DarkRoast` is the base class and `Mocha` and `Whip` are decorators.
- You can think of decorator objects as wrappers.
- A DarkRoast wrapped in Mocha and Whip is still a Beverage and we can do anything with it we can do with a DarkRoast, including call its cost() method.

  ![](./assets/decorated_beverage.png)

Things to note about the decorator pattern from the above image:
- Decorators have the same supertype as the objects they decorate.
- You can use one or more decorators to wrap an object.
- Given that the decorator has the same supertype as the object it decorates, we can pass around a decorated object in place of the original (wrapped) object.
- The decorator adds its own behavior before and/or after delegating to the object it decorates to do the rest of the job.
- Objects can be decorated at any time, so we can decorate objects dynamically at runtime with as many decorators as we like.

  ![](./assets/decorator_pattern.png)

**A real-world example of the decorator pattern is the **Java I/O** package.**
  ![](./assets/java_io.png)

**If you have ever been overwhelmed by the large number of classes in the java.io package, that's a downside of using the decorator pattern. This pattern often result in a large number of small classes that can be overwhelming to a developer trying to use the Decorator-based API.**

  ![](./assets/decorator_summary.png)

## Factory Method Pattern
> The factory method pattern defines an interface for creating an object but lets subclasses decide which class to instantiate. Factory method lets a class defer instantiation to subclasses.

- A factory method handles object creation and encapsulates it in a subclass. This decouples the client code in the superclass from the object creation code in the subclass.

  ![](./assets/factory_method_up_close.png)

## Abstract Factory Pattern
> The abstract factory pattern provides an interface for creating families of related or dependent objects without specifying their concrete classes.

  ![](./assets/abstract_factory.png)

- While the factory method pattern uses inheritance to create objects the abstract factory pattern uses composition to create objects.

  ![](./assets/factory_summary.png)

## Singleton Pattern
> The singleton pattern ensures a class has only one instance and provides a global point of access to it.

- A singleton pattern has a private constructor to ensure that other classes cannot create an instance of it. To get an instance of the singleton class the singleton class defines `getInstance()` method that only creates an instance of the class if it hasn't already and returns that instance.

When using the singleton pattern in a multi-threaded environment, two or more threads calling the singleton objects `getInstance()` method could endup with seperate instances of the object, which violates the pattern. To prevent this we can:
- `synchronize` the `getInstance()` method.
  ```java
    public static synchronized SingletonObject getInstance(){...}
  ```
  **Although effective this approach has a `synchronization` overhead and is not recommended if a high-traffic part of the code uses `getInstance()`.**

- Eager instantiation, instantiate the object beforehand and return that instance on calls to `getInstance()`
  ```java
    private static Singleton instance= new Singleton();
    public static Singleton getInstance(){
      return instance;
    }
  ```
  **This approach in not recommended if `Singleton` is a complex large class** 

- Double checked locking, this approach is more efficient since it allows the `synchroniced` `getInstance()` method to be called only if an instance of the class doesn't exist.

  ```java
    private volatile static singleton instance;
    public static Singleton getInstance(){
      if(instance == null){
        synchronized(Singleton.class){
          if(instance == null){
            instance= new Singleton();
          }
        }
      }
    }
  ```

  ![](./assets/singleton_summary.png)

## Command Pattern
> The command pattern encapsulates a request as an object, thereby letting you parameterize other objects with different requests, queues or log requests and support undoable operations.

![](./assets/command.png)

**When you need to decouple an object making requests from the objects that knows how to perform the requests, use the command pattern.**

### Command pattern class diagram
![](./assets/command_pattern_class_diagram.png) 

## Adapter Pattern
> The adapter pattern converts the interface of a class into another interface that clients expect. Adapter lets classes work together that couldn't otherwise due to incompatible interfaces. 

- Adapter allows the client to call on the adaptees methods via the target.
- The adapter inherits the target interface.
- The adapter composes the adaptee. 
- The adapter pattern allows us to use a client with an incompatible interface by creating an Adapter that does the conversion. This acts to decouple the client from the implemented interface, and if we expect the interface to change over time, the adapter encapsulates that change so that the client doesn’t have to be modified each time it needs to operate against a different interface.

  ![](./assets/adapter_class_diagram.png)


## Facade Pattern
> The facade pattern provides a unified interface to a set of interfaces in a subsystem. Facade defines a higher-level interface that makes the subsystem easier to use.

- The facade pattern allows you to decouple your client implementation from any one subsystem. If there is a change in any of the subsystems the client code doesn't need to change, only the facade needs to change.
- The purpose of the facade pattern is to make a subsystem easier to use through a simplified interface.

  ![](./assets/facade_class_diagram.png)

  ![](./assets/adapter_facade_summary.png)

## Template Pattern
> The template method pattern defines the skeleton of an algorithm in a method, defering some steps to subclasses. Template method lets subclasses redefine certain steps of an algorithm without changing the algorithms structure.  

- This pattern is all about creating a template for an algorithm. What’s a template? As you’ve seen it’s just a method; more specifically, it’s a method that defines an algorithm as a set of steps. One or more of these steps is defined to be abstract and implemented by a subclass. This ensures the algorithm’s structure stays unchanged, while subclasses provide some part of the implementation.

  ![](./assets/template_class_diagram.png)

  ![](./assets/template_summary.png)  

## Iterator Pattern
> The iterator pattern provides a way to access the elements of an aggregate object sequentially without exposing its underlying representation.
- The iterator pattern relies on an interface called Iterator.
- A collection means a group of objects, they might be stored in very different data structures like lists, arrays or hash maps. They are also called AGGREGATES.
- The Iterator Pattern allows traversal of the elements of an aggregate without exposing the underlying implementation.
- It also places the task of traversal on the iterator object, not on the aggregate, which simplifies the aggregate interface and implementation, and places the responsibility where it should be.

![](./assets/iterator_class_diagram.png)

## Composite Pattern
> The Composite Pattern allows you to compose objects into tree structures to represent part-whole hierarchies. Composite lets clients treat individual objects and compositions of objects uniformly.
- The composite pattern allows us to build structures of objects in the form of trees that contain both compositions of objects and individual objects as nodes.
- The Composite Pattern allows you to compose objects into tree structures to represent part-whole hierarchies. Composite lets clients treat individual objects and compositions of objects uniformly.
- The composite pattern takes the **single responsibility principle** and trades it for transparency. By allowing the Component interface to contain the child management operations and the leaf operations, a client can treat both composites and leaves uniformly; so whether an element is a composite or leaf node becomes transparent to the client.

![](./assets/composite_class_diagram.png)

## State Pattern
> The state pattern allows an object to alter its behaviour when its internal state changes. The object will appear to change its class.
- With the State Pattern, we have a set of behaviors encapsulated in state objects; at any time the context is delegating to one of those states. Over time, the current state changes across the set of state objects to reflect the internal state of the context, so the context’s behavior changes over time as well. The client usually knows very little, if anything, about the state objects.
- With Strategy, the client usually specifies the strategy object that the context is composed with. Now, while the pattern provides the flexibility to change the strategy object at runtime, often there is a strategy object that is most appropriate for a context object.
- Think of the State Pattern as an alternative to putting lots of conditionals in your context; by encapsulating the behaviors within state objects, you can simply change the state object in context to change its behavior.
- The client never directly interacts with the state, the states are used by the context to represent its internal state and behaviour, hence all requests to the states com from the context.

![](./assets/state_pattern_class_diagram.png)
