package factorymethod.messages;

public class TextMessage extends Message {
    @Override
    public String getContent(){
        return "Hello World!";
    }

}
