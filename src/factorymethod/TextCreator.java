package factorymethod;

import factorymethod.messages.Message;
import factorymethod.messages.TextMessage;

public class TextCreator extends MessageCreator {
    @Override
    public Message createMessage() {
        return new TextMessage();
    }
}
