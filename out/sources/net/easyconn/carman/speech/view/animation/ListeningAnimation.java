package net.easyconn.carman.speech.view.animation;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes8.dex */
public class ListeningAnimation {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f57305a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f57306b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f57307c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f57308d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f57309e;

    @Retention(RetentionPolicy.SOURCE)
    public @interface Direction {
    }

    public ListeningAnimation(float f7, float f8, float f9, float f10) {
        this.f57306b = f7;
        this.f57307c = f8;
        this.f57308d = f9;
        this.f57309e = f10;
    }

    public float a() {
        return this.f57307c;
    }

    public void b(float f7) {
        this.f57307c = f7;
    }
}
