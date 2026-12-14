package org.apache.mina.core.file;

import java.nio.channels.FileChannel;

/* JADX INFO: loaded from: classes8.dex */
public interface FileRegion {
    FileChannel getFileChannel();

    String getFilename();

    long getPosition();

    long getRemainingBytes();

    long getWrittenBytes();

    void update(long j7);
}
