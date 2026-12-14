package com.google.maps.android.geometry;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes5.dex */
public class Point {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final double f42934x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final double f42935y;

    public Point(double d7, double d8) {
        this.f42934x = d7;
        this.f42935y = d8;
    }

    @NonNull
    public String toString() {
        return "Point{x=" + this.f42934x + ", y=" + this.f42935y + '}';
    }
}
