package com.google.android.exoplayer2.ext.flac;

import com.google.android.exoplayer2.extractor.BinarySearchSeeker;
import com.google.android.exoplayer2.extractor.FlacStreamMetadata;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements BinarySearchSeeker.SeekTimestampConverter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FlacStreamMetadata f3048a;

    @Override // com.google.android.exoplayer2.extractor.BinarySearchSeeker.SeekTimestampConverter
    public final long timeUsToTargetTime(long j7) {
        return this.f3048a.getSampleNumber(j7);
    }
}
