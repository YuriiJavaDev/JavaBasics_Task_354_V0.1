### Imagine you're developing a single control panel for various devices, and all of these devices have a button called "Perform Action." Your remote should be able to press this button, regardless of which device it's connected to.

#### - Create two independent control contracts: InterfaceA and InterfaceB. In each, define a void doAction() method. Now create a MultiAction class. This class should implement both InterfaceA and InterfaceB.

#### - Implement the doAction() method in the MultiAction class so that it displays the message "Action performed for both interfaces." This will demonstrate that the same action, called through different contracts, is actually performed in the same way.

#### - In your main program, create a MultiAction object and call its doAction() method.

```java
public class RemoteLauncherApp {
    public static void main(String[] args) {
        // Create an object and call its doAction() method
        MultiAction action = new MultiAction();
        action.doAction();
    }
}
```
