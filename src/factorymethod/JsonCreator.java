package factorymethod;

import factorymethod.messages.JsonMessage;
import factorymethod.messages.Message;

public class JsonCreator extends MessageCreator {
    @Override
    public Message createMessage() {
        return new JsonMessage();
    }
}
