package com.poly.websocket;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.websocket.DecodeException;
import jakarta.websocket.Decoder;
import jakarta.websocket.EndpointConfig;
import com.poly.entity.Message;
import java.io.IOException;

// Chuyển đổi chuỗi JSON sang Message Object
public class MessageDecoder implements Decoder.Text<Message> {
    private static ObjectMapper mapper = new ObjectMapper(); // Đã sửa static

    @Override
    public Message decode(String json) throws DecodeException {
        try {
            return mapper.readValue(json, Message.class);
        } catch (IOException e) {
            throw new DecodeException(json, "Unable to decode");
        }
    }

    @Override
    public boolean willDecode(String json) {
        return json.contains("type") && json.contains("text");
    }

    @Override public void init(EndpointConfig config) {}
    @Override public void destroy() {}
}