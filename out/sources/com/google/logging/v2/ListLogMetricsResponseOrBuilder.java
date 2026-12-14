package com.google.logging.v2;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface ListLogMetricsResponseOrBuilder extends MessageLiteOrBuilder {
    LogMetric getMetrics(int i7);

    int getMetricsCount();

    List<LogMetric> getMetricsList();

    String getNextPageToken();

    ByteString getNextPageTokenBytes();
}
