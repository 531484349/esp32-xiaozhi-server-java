package com.xiaozhi.client.connection.domain;

import com.xiaozhi.client.connection.enums.ListenMode;
import com.xiaozhi.client.connection.enums.ListenState;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public final class ListenMessage extends Message {
    public ListenMessage(){
        super("listen");
    }

    private ListenState state;
    private ListenMode mode;
    private String text;
}
