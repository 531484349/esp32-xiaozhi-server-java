package com.xiaozhi.client.connection.domain;

import com.xiaozhi.client.connection.domain.iot.IotDescriptor;
import com.xiaozhi.client.connection.domain.iot.IotState;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

@Data
@EqualsAndHashCode(callSuper = true)
public final class IotMessage extends Message {
    public IotMessage() {
        super("iot");
    }

    private boolean update;
    private String sessionId;
    private List<IotState> states;
    private List<IotDescriptor> descriptors;
}
