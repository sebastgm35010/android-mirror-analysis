package com.huawei.hms.scankit.p;

import android.graphics.Rect;

/* JADX INFO: renamed from: com.huawei.hms.scankit.p.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public class C0595j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f44462a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Rect f44463b;

    /* JADX INFO: renamed from: com.huawei.hms.scankit.p.j$a */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Rect f44464a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f44465b;

        public a(Rect rect, int i7) {
            this.f44464a = rect;
            this.f44465b = i7;
        }
    }

    public C0595j(int i7, Rect rect) {
        this.f44462a = i7;
        this.f44463b = new Rect(rect);
    }

    public int a() {
        return this.f44462a;
    }

    public Rect b() {
        return this.f44463b;
    }
}
