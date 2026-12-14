package com.google.android.libraries.navigation.internal.qg;

import android.graphics.Bitmap;
import android.graphics.Rect;
import com.google.android.libraries.navigation.internal.ya.am;

/* JADX INFO: loaded from: classes4.dex */
abstract class t implements com.google.android.libraries.navigation.internal.qi.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Bitmap[] f33654a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.qi.k f33655b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.mb.b f33656c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f33657d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Boolean f33658e;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.qi.k[] f33659i;

    public t(com.google.android.libraries.navigation.internal.qi.k kVar, int i7, int i8, com.google.android.libraries.navigation.internal.mb.b bVar, Boolean bool) {
        this.f33655b = kVar;
        this.f33656c = bVar;
        this.f33657d = i7;
        this.f33654a = new Bitmap[i8];
        this.f33659i = new com.google.android.libraries.navigation.internal.qi.k[i8];
        this.f33658e = bool;
    }

    @Override // com.google.android.libraries.navigation.internal.qi.g
    public final synchronized void a(com.google.android.libraries.navigation.internal.qi.k kVar) {
        try {
            if (this.f33655b.a() == 0) {
                int i7 = -1;
                int i8 = 0;
                int i9 = 0;
                while (true) {
                    com.google.android.libraries.navigation.internal.qi.k[] kVarArr = this.f33659i;
                    if (i8 >= kVarArr.length) {
                        break;
                    }
                    if (am.a(kVarArr[i8], kVar)) {
                        this.f33654a[i8] = kVar.c();
                        i7 = i8;
                    }
                    if (this.f33654a[i8] != null) {
                        i9++;
                    }
                    i8++;
                }
                if (this.f33654a[i7] == null) {
                    this.f33655b.n(2);
                    this.f33655b.m(this.f33656c.g().toEpochMilli());
                    this.f33655b.i(false);
                    this.f33655b.h();
                }
                if (i9 == this.f33657d) {
                    Rect rect = this.f33658e.booleanValue() ? new Rect() : null;
                    Bitmap bitmapB = b(this.f33654a, rect);
                    if (bitmapB != null) {
                        this.f33655b.k(bitmapB);
                        this.f33655b.n(3);
                        if (rect != null) {
                            this.f33655b.j(rect);
                        }
                    } else {
                        this.f33655b.n(2);
                    }
                    this.f33655b.m(this.f33656c.g().toEpochMilli());
                    this.f33655b.i(false);
                    this.f33655b.h();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public abstract Bitmap b(Bitmap[] bitmapArr, Rect rect);
}
