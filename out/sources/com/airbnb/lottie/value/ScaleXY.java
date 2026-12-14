package com.airbnb.lottie.value;

/* JADX INFO: loaded from: classes.dex */
public class ScaleXY {
    private float scaleX;
    private float scaleY;

    public ScaleXY(float f7, float f8) {
        this.scaleX = f7;
        this.scaleY = f8;
    }

    public boolean equals(float f7, float f8) {
        return this.scaleX == f7 && this.scaleY == f8;
    }

    public float getScaleX() {
        return this.scaleX;
    }

    public float getScaleY() {
        return this.scaleY;
    }

    public void set(float f7, float f8) {
        this.scaleX = f7;
        this.scaleY = f8;
    }

    public String toString() {
        return getScaleX() + "x" + getScaleY();
    }

    public ScaleXY() {
        this(1.0f, 1.0f);
    }
}
