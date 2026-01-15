package api.dtos.responses;

import java.util.List;

public class BaseResponse<T> {

    private Boolean isSuccessful;
    private T data;
    private List<String> messages;

    public BaseResponse() {}

    public BaseResponse(Boolean isSuccessful, T data, List<String> messages) {
        this.isSuccessful = isSuccessful;
        this.data = data;
        this.messages = messages;
    }

    public Boolean getIsSuccessful() {
        return isSuccessful;
    }

    public void setIsSuccessful(Boolean successful) {
        isSuccessful = successful;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }

    public List<String> getMessages() {
        return messages;
    }

    public void setMessages(List<String> messages) {
        this.messages = messages;
    }
}
