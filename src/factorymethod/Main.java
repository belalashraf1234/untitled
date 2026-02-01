package factorymethod;

import factorymethod.messages.Message;

public class Main {
    public static void main(String[] args) {
        PrintMessage(new JsonCreator());
    }
}
public static void PrintMessage(MessageCreator creator) {
    Message message = creator.createMessage();
    System.out.println(message);

}


