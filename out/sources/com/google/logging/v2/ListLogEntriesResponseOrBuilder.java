package com.google.logging.v2;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface ListLogEntriesResponseOrBuilder extends MessageLiteOrBuilder {
    LogEntry getEntries(int i7);

    int getEntriesCount();

    List<LogEntry> getEntriesList();

    String getNextPageToken();

    ByteString getNextPageTokenBytes();
}
