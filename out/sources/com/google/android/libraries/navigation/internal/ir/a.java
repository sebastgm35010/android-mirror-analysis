package com.google.android.libraries.navigation.internal.ir;

import com.google.android.exoplayer2.PlaybackException;

/* JADX INFO: loaded from: classes4.dex */
public enum a {
    DEFAULT("Default", 10, 120, 12000, 30),
    EXTERNAL("External", 10, 10, 12000, 30),
    EMBEDDED_DEFAULT("Embedded Default", 20, 120, 15000, 30),
    EV_IDAT("EV Certification", 100, 100, 100000, 200),
    HUGE("Huge", 90, 720, 100000, 200),
    UNLIMITED("Unlimited", 0, 0, 0, 0),
    SMALL("Small", 5, 5, PlaybackException.ERROR_CODE_DRM_UNSPECIFIED, 30);


    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f26708h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f26709i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f26710j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f26711k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f26712l;

    a(String str, int i7, int i8, int i9, int i10) {
        this.f26708h = str;
        this.f26711k = i9;
        this.f26712l = i10;
        this.f26709i = i7;
        this.f26710j = i8;
    }

    public final boolean a() {
        int i7;
        int i8 = this.f26709i;
        return i8 != 0 && i8 <= 10 && (i7 = this.f26710j) != 0 && i7 <= 10;
    }
}
