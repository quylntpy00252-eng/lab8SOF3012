var username = null;
var websocket = null;

function init() {
    // Yêu cầu nhập username
    while (username === null || username.trim() === "") {
        username = prompt("Enter username");
    }

    // Sửa Context Path: Thay 'websocket' bằng tên Project của bạn (ví dụ: 'Lab8')
    const PROJECT_NAME = 'Lab8';
    const BASE_URL = `ws://localhost:8080/${PROJECT_NAME}/json/chat/${username}`;

    // Mở kết nối
    websocket = new WebSocket(BASE_URL);

    websocket.onopen = function(resp) {
        console.log("onopen", resp);
    }

    websocket.onmessage = function(resp) {
        var msg = JSON.parse(resp.data);
        var output = document.getElementById('messages');

        // Hiển thị tin nhắn
        var html = `<p><b>${msg.sender}</b>: ${msg.text}</p>`;
        output.innerHTML = `${output.innerHTML}${html}`;

        // Cập nhật số lượng chatters
        if(msg.type != 2){
            document.getElementById('client-count').innerHTML = `Chatters: ${msg.count}`;
        }

        // Cuộn xuống cuối
        output.scrollTop = output.scrollHeight;
    }

    websocket.onerror = function(resp) {
        alert('An error occured, closing application');
        console.log("onerror", resp);
    }

    websocket.onclose = function(resp) {
        alert(resp.reason || 'Goodbye');
        console.log("onclose", resp);
    }
}

function send() {
    var input = document.getElementById("message");
    var msg = {sender: username, text: input.value, type: 2}; // Type 2 là lời thoại

    if (input.value.trim() === '') return;

    websocket.send(JSON.stringify(msg));
    input.value = "";
}