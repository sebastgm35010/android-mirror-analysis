package com.google.android.libraries.navigation.internal.sy;

import android.speech.tts.UtteranceProgressListener;

/* JADX INFO: loaded from: classes4.dex */
final class c extends UtteranceProgressListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ d f36252a;

    public c(d dVar) {
        this.f36252a = dVar;
    }

    @Override // android.speech.tts.UtteranceProgressListener
    public final void onDone(String str) {
        this.f36252a.d(str);
    }

    @Override // android.speech.tts.UtteranceProgressListener
    public final void onError(String str) {
        this.f36252a.e(str);
    }

    @Override // android.speech.tts.UtteranceProgressListener
    public final void onStart(String str) {
    }

    @Override // android.speech.tts.UtteranceProgressListener
    public final void onStop(String str, boolean z6) {
        this.f36252a.e(str);
    }
}
