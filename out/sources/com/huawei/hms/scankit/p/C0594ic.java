package com.huawei.hms.scankit.p;

import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.google.api.client.http.HttpStatusCodes;

/* JADX INFO: renamed from: com.huawei.hms.scankit.p.ic, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public class C0594ic {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final C0594ic[] f44452a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static C0594ic[] f44453b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f44454c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f44455d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f44456e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f44457f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f44458g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f44459h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f44460i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f44461j;

    static {
        C0594ic[] c0594icArr = {new C0594ic(false, 3, 5, 8, 8, 1), new C0594ic(false, 5, 7, 10, 10, 1), new C0594ic(true, 5, 7, 16, 6, 1), new C0594ic(false, 8, 10, 12, 12, 1), new C0594ic(true, 10, 11, 14, 6, 2), new C0594ic(false, 12, 12, 14, 14, 1), new C0594ic(true, 16, 14, 24, 10, 1), new C0594ic(false, 18, 14, 16, 16, 1), new C0594ic(false, 22, 18, 18, 18, 1), new C0594ic(true, 22, 18, 16, 10, 2), new C0594ic(false, 30, 20, 20, 20, 1), new C0594ic(true, 32, 24, 16, 14, 2), new C0594ic(false, 36, 24, 22, 22, 1), new C0594ic(false, 44, 28, 24, 24, 1), new C0594ic(true, 49, 28, 22, 14, 2), new C0594ic(false, 62, 36, 14, 14, 4), new C0594ic(false, 86, 42, 16, 16, 4), new C0594ic(false, 114, 48, 18, 18, 4), new C0594ic(false, 144, 56, 20, 20, 4), new C0594ic(false, 174, 68, 22, 22, 4), new C0594ic(false, HttpStatusCodes.STATUS_CODE_NO_CONTENT, 84, 24, 24, 4, 102, 42), new C0594ic(false, 280, 112, 14, 14, 16, 140, 56), new C0594ic(false, 368, 144, 16, 16, 16, 92, 36), new C0594ic(false, 456, PsExtractor.AUDIO_STREAM, 18, 18, 16, 114, 48), new C0594ic(false, 576, 224, 20, 20, 16, 144, 56), new C0594ic(false, 696, 272, 22, 22, 16, 174, 68), new C0594ic(false, 816, 336, 24, 24, 16, 136, 56), new C0594ic(false, 1050, 408, 18, 18, 36, 175, 68), new C0594ic(false, 1304, 496, 20, 20, 36, 163, 62), new C0566bc()};
        f44452a = c0594icArr;
        f44453b = c0594icArr;
    }

    public C0594ic(boolean z6, int i7, int i8, int i9, int i10, int i11) {
        this(z6, i7, i8, i9, i10, i11, i7, i8);
    }

    public static C0594ic a(int i7, EnumC0598jc enumC0598jc, Mb mb, Mb mb2, boolean z6) {
        for (C0594ic c0594ic : f44453b) {
            if (!(enumC0598jc == EnumC0598jc.FORCE_SQUARE && c0594ic.f44454c) && ((enumC0598jc != EnumC0598jc.FORCE_RECTANGLE || c0594ic.f44454c) && ((mb == null || (c0594ic.g() >= mb.b() && c0594ic.f() >= mb.a())) && ((mb2 == null || (c0594ic.g() <= mb2.b() && c0594ic.f() <= mb2.a())) && i7 <= c0594ic.f44455d)))) {
                return c0594ic;
            }
        }
        if (!z6) {
            return null;
        }
        throw new IllegalArgumentException("Can't find a symbol arrangement that matches the message. Data codewords: " + i7);
    }

    private int h() {
        int i7 = this.f44459h;
        int i8 = 1;
        if (i7 != 1) {
            i8 = 2;
            if (i7 != 2 && i7 != 4) {
                if (i7 == 16) {
                    return 4;
                }
                if (i7 == 36) {
                    return 6;
                }
                throw new IllegalStateException("Cannot handle this number of data regions");
            }
        }
        return i8;
    }

    private int i() {
        int i7 = this.f44459h;
        if (i7 == 1 || i7 == 2) {
            return 1;
        }
        if (i7 == 4) {
            return 2;
        }
        if (i7 == 16) {
            return 4;
        }
        if (i7 == 36) {
            return 6;
        }
        throw new IllegalStateException("Cannot handle this number of data regions");
    }

    public final int b() {
        return this.f44456e;
    }

    public int c() {
        return this.f44455d / this.f44460i;
    }

    public final int d() {
        return i() * this.f44458g;
    }

    public final int e() {
        return h() * this.f44457f;
    }

    public final int f() {
        return d() + (i() * 2);
    }

    public final int g() {
        return e() + (h() * 2);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f44454c ? "Rectangular Symbol:" : "Square Symbol:");
        sb.append(" data region ");
        sb.append(this.f44457f);
        sb.append('x');
        sb.append(this.f44458g);
        sb.append(", symbol size ");
        sb.append(g());
        sb.append('x');
        sb.append(f());
        sb.append(", symbol data size ");
        sb.append(e());
        sb.append('x');
        sb.append(d());
        sb.append(", codewords ");
        sb.append(this.f44455d);
        sb.append('+');
        sb.append(this.f44456e);
        return sb.toString();
    }

    C0594ic(boolean z6, int i7, int i8, int i9, int i10, int i11, int i12, int i13) {
        this.f44454c = z6;
        this.f44455d = i7;
        this.f44456e = i8;
        this.f44457f = i9;
        this.f44458g = i10;
        this.f44459h = i11;
        this.f44460i = i12;
        this.f44461j = i13;
    }

    public final int b(int i7) {
        return this.f44461j;
    }

    public final int a() {
        return this.f44455d;
    }

    public int a(int i7) {
        return this.f44460i;
    }
}
