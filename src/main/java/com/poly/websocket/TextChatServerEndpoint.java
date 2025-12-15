package com.poly.websocket;


import jakarta.websocket.*;
import jakarta.websocket.server.ServerEndpoint;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

// End-point url là "/text/chat"
@ServerEndpoint("/text/chat")
public class TextChatServerEndpoint {

    // Duy trì danh sách session của các client đang kết nối
    private static Map<String, Session> sessions = new HashMap<>();

    // Gửi message đến tất cả client đang kết nối
    private void broadcast(String message) {
        sessions.forEach((id, session) -> {
            try {
                session.getBasicRemote().sendText(message);
            } catch (IOException e) {
                e.printStackTrace();
            }
        });
    }

    @OnOpen
    public void onOpen(Session session) {
        sessions.put(session.getId(), session);
        // Gửi thông điệp “Someone joined the chat!" đến tất cả mọi người
        this.broadcast("Someone joined the chat!");
    }

    @OnMessage
    public void onMessage(String message, Session session) {
        // Chuyển tiếp tin nhắn đó đến tất cả mọi người
        this.broadcast(message);
    }

    @OnClose
    public void onClose(Session session) {
        sessions.remove(session.getId());
        // Gửi thông điệp "Someone left the chat!" đến tất cả mọi người
        this.broadcast("Someone left the chat!");
    }

    @OnError
    public void onError(Session session, Throwable throwable) {
        throwable.printStackTrace();
        try {
            session.close();
        } catch (IOException e) {
            // Bỏ qua lỗi khi đóng session
        }
    }
}