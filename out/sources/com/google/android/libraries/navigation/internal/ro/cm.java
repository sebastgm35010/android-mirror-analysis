package com.google.android.libraries.navigation.internal.ro;

import android.media.AudioAttributes;
import android.media.MediaPlayer;
import android.media.audiofx.LoudnessEnhancer;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public final class cm implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f34418a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private cj f34419b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AtomicBoolean f34420c = new AtomicBoolean(false);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AtomicBoolean f34421d = new AtomicBoolean(false);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.rp.r f34422e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private MediaPlayer f34423f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Executor f34424g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.p003if.h f34425h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f34426i;

    public cm(MediaPlayer mediaPlayer, com.google.android.libraries.navigation.internal.rp.r rVar, Executor executor, int i7, com.google.android.libraries.navigation.internal.p003if.h hVar) {
        this.f34423f = mediaPlayer;
        this.f34422e = rVar;
        this.f34424g = executor;
        this.f34426i = i7;
        this.f34425h = hVar;
        mediaPlayer.setAudioAttributes(new AudioAttributes.Builder().setUsage(12).setContentType(1).build());
        if (com.google.android.libraries.navigation.internal.i.a.a()) {
            this.f34419b = new cj();
        }
        g(mediaPlayer);
    }

    private final void g(MediaPlayer mediaPlayer) {
        cj cjVar;
        mediaPlayer.setVolume(1.0f, 1.0f);
        int audioSessionId = mediaPlayer.getAudioSessionId();
        if (!com.google.android.libraries.navigation.internal.i.a.a() || (cjVar = this.f34419b) == null) {
            return;
        }
        int i7 = this.f34422e.f34711d;
        try {
            LoudnessEnhancer loudnessEnhancer = new LoudnessEnhancer(audioSessionId);
            cjVar.f34415a = loudnessEnhancer;
            loudnessEnhancer.setEnabled(true);
            LoudnessEnhancer loudnessEnhancer2 = cjVar.f34415a;
            if (loudnessEnhancer2 != null) {
                loudnessEnhancer2.setTargetGain(i7 * 100);
            }
        } catch (Exception unused) {
            ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 1393)).p("Error when enabling loudness enhancer:");
        }
    }

    private final synchronized void h() {
        MediaPlayer mediaPlayer = this.f34423f;
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            this.f34423f.release();
            this.f34423f = null;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ro.c
    public final long a() {
        if (!((com.google.android.libraries.navigation.internal.abd.cq) this.f34425h.b()).f10118l) {
            MediaPlayer mediaPlayer = this.f34423f;
            return mediaPlayer == null ? -1 : mediaPlayer.getDuration();
        }
        MediaPlayer mediaPlayer2 = this.f34423f;
        if (mediaPlayer2 == null || !this.f34420c.get() || !this.f34421d.get()) {
            return -1L;
        }
        try {
            return mediaPlayer2.getDuration();
        } catch (RuntimeException unused) {
            ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 1394)).p("MediaPlayer.getDuration() failed.");
            return -1L;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ro.c
    public final void b() {
        f();
    }

    @Override // com.google.android.libraries.navigation.internal.ro.c
    public final synchronized void c(a aVar) {
        com.google.android.libraries.navigation.internal.ya.ar.k(this.f34420c.get());
        this.f34418a = aVar;
        MediaPlayer mediaPlayer = this.f34423f;
        if (mediaPlayer == null) {
            if (aVar != null) {
                aVar.a(this);
            }
        } else {
            mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.google.android.libraries.navigation.internal.ro.ck
                @Override // android.media.MediaPlayer.OnCompletionListener
                public final void onCompletion(MediaPlayer mediaPlayer2) {
                    this.f34416a.f();
                }
            });
            g(mediaPlayer);
            aVar.b(this);
            mediaPlayer.start();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ro.c
    public final boolean d() {
        this.f34420c.set(true);
        MediaPlayer mediaPlayer = this.f34423f;
        if (mediaPlayer != null) {
            try {
                mediaPlayer.prepare();
                this.f34421d.set(true);
            } catch (Exception unused) {
                ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 1404)).p("Exception while preparing MediaPlayer");
                mediaPlayer.release();
                this.f34423f = null;
                this.f34420c.set(false);
                this.f34421d.set(false);
            }
        }
        return this.f34420c.get();
    }

    @Override // com.google.android.libraries.navigation.internal.ro.c
    public final int e() {
        return this.f34426i;
    }

    final void f() {
        cj cjVar;
        h();
        if (com.google.android.libraries.navigation.internal.i.a.a() && (cjVar = this.f34419b) != null) {
            LoudnessEnhancer loudnessEnhancer = cjVar.f34415a;
            if (loudnessEnhancer != null) {
                loudnessEnhancer.release();
                cjVar.f34415a = null;
            }
            this.f34419b = null;
        }
        this.f34424g.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.ro.cl
            @Override // java.lang.Runnable
            public final void run() {
                cm cmVar = this.f34417a;
                a aVar = cmVar.f34418a;
                if (aVar != null) {
                    aVar.a(cmVar);
                }
                cmVar.f34418a = null;
            }
        });
    }
}
