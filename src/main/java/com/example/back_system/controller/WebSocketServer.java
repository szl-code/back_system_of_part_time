package com.example.back_system.controller;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Component;

import javax.websocket.*;
import javax.websocket.server.PathParam;
import javax.websocket.server.ServerEndpoint;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * websocket 服务类
 */
@ServerEndpoint("/websocket/{userId}")
@Component
@Log4j2
public class WebSocketServer {
    // 静态变量，用来记录当前在线连接数。
    private static int onlineCount = 0;
    // concurrent包的线程安全Set，用来存放每个客户端对应的WebSocketController对象。
    private static ConcurrentHashMap<String, WebSocketServer> webSocketMap = new ConcurrentHashMap<>();
    // 与某个客户端的连接会话，需要通过它来给客户端发送数据
    private Session session;
    // 某个客户端连接的userId
    private String userId = "";

    /**
     * 连接建立成功调用的方法
     */
    @OnOpen
    public void onOpen(Session session, @PathParam("userId") String userId) {
        this.session = session;
        this.userId = userId;
        // 查询当前请求连接的用户是否在 webSocketMap 中
        if (webSocketMap.containsKey(userId)) {
            webSocketMap.remove(userId);
            log.info("用户更新连接");
            // 加入set中
            webSocketMap.put(userId, this);
        } else {
            log.info("用户首次连接");
            // 加入set中
            webSocketMap.put(userId, this);
            // 在线数加1
            addOnlineCount();
        }
        log.info("连接的用户ID: " + userId + ",当前在线人数为:" + getOnlineCount());
        try {
            Map<Object,Object> map = new HashMap<>();
            map.put("code","1");
            map.put("message","连接成功");
            sendMessage(JSON.toJSONString(map));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * 连接关闭调用的方法
     */
    @OnClose
    public void onClose() {
        if (webSocketMap.containsKey(userId)) {
            // 从set中删除
            webSocketMap.remove(userId);
            subOnlineCount();
        }
        log.info("用户退出:" + userId + ",当前在线人数为:" + getOnlineCount());
    }

    /**
     * 收到客户端消息后调用的方法
     *
     * @param message 客户端发送过来的消息
     * @param session session
     */
    @OnMessage
    public void onMessage(String message, Session session) throws IOException {
        log.info("用户ID:" + userId + "，消息:" + message);
        JSONObject jsonObject = JSON.parseObject(message);
        String toUserId = (String) jsonObject.get("toUserId");
        String context = (String) jsonObject.get("content");
        webSocketMap.get(toUserId).sendMessage(context);
        log.info("---------------------------------------------------------------------");
    }

    /**
     * 连接错误处理方法
     * @param session session
     * @param error error
     */
    @OnError
    public void onError(Session session, Throwable error) {
        log.error("用户错误:"+this.userId+"，原因:"+error.getMessage());
        this.onClose();
        error.printStackTrace();
    }

    /**
     * 实现服务器主动推送
     */
    public void sendMessage(String message) throws IOException {
        this.session.getBasicRemote().sendText(message);
    }

    /**
     * 发送自定义消息
     */
    public static void sendInfo(String message, String userId) throws IOException {
        log.info("发送消息到:" + userId + "，报文:" + message);
        if(userId.trim().length()>0 && webSocketMap.containsKey(userId)){
            webSocketMap.get(userId).sendMessage(message);
        }else{
            log.error("用户"+userId+",不在线！");
        }
    }

    public static synchronized int getOnlineCount() {
        return onlineCount;
    }

    public static synchronized void addOnlineCount() {
        WebSocketServer.onlineCount++;
    }

    public static synchronized void subOnlineCount() {
        WebSocketServer.onlineCount--;
    }

}
