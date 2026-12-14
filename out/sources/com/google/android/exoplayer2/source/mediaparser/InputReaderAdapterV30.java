package com.google.android.exoplayer2.source.mediaparser;

import android.annotation.SuppressLint;
import android.media.MediaParser$SeekableInputReader;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.google.android.exoplayer2.upstream.DataReader;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
@RequiresApi(30)
@SuppressLint({"Override"})
public final class InputReaderAdapterV30 implements MediaParser$SeekableInputReader {
    private long currentPosition;

    @Nullable
    private DataReader dataReader;
    private long lastSeekPosition;
    private long resourceLength;

    public long getAndResetSeekPosition() {
        long j7 = this.lastSeekPosition;
        this.lastSeekPosition = -1L;
        return j7;
    }

    public long getLength() {
        return this.resourceLength;
    }

    public long getPosition() {
        return this.currentPosition;
    }

    public int read(byte[] bArr, int i7, int i8) throws IOException {
        int i9 = ((DataReader) Util.castNonNull(this.dataReader)).read(bArr, i7, i8);
        this.currentPosition += (long) i9;
        return i9;
    }

    public void seekToPosition(long j7) {
        this.lastSeekPosition = j7;
    }

    public void setCurrentPosition(long j7) {
        this.currentPosition = j7;
    }

    public void setDataReader(DataReader dataReader, long j7) {
        this.dataReader = dataReader;
        this.resourceLength = j7;
        this.lastSeekPosition = -1L;
    }
}
