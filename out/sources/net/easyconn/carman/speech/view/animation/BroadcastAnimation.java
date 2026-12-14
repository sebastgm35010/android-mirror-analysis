package net.easyconn.carman.speech.view.animation;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes8.dex */
public class BroadcastAnimation {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f57302a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f57303b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f57304c;

    @Retention(RetentionPolicy.SOURCE)
    public @interface Direction {
    }

    public BroadcastAnimation(float f7, float f8, float f9) {
        this.f57302a = f7;
        this.f57303b = f8;
        this.f57304c = f9;
    }

    public float a() {
        return this.f57303b;
    }

    public float b() {
        return this.f57304c;
    }

    public float c() {
        return this.f57302a;
    }
}
