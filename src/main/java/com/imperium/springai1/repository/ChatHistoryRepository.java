package com.imperium.springai1.repository;
import java.util.List;
public interface ChatHistoryRepository {
    /**
     * 保存会话记录
     * @param type 会话类型，如chat,service,pdf等
     * @param chatId 会话ID
     */
    void save(String type, String chatId);

    /**
     * 获取某类型的所有会话ID
     * @param type 会话类型，如chat,service,pdf等
     * @return 会话ID列表
     */
    List<String> getChatIds(String type);
}
