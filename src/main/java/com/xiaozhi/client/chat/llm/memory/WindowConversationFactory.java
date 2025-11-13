package com.xiaozhi.client.chat.llm.memory;

import com.xiaozhi.entity.SysDevice;
import com.xiaozhi.entity.SysDeviceRole;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import static com.xiaozhi.client.chat.llm.memory.MessageWindowConversation.DEFAULT_HISTORY_LIMIT;

@Service
public class WindowConversationFactory implements ConversationFactory{

    private final ChatMemory chatMemory;

    @Autowired
    public WindowConversationFactory(ChatMemory chatMemory) {
        this.chatMemory = chatMemory;
    }

    @Override
    public Conversation initConversation(SysDevice device, SysDeviceRole role, String sessionId) {
        Conversation conversation = MessageWindowConversation.builder().chatMemory(chatMemory)
                .maxMessages(DEFAULT_HISTORY_LIMIT)
                .role(role)
                .device(device)
                .sessionId(sessionId)
                .build();
        return conversation;
    }
}
