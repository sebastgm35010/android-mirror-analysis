package com.google.android.libraries.navigation.internal.oj;

import android.graphics.Rect;
import com.google.android.libraries.navigation.internal.pf.bo;
import com.google.android.libraries.navigation.internal.ya.am;
import com.google.android.libraries.navigation.internal.yc.er;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Rect f29947a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Rect f29948b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f29949c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private er f29950d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Rect f29951e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private bo f29952f;

    public k(int i7, int i8) {
        this.f29951e = new Rect(0, 0, i7, i8);
    }

    @Deprecated
    public final synchronized Rect a() {
        try {
            if (this.f29947a == null) {
                this.f29947a = this.f29951e;
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f29947a;
    }

    public final synchronized Rect b() {
        try {
            if (this.f29948b == null) {
                this.f29948b = this.f29951e;
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f29948b;
    }

    public final synchronized k c() {
        k kVar;
        boolean z6;
        bo boVar;
        Rect rect = this.f29951e;
        kVar = new k(rect.width(), rect.height());
        Rect rect2 = this.f29947a;
        Rect rect3 = this.f29948b;
        synchronized (kVar) {
            try {
                z6 = true;
                if (am.a(rect2, kVar.f29947a) && am.a(rect3, kVar.f29948b)) {
                    z6 = false;
                }
                kVar.f29947a = rect2;
                kVar.f29948b = rect3;
                boVar = kVar.f29952f;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z6 && boVar != null) {
            boVar.f31517a.r();
        }
        return kVar;
    }

    public final synchronized er d() {
        try {
            if (this.f29950d == null) {
                this.f29950d = er.o(this.f29949c);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f29950d;
    }

    public final synchronized void e(bo boVar) {
        this.f29952f = boVar;
    }
}
