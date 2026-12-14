package com.google.android.exoplayer2.extractor;

import com.google.android.exoplayer2.upstream.DataReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public interface ExtractorInput extends DataReader {
    void advancePeekPosition(int i7) throws IOException;

    boolean advancePeekPosition(int i7, boolean z6) throws IOException;

    long getLength();

    long getPeekPosition();

    long getPosition();

    int peek(byte[] bArr, int i7, int i8) throws IOException;

    void peekFully(byte[] bArr, int i7, int i8) throws IOException;

    boolean peekFully(byte[] bArr, int i7, int i8, boolean z6) throws IOException;

    @Override // com.google.android.exoplayer2.upstream.DataReader
    int read(byte[] bArr, int i7, int i8) throws IOException;

    void readFully(byte[] bArr, int i7, int i8) throws IOException;

    boolean readFully(byte[] bArr, int i7, int i8, boolean z6) throws IOException;

    void resetPeekPosition();

    <E extends Throwable> void setRetryPosition(long j7, E e7) throws Throwable;

    int skip(int i7) throws IOException;

    void skipFully(int i7) throws IOException;

    boolean skipFully(int i7, boolean z6) throws IOException;
}
