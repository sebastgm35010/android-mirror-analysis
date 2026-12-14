package com.squareup.okhttp.internal.framed;

import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import okio.f;

/* JADX INFO: loaded from: classes7.dex */
public interface FrameWriter extends Closeable {
    void ackSettings(Settings settings) throws IOException;

    void connectionPreface() throws IOException;

    void data(boolean z6, int i7, f fVar, int i8) throws IOException;

    void flush() throws IOException;

    void goAway(int i7, ErrorCode errorCode, byte[] bArr) throws IOException;

    void headers(int i7, List<Header> list) throws IOException;

    int maxDataLength();

    void ping(boolean z6, int i7, int i8) throws IOException;

    void pushPromise(int i7, int i8, List<Header> list) throws IOException;

    void rstStream(int i7, ErrorCode errorCode) throws IOException;

    void settings(Settings settings) throws IOException;

    void synReply(boolean z6, int i7, List<Header> list) throws IOException;

    void synStream(boolean z6, boolean z7, int i7, int i8, List<Header> list) throws IOException;

    void windowUpdate(int i7, long j7) throws IOException;
}
