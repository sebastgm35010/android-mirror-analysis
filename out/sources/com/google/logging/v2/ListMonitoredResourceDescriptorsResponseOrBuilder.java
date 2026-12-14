package com.google.logging.v2;

import com.google.api.MonitoredResourceDescriptor;
import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface ListMonitoredResourceDescriptorsResponseOrBuilder extends MessageLiteOrBuilder {
    String getNextPageToken();

    ByteString getNextPageTokenBytes();

    MonitoredResourceDescriptor getResourceDescriptors(int i7);

    int getResourceDescriptorsCount();

    List<MonitoredResourceDescriptor> getResourceDescriptorsList();
}
