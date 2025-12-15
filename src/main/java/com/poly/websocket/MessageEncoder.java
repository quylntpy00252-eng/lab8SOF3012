package com.poly.websocket;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.websocket.EncodeException;
import jakarta.websocket.Encoder;
import jakarta.websocket.EndpointConfig;
import com.poly.entity.Message;

// Chuyển đổi Message Object sang chuỗi JSON
public class MessageEncoder implements Encoder.Text<Message> {
    private static ObjectMapper mapper = new ObjectMapper(); // Đã sửa static

    @Override
    public String encode(Message message) throws EncodeException {
        try {
            return mapper.writeValueAsString(message);
        } catch (JsonProcessingException e) {
            throw new EncodeException(message, "Unable to encode");
        }
    }

    @Override public void init(EndpointConfig config) {}
    @Override public void destroy() {}
}