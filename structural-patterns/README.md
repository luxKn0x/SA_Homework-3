Structural Design Patterns in Java

Overview



This project demonstrates the seven Structural Design Patterns implemented in Java.

Structural patterns focus on how classes and objects are composed to form larger structures while keeping the system flexible, maintainable, and loosely coupled.



Each pattern is implemented as a standalone, runnable Java module with its own main() method that acts as client code and demonstrates the pattern’s behavior through console output.



Project Structure

structural-design-patterns/

├── BridgeDemo.java

├── CompositeDemo.java

├── DecoratorDemo.java

├── FacadeDemo.java

├── FlyweightDemo.java

└── ProxyDemo.java


Each file:



Is independent



Contains one public class



Can be compiled and executed on its own


1\. Bridge Pattern — BridgeDemo.java

What it is



The Bridge Pattern separates an abstraction from its implementation so that both can vary independently.



What this module does



It decouples a remote control abstraction from the device it controls.



How it works



RemoteControl is the abstraction



Device is the implementation interface



TV is a concrete implementation



The remote delegates work to the device instead of hard-coding behavior



Key takeaway



You can add new remotes or devices without modifying existing code.



2\. Composite Pattern — CompositeDemo.java

What it is



The Composite Pattern allows clients to treat individual objects and compositions of objects uniformly.



What this module does



It models a file system hierarchy with files and folders.



How it works



FileSystemComponent is the common interface



FileLeaf represents individual files



FolderComposite represents folders containing files or other folders



Recursive display() calls traverse the tree



Key takeaway



Clients interact with a tree structure using a single interface.



3\. Decorator Pattern — DecoratorDemo.java

What it is



The Decorator Pattern dynamically adds responsibilities to an object without modifying its class.



What this module does



It adds SMS notification functionality on top of an existing email notification.



How it works



Notification is the base interface



EmailNotification is the core implementation



SMSNotificationDecorator wraps another Notification



The decorator adds behavior before or after delegating the call



Key takeaway



Behavior can be extended at runtime instead of using inheritance.



4\. Facade Pattern — FacadeDemo.java

What it is



The Facade Pattern provides a simplified interface to a complex subsystem.



What this module does



It simplifies a travel booking process involving room and flight booking subsystems.



How it works



RoomBooking and FlightBooking are subsystem classes



BookingFacade exposes a single high-level method



The client interacts only with the facade



Key takeaway



The facade reduces complexity and shields clients from subsystem details.



5\. Flyweight Pattern — FlyweightDemo.java

What it is



The Flyweight Pattern reduces memory usage by sharing common object state among many objects.



What this module does



It shares tree type data (name and color) across multiple tree instances.



How it works



TreeType stores intrinsic (shared) state



TreeFactory caches and reuses flyweight objects



Multiple calls return the same instance for identical data



Key takeaway



Large numbers of similar objects can be created efficiently.



6\. Proxy Pattern — ProxyDemo.java

What it is



The Proxy Pattern provides a placeholder object that controls access to another object.



What this module does



It delays loading an image from disk until it is actually needed.



How it works



Image is the subject interface



RealImage performs the expensive operation



ImageProxy controls when RealImage is created



The image is loaded only on first access



Key takeaway



Proxies improve performance and resource management through lazy loading.

