package com.airbnb.lottie.utils;

/* JADX INFO: loaded from: classes.dex */
public class MeanCalculator {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f1889n;
    private float sum;

    public void add(float f7) {
        float f8 = this.sum + f7;
        this.sum = f8;
        int i7 = this.f1889n + 1;
        this.f1889n = i7;
        if (i7 == Integer.MAX_VALUE) {
            this.sum = f8 / 2.0f;
            this.f1889n = i7 / 2;
        }
    }

    public float getMean() {
        int i7 = this.f1889n;
        if (i7 == 0) {
            return 0.0f;
        }
        return this.sum / i7;
    }
}
