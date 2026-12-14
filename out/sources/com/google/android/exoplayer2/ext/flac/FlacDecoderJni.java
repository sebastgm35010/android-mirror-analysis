package com.google.android.exoplayer2.ext.flac;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.FlacStreamMetadata;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.SeekPoint;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
final class FlacDecoderJni {
    private static final int TEMP_BUFFER_SIZE = 8192;

    @Nullable
    private ByteBuffer byteBufferData;
    private boolean endOfExtractorInput;

    @Nullable
    private ExtractorInput extractorInput;
    private final long nativeDecoderContext;

    @Nullable
    private byte[] tempBuffer;

    public static final class FlacFrameDecodeException extends Exception {
        public final int errorCode;

        public FlacFrameDecodeException(String str, int i7) {
            super(str);
            this.errorCode = i7;
        }
    }

    public FlacDecoderJni() throws FlacDecoderException {
        if (!FlacLibrary.isAvailable()) {
            throw new FlacDecoderException("Failed to load decoder native libraries.");
        }
        long jFlacInit = flacInit();
        this.nativeDecoderContext = jFlacInit;
        if (jFlacInit == 0) {
            throw new FlacDecoderException("Failed to initialize decoder");
        }
    }

    private native FlacStreamMetadata flacDecodeMetadata(long j7) throws IOException;

    private native int flacDecodeToArray(long j7, byte[] bArr) throws IOException;

    private native int flacDecodeToBuffer(long j7, ByteBuffer byteBuffer) throws IOException;

    private native void flacFlush(long j7);

    private native long flacGetDecodePosition(long j7);

    private native long flacGetLastFrameFirstSampleIndex(long j7);

    private native long flacGetLastFrameTimestamp(long j7);

    private native long flacGetNextFrameFirstSampleIndex(long j7);

    private native boolean flacGetSeekPoints(long j7, long j8, long[] jArr);

    private native String flacGetStateString(long j7);

    private native long flacInit();

    private native boolean flacIsDecoderAtEndOfStream(long j7);

    private native void flacRelease(long j7);

    private native void flacReset(long j7, long j8);

    private int readFromExtractorInput(ExtractorInput extractorInput, byte[] bArr, int i7, int i8) throws IOException {
        int i9 = extractorInput.read(bArr, i7, i8);
        if (i9 != -1) {
            return i9;
        }
        this.endOfExtractorInput = true;
        return 0;
    }

    public void clearData() {
        this.byteBufferData = null;
        this.extractorInput = null;
    }

    public void decodeSample(ByteBuffer byteBuffer) throws FlacFrameDecodeException, IOException {
        byteBuffer.clear();
        int iFlacDecodeToBuffer = byteBuffer.isDirect() ? flacDecodeToBuffer(this.nativeDecoderContext, byteBuffer) : flacDecodeToArray(this.nativeDecoderContext, byteBuffer.array());
        if (iFlacDecodeToBuffer >= 0) {
            byteBuffer.limit(iFlacDecodeToBuffer);
        } else {
            if (!isDecoderAtEndOfInput()) {
                throw new FlacFrameDecodeException("Cannot decode FLAC frame", iFlacDecodeToBuffer);
            }
            byteBuffer.limit(0);
        }
    }

    public void decodeSampleWithBacktrackPosition(ByteBuffer byteBuffer, long j7) throws Throwable {
        try {
            decodeSample(byteBuffer);
        } catch (IOException e7) {
            if (j7 >= 0) {
                reset(j7);
                ExtractorInput extractorInput = this.extractorInput;
                if (extractorInput != null) {
                    extractorInput.setRetryPosition(j7, e7);
                }
            }
            throw e7;
        }
    }

    public FlacStreamMetadata decodeStreamMetadata() throws IOException {
        FlacStreamMetadata flacStreamMetadataFlacDecodeMetadata = flacDecodeMetadata(this.nativeDecoderContext);
        if (flacStreamMetadataFlacDecodeMetadata != null) {
            return flacStreamMetadataFlacDecodeMetadata;
        }
        throw ParserException.createForMalformedContainer("Failed to decode stream metadata", null);
    }

    public void flush() {
        flacFlush(this.nativeDecoderContext);
    }

    public long getDecodePosition() {
        return flacGetDecodePosition(this.nativeDecoderContext);
    }

    public long getLastFrameFirstSampleIndex() {
        return flacGetLastFrameFirstSampleIndex(this.nativeDecoderContext);
    }

    public long getLastFrameTimestamp() {
        return flacGetLastFrameTimestamp(this.nativeDecoderContext);
    }

    public long getNextFrameFirstSampleIndex() {
        return flacGetNextFrameFirstSampleIndex(this.nativeDecoderContext);
    }

    @Nullable
    public SeekMap.SeekPoints getSeekPoints(long j7) {
        long[] jArr = new long[4];
        if (!flacGetSeekPoints(this.nativeDecoderContext, j7, jArr)) {
            return null;
        }
        SeekPoint seekPoint = new SeekPoint(jArr[0], jArr[1]);
        return new SeekMap.SeekPoints(seekPoint, jArr[2] == jArr[0] ? seekPoint : new SeekPoint(jArr[2], jArr[3]));
    }

    public String getStateString() {
        return flacGetStateString(this.nativeDecoderContext);
    }

    public boolean isDecoderAtEndOfInput() {
        return flacIsDecoderAtEndOfStream(this.nativeDecoderContext);
    }

    public boolean isEndOfData() {
        ByteBuffer byteBuffer = this.byteBufferData;
        if (byteBuffer != null) {
            return byteBuffer.remaining() == 0;
        }
        if (this.extractorInput != null) {
            return this.endOfExtractorInput;
        }
        return true;
    }

    public int read(ByteBuffer byteBuffer) throws IOException {
        int iRemaining = byteBuffer.remaining();
        ByteBuffer byteBuffer2 = this.byteBufferData;
        if (byteBuffer2 != null) {
            int iMin = Math.min(iRemaining, byteBuffer2.remaining());
            int iLimit = this.byteBufferData.limit();
            ByteBuffer byteBuffer3 = this.byteBufferData;
            byteBuffer3.limit(byteBuffer3.position() + iMin);
            byteBuffer.put(this.byteBufferData);
            this.byteBufferData.limit(iLimit);
            return iMin;
        }
        ExtractorInput extractorInput = this.extractorInput;
        if (extractorInput == null) {
            return -1;
        }
        byte[] bArr = (byte[]) Util.castNonNull(this.tempBuffer);
        int iMin2 = Math.min(iRemaining, 8192);
        int fromExtractorInput = readFromExtractorInput(extractorInput, bArr, 0, iMin2);
        if (fromExtractorInput < 4) {
            fromExtractorInput += readFromExtractorInput(extractorInput, bArr, fromExtractorInput, iMin2 - fromExtractorInput);
        }
        int i7 = fromExtractorInput;
        byteBuffer.put(bArr, 0, i7);
        return i7;
    }

    public void release() {
        flacRelease(this.nativeDecoderContext);
    }

    public void reset(long j7) {
        flacReset(this.nativeDecoderContext, j7);
    }

    public void setData(ByteBuffer byteBuffer) {
        this.byteBufferData = byteBuffer;
        this.extractorInput = null;
    }

    public void setData(ExtractorInput extractorInput) {
        this.byteBufferData = null;
        this.extractorInput = extractorInput;
        this.endOfExtractorInput = false;
        if (this.tempBuffer == null) {
            this.tempBuffer = new byte[8192];
        }
    }
}
