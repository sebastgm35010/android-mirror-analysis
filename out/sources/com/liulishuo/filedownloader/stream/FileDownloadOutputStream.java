package com.liulishuo.filedownloader.stream;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public interface FileDownloadOutputStream {
    void close() throws IOException;

    void flushAndSync() throws IOException;

    void seek(long j7) throws IllegalAccessException, IOException;

    void setLength(long j7) throws IllegalAccessException, IOException;

    void write(byte[] bArr, int i7, int i8) throws IOException;
}
