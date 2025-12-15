package com.poly.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Message {
    private String text;    // lời thoại
    private int type;       // loại tin nhắn (0: vào, 1: ra, 2: lời thoại)
    private String sender;  // username của người gửi
    private int count;      // số clients hiện tại (null khi type là 2)
}