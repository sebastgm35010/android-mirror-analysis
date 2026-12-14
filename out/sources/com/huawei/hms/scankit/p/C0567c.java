package com.huawei.hms.scankit.p;

import android.graphics.Point;

/* JADX INFO: renamed from: com.huawei.hms.scankit.p.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public class C0567c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f44320a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f44321b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f44322c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Point f44323d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f44324e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f44325f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f44326g;

    /* JADX INFO: renamed from: com.huawei.hms.scankit.p.c$a */
    public static class a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Point f44331e;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f44327a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f44328b = 1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f44329c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f44330d = "off";

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f44332f = true;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f44333g = false;

        public a a(int i7) {
            this.f44328b = i7;
            return this;
        }

        public a b(int i7) {
            this.f44329c = i7;
            return this;
        }

        public a a(Point point) {
            this.f44331e = point;
            return this;
        }

        public a b(boolean z6) {
            this.f44332f = z6;
            return this;
        }

        public a a(boolean z6) {
            this.f44333g = z6;
            return this;
        }

        public C0567c a() {
            return new C0567c(this.f44327a, this.f44328b, this.f44329c, this.f44330d, this.f44331e, this.f44332f).a(this.f44333g);
        }
    }

    public int b() {
        return this.f44320a;
    }

    public int c() {
        return this.f44321b;
    }

    public int d() {
        return this.f44324e;
    }

    public boolean e() {
        return this.f44325f;
    }

    public String f() {
        return this.f44322c;
    }

    private C0567c(int i7, int i8, int i9, String str, Point point, boolean z6) {
        this.f44320a = i7;
        this.f44321b = i8;
        this.f44324e = i9;
        this.f44322c = str;
        this.f44323d = point;
        this.f44325f = z6;
    }

    public void a(int i7) {
        this.f44324e = i7;
    }

    public Point a() {
        return this.f44323d;
    }

    public void a(Point point) {
        this.f44323d = point;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public C0567c a(boolean z6) {
        this.f44326g = z6;
        return this;
    }
}
