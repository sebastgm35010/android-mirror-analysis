package com.google.logging.v2;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;

/* JADX INFO: loaded from: classes5.dex */
public interface CreateLogMetricRequestOrBuilder extends MessageLiteOrBuilder {
    LogMetric getMetric();

    String getProjectName();

    ByteString getProjectNameBytes();

    boolean hasMetric();
}
