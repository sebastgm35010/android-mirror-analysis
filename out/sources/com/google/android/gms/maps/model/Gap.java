package com.google.android.gms.maps.model;

/* JADX INFO: loaded from: classes3.dex */
public final class Gap extends PatternItem {
    public final float length;

    public Gap(float f7) {
        super(2, Float.valueOf(Math.max(f7, 0.0f)));
        this.length = Math.max(f7, 0.0f);
    }

    @Override // com.google.android.gms.maps.model.PatternItem
    public String toString() {
        return "[Gap: length=" + this.length + "]";
    }
}
