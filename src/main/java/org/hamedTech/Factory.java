package org.hamedTech;

import java.util.concurrent.RecursiveTask;

public class Factory {

    public static void main(String[] args){

        Shape rectangle = ShapeFactory.createShape("circular");
        rectangle.drow();

        Notification notification = NotifFactory.creareNotification("email");
        notification.message("Hi this is hamed form glasgow!!!");

    }


}

  /*
    Factory method design pattern:
“The Factory Method Pattern defines an interface for creating an object, but lets subclasses or a factory decide which class to instantiate.
It helps us avoid tight coupling and makes the code easier to extend.”

Instead of creating objects using new directly, we delegate object creation to a factory.
This way, the client code doesn’t care about the concrete class — it only depends on an interface.”

“Factory Method centralizes object creation, removes new from client code, and allows adding new implementations without modifying existing logic.”
If the way objects are created changes, we can change it in one place.”
     */

interface Shape{
    void drow();
}

class Rectangle implements Shape{

    @Override
    public void drow() {
        System.out.println("drow a rectangle");
    }
}


class Circular implements Shape{

    @Override
    public void drow() {
        System.out.println("drow a circular");
    }
}


class ShapeFactory{

    public static Shape createShape(String shape){

        if(shape.equalsIgnoreCase("RECTANGULAR")){
            return new Rectangle();
        }else if(shape.equalsIgnoreCase("CIRCULAR")){
            return new Circular();
        }

        throw new IllegalArgumentException("there is no shuch a shape");
    }
}


//notification factory method

interface Notification{
    void message(String msg);
}

class SmsNotif implements Notification{

    @Override
    public void message(String msg) {
        System.out.println("sms has been sent" + msg);
    }
}

class EmailNotif implements Notification{

    @Override
    public void message(String msg) {
        System.out.println("email has been sent" + msg);
    }
}




class NotifFactory{

    public static Notification creareNotification(String type) {
        if(type.equalsIgnoreCase("EMAIL")){
            return new EmailNotif();
        }else if(type.equalsIgnoreCase("SMS")){
            return new SmsNotif();
        }

        throw new IllegalArgumentException("the method is not valid");
    }
}

