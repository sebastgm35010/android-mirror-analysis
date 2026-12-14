package com.google.android.libraries.navigation.internal.ro;

import android.speech.tts.TextToSpeech;

/* JADX INFO: loaded from: classes4.dex */
final class ek implements TextToSpeech.OnInitListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ TextToSpeech.OnInitListener f34544a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ el f34545b;

    public ek(el elVar, TextToSpeech.OnInitListener onInitListener) {
        this.f34544a = onInitListener;
        this.f34545b = elVar;
    }

    final /* synthetic */ void a(int i7) {
        el elVar = this.f34545b;
        com.google.android.libraries.navigation.internal.ya.ar.k(elVar.f34551f.isDone());
        if (i7 == 0) {
            i7 = -1;
            try {
                elVar.f34554i = elVar.c();
                String strB = elVar.b();
                int i8 = (strB == null || !strB.equals("com.google.android.tts")) ? -1 : 0;
                elVar.f34550e.q(elVar.b());
                i7 = i8;
            } catch (Exception e7) {
                ((com.google.android.libraries.navigation.internal.ye.h) ((com.google.android.libraries.navigation.internal.ye.h) el.f34546a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).g(e7)).F((char) 1469)).p("Exception after TTS reported init SUCCESS");
            }
        }
        this.f34544a.onInit(i7);
    }

    @Override // android.speech.tts.TextToSpeech.OnInitListener
    public final void onInit(final int i7) {
        Runnable runnable = new Runnable() { // from class: com.google.android.libraries.navigation.internal.ro.ej
            @Override // java.lang.Runnable
            public final void run() {
                this.f34542a.a(i7);
            }
        };
        el elVar = this.f34545b;
        elVar.f34551f.l(runnable, elVar.f34548c);
    }
}
