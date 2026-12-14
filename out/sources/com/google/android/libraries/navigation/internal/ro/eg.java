package com.google.android.libraries.navigation.internal.ro;

import android.app.Application;
import android.speech.tts.TextToSpeech;
import java.util.Locale;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
final class eg implements com.google.android.libraries.navigation.internal.rp.n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile int f34529a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Application f34530b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f34531c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.p003if.h f34532d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.rp.o f34533e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile boolean f34534f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ec f34535g;

    public eg(Application application, Executor executor, com.google.android.libraries.navigation.internal.p003if.h hVar, ec ecVar) {
        this.f34530b = application;
        this.f34531c = executor;
        this.f34532d = hVar;
        this.f34535g = ecVar;
    }

    private final synchronized void e(com.google.android.libraries.navigation.internal.rp.m mVar, com.google.android.libraries.navigation.internal.rp.o oVar) {
        this.f34533e = oVar;
        ef efVar = new ef(this, mVar);
        if (((el) oVar).f34552g == null) {
            final ek ekVar = new ek((el) oVar, efVar);
            Executor executor = ((el) oVar).f34548c;
            final el elVar = (el) oVar;
            executor.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.ro.ei
                @Override // java.lang.Runnable
                public final void run() {
                    com.google.android.libraries.navigation.internal.io.ap.ALERT_CONTROLLER.f();
                    el elVar2 = elVar;
                    TextToSpeech.OnInitListener onInitListener = ekVar;
                    try {
                        elVar2.f34552g = ec.a(elVar2.f34547b, onInitListener);
                        elVar2.f34553h = null;
                    } catch (Throwable th) {
                        try {
                            ((com.google.android.libraries.navigation.internal.ye.h) ((com.google.android.libraries.navigation.internal.ye.h) el.f34546a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).g(th)).F(1468)).p("Exception or error creating TTS");
                            onInitListener.onInit(-1);
                        } finally {
                            elVar2.f34551f.d(null);
                        }
                    }
                }
            });
        }
    }

    @Override // com.google.android.libraries.navigation.internal.rp.n
    public final com.google.android.libraries.navigation.internal.rp.o a() {
        return this.f34533e;
    }

    public final synchronized void b(int i7, Locale locale, com.google.android.libraries.navigation.internal.rp.m mVar) {
        boolean z6;
        TextToSpeech textToSpeech;
        com.google.android.libraries.navigation.internal.rp.o oVar;
        int i8 = -2;
        if (i7 == 0) {
            try {
                com.google.android.libraries.navigation.internal.rp.o oVar2 = this.f34533e;
                if (oVar2 != null) {
                    Locale localeC = oVar2.c();
                    int iIsLanguageAvailable = (localeC == null || (textToSpeech = ((el) oVar2).f34552g) == null) ? -2 : textToSpeech.isLanguageAvailable(localeC);
                    if (!el.f(locale, localeC)) {
                        iIsLanguageAvailable = oVar2.a(locale);
                        oVar2.c();
                    }
                    if (iIsLanguageAvailable == -2 || iIsLanguageAvailable == -1) {
                        i7 = 0;
                        z6 = false;
                    } else {
                        com.google.android.libraries.navigation.internal.rp.o oVar3 = this.f34533e;
                        TextToSpeech textToSpeech2 = ((el) oVar3).f34552g;
                        if (textToSpeech2 != null) {
                            textToSpeech2.setSpeechRate(1.0f);
                            ((el) oVar3).f34552g.setPitch(1.0f);
                        }
                        z6 = true;
                        i7 = 0;
                    }
                    i8 = iIsLanguageAvailable;
                } else {
                    i7 = 0;
                    z6 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        } else {
            z6 = false;
        }
        this.f34534f = true;
        if (i7 == 0 && (oVar = this.f34533e) != null) {
            oVar.c();
        }
        if (z6) {
            mVar.a(0);
        } else if (i8 == -1) {
            mVar.a(1);
        } else {
            mVar.a(2);
        }
        notifyAll();
    }

    @Override // com.google.android.libraries.navigation.internal.rp.n
    public final void c(com.google.android.libraries.navigation.internal.rp.m mVar, com.google.android.libraries.navigation.internal.sl.c cVar) {
        e(mVar, new el(this.f34530b, this.f34531c, this.f34532d, cVar, this.f34535g));
    }

    @Override // com.google.android.libraries.navigation.internal.rp.n
    public final synchronized boolean d(Locale locale, com.google.android.libraries.navigation.internal.rp.m mVar) {
        if (!this.f34534f) {
            return false;
        }
        this.f34534f = false;
        b(this.f34529a, locale, mVar);
        return true;
    }
}
