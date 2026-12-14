package com.google.android.exoplayer2.extractor;

import com.google.android.exoplayer2.ExoPlayerLibraryInfo;
import com.google.android.exoplayer2.upstream.DataReader;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class DefaultExtractorInput implements ExtractorInput {
    private static final int PEEK_MAX_FREE_SPACE = 524288;
    private static final int PEEK_MIN_FREE_SPACE_AFTER_RESIZE = 65536;
    private static final int SCRATCH_SPACE_SIZE = 4096;
    private final DataReader dataReader;
    private int peekBufferLength;
    private int peekBufferPosition;
    private long position;
    private final long streamLength;
    private byte[] peekBuffer = new byte[65536];
    private final byte[] scratchSpace = new byte[4096];

    static {
        ExoPlayerLibraryInfo.registerModule("goog.exo.extractor");
    }

    public DefaultExtractorInput(DataReader dataReader, long j7, long j8) {
        this.dataReader = dataReader;
        this.position = j7;
        this.streamLength = j8;
    }

    private void commitBytesRead(int i7) {
        if (i7 != -1) {
            this.position += (long) i7;
        }
    }

    private void ensureSpaceForPeek(int i7) {
        int i8 = this.peekBufferPosition + i7;
        byte[] bArr = this.peekBuffer;
        if (i8 > bArr.length) {
            this.peekBuffer = Arrays.copyOf(this.peekBuffer, Util.constrainValue(bArr.length * 2, 65536 + i8, i8 + 524288));
        }
    }

    private int readFromPeekBuffer(byte[] bArr, int i7, int i8) {
        int i9 = this.peekBufferLength;
        if (i9 == 0) {
            return 0;
        }
        int iMin = Math.min(i9, i8);
        System.arraycopy(this.peekBuffer, 0, bArr, i7, iMin);
        updatePeekBuffer(iMin);
        return iMin;
    }

    private int readFromUpstream(byte[] bArr, int i7, int i8, int i9, boolean z6) throws IOException {
        if (Thread.interrupted()) {
            throw new InterruptedIOException();
        }
        int i10 = this.dataReader.read(bArr, i7 + i9, i8 - i9);
        if (i10 != -1) {
            return i9 + i10;
        }
        if (i9 == 0 && z6) {
            return -1;
        }
        throw new EOFException();
    }

    private int skipFromPeekBuffer(int i7) {
        int iMin = Math.min(this.peekBufferLength, i7);
        updatePeekBuffer(iMin);
        return iMin;
    }

    private void updatePeekBuffer(int i7) {
        int i8 = this.peekBufferLength - i7;
        this.peekBufferLength = i8;
        this.peekBufferPosition = 0;
        byte[] bArr = this.peekBuffer;
        byte[] bArr2 = i8 < bArr.length - 524288 ? new byte[65536 + i8] : bArr;
        System.arraycopy(bArr, i7, bArr2, 0, i8);
        this.peekBuffer = bArr2;
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    public boolean advancePeekPosition(int i7, boolean z6) throws IOException {
        ensureSpaceForPeek(i7);
        int fromUpstream = this.peekBufferLength - this.peekBufferPosition;
        while (fromUpstream < i7) {
            fromUpstream = readFromUpstream(this.peekBuffer, this.peekBufferPosition, i7, fromUpstream, z6);
            if (fromUpstream == -1) {
                return false;
            }
            this.peekBufferLength = this.peekBufferPosition + fromUpstream;
        }
        this.peekBufferPosition += i7;
        return true;
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    public long getLength() {
        return this.streamLength;
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    public long getPeekPosition() {
        return this.position + ((long) this.peekBufferPosition);
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    public long getPosition() {
        return this.position;
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    public int peek(byte[] bArr, int i7, int i8) throws IOException {
        int iMin;
        ensureSpaceForPeek(i8);
        int i9 = this.peekBufferLength;
        int i10 = this.peekBufferPosition;
        int i11 = i9 - i10;
        if (i11 == 0) {
            iMin = readFromUpstream(this.peekBuffer, i10, i8, 0, true);
            if (iMin == -1) {
                return -1;
            }
            this.peekBufferLength += iMin;
        } else {
            iMin = Math.min(i8, i11);
        }
        System.arraycopy(this.peekBuffer, this.peekBufferPosition, bArr, i7, iMin);
        this.peekBufferPosition += iMin;
        return iMin;
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    public boolean peekFully(byte[] bArr, int i7, int i8, boolean z6) throws IOException {
        if (!advancePeekPosition(i8, z6)) {
            return false;
        }
        System.arraycopy(this.peekBuffer, this.peekBufferPosition - i8, bArr, i7, i8);
        return true;
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput, com.google.android.exoplayer2.upstream.DataReader
    public int read(byte[] bArr, int i7, int i8) throws IOException {
        int fromPeekBuffer = readFromPeekBuffer(bArr, i7, i8);
        if (fromPeekBuffer == 0) {
            fromPeekBuffer = readFromUpstream(bArr, i7, i8, 0, true);
        }
        commitBytesRead(fromPeekBuffer);
        return fromPeekBuffer;
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    public boolean readFully(byte[] bArr, int i7, int i8, boolean z6) throws IOException {
        int fromPeekBuffer = readFromPeekBuffer(bArr, i7, i8);
        while (fromPeekBuffer < i8 && fromPeekBuffer != -1) {
            fromPeekBuffer = readFromUpstream(bArr, i7, i8, fromPeekBuffer, z6);
        }
        commitBytesRead(fromPeekBuffer);
        return fromPeekBuffer != -1;
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    public void resetPeekPosition() {
        this.peekBufferPosition = 0;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: E extends java.lang.Throwable */
    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    public <E extends Throwable> void setRetryPosition(long j7, E e7) throws Throwable {
        Assertions.checkArgument(j7 >= 0);
        this.position = j7;
        throw e7;
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    public int skip(int i7) throws IOException {
        int iSkipFromPeekBuffer = skipFromPeekBuffer(i7);
        if (iSkipFromPeekBuffer == 0) {
            byte[] bArr = this.scratchSpace;
            iSkipFromPeekBuffer = readFromUpstream(bArr, 0, Math.min(i7, bArr.length), 0, true);
        }
        commitBytesRead(iSkipFromPeekBuffer);
        return iSkipFromPeekBuffer;
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    public boolean skipFully(int i7, boolean z6) throws IOException {
        int iSkipFromPeekBuffer = skipFromPeekBuffer(i7);
        while (iSkipFromPeekBuffer < i7 && iSkipFromPeekBuffer != -1) {
            iSkipFromPeekBuffer = readFromUpstream(this.scratchSpace, -iSkipFromPeekBuffer, Math.min(i7, this.scratchSpace.length + iSkipFromPeekBuffer), iSkipFromPeekBuffer, z6);
        }
        commitBytesRead(iSkipFromPeekBuffer);
        return iSkipFromPeekBuffer != -1;
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    public void peekFully(byte[] bArr, int i7, int i8) throws IOException {
        peekFully(bArr, i7, i8, false);
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    public void readFully(byte[] bArr, int i7, int i8) throws IOException {
        readFully(bArr, i7, i8, false);
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    public void skipFully(int i7) throws IOException {
        skipFully(i7, false);
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    public void advancePeekPosition(int i7) throws IOException {
        advancePeekPosition(i7, false);
    }
}
