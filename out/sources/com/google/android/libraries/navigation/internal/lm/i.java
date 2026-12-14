package com.google.android.libraries.navigation.internal.lm;

import com.google.android.exoplayer2.audio.SilenceSkippingAudioProcessor;
import com.google.android.libraries.navigation.internal.ya.ar;

/* JADX INFO: loaded from: classes4.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f28357a;

    public i() {
        ar.b(true, "Invalid interval: " + SilenceSkippingAudioProcessor.DEFAULT_PADDING_SILENCE_US + " should be greater than or equal to 0. Note: Long.MAX_VALUE is not a valid interval.");
        this.f28357a = SilenceSkippingAudioProcessor.DEFAULT_PADDING_SILENCE_US;
    }

    public final j a() {
        return new j(this.f28357a, false);
    }
}
