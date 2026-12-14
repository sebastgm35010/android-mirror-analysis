package com.google.android.exoplayer2.source.chunk;

import com.google.android.exoplayer2.extractor.DummyTrackOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.source.SampleQueue;
import com.google.android.exoplayer2.util.Log;

/* JADX INFO: loaded from: classes3.dex */
public final class BaseMediaChunkOutput implements ChunkExtractor.TrackOutputProvider {
    private static final String TAG = "BaseMediaChunkOutput";
    private final SampleQueue[] sampleQueues;
    private final int[] trackTypes;

    public BaseMediaChunkOutput(int[] iArr, SampleQueue[] sampleQueueArr) {
        this.trackTypes = iArr;
        this.sampleQueues = sampleQueueArr;
    }

    public int[] getWriteIndices() {
        int[] iArr = new int[this.sampleQueues.length];
        int i7 = 0;
        while (true) {
            SampleQueue[] sampleQueueArr = this.sampleQueues;
            if (i7 >= sampleQueueArr.length) {
                return iArr;
            }
            iArr[i7] = sampleQueueArr[i7].getWriteIndex();
            i7++;
        }
    }

    public void setSampleOffsetUs(long j7) {
        for (SampleQueue sampleQueue : this.sampleQueues) {
            sampleQueue.setSampleOffsetUs(j7);
        }
    }

    @Override // com.google.android.exoplayer2.source.chunk.ChunkExtractor.TrackOutputProvider
    public TrackOutput track(int i7, int i8) {
        int i9 = 0;
        while (true) {
            int[] iArr = this.trackTypes;
            if (i9 >= iArr.length) {
                Log.e(TAG, "Unmatched track of type: " + i8);
                return new DummyTrackOutput();
            }
            if (i8 == iArr[i9]) {
                return this.sampleQueues[i9];
            }
            i9++;
        }
    }
}
