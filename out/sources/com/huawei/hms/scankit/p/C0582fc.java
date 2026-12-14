package com.huawei.hms.scankit.p;

import java.nio.charset.StandardCharsets;

/* JADX INFO: renamed from: com.huawei.hms.scankit.p.fc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
final class C0582fc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f44369a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private EnumC0598jc f44370b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Mb f44371c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Mb f44372d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final StringBuilder f44373e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f44374f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f44375g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private C0594ic f44376h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f44377i;

    C0582fc(String str) {
        byte[] bytes = str.getBytes(StandardCharsets.ISO_8859_1);
        StringBuilder sb = new StringBuilder(bytes.length);
        int length = bytes.length;
        for (int i7 = 0; i7 < length; i7++) {
            char c7 = (char) (bytes[i7] & 255);
            if (c7 == '?' && str.charAt(i7) != '?') {
                throw new IllegalArgumentException("Message contains characters outside ISO-8859-1 encoding.");
            }
            sb.append(c7);
        }
        this.f44369a = sb.toString();
        this.f44370b = EnumC0598jc.FORCE_NONE;
        this.f44373e = new StringBuilder(str.length());
        this.f44375g = -1;
    }

    private int l() {
        return this.f44369a.length() - this.f44377i;
    }

    public void a(EnumC0598jc enumC0598jc) {
        this.f44370b = enumC0598jc;
    }

    public StringBuilder b() {
        return this.f44373e;
    }

    public char c() {
        return this.f44369a.charAt(this.f44374f);
    }

    public String d() {
        return this.f44369a;
    }

    public int e() {
        return this.f44375g;
    }

    public int f() {
        return l() - this.f44374f;
    }

    public C0594ic g() {
        return this.f44376h;
    }

    public boolean h() {
        return this.f44374f < l();
    }

    public void i() {
        this.f44375g = -1;
    }

    public void j() {
        this.f44376h = null;
    }

    public void k() {
        c(a());
    }

    public void a(Mb mb, Mb mb2) {
        this.f44371c = mb;
        this.f44372d = mb2;
    }

    public void b(int i7) {
        this.f44375g = i7;
    }

    public void c(int i7) {
        C0594ic c0594ic = this.f44376h;
        if (c0594ic == null || i7 > c0594ic.a()) {
            this.f44376h = C0594ic.a(i7, this.f44370b, this.f44371c, this.f44372d, true);
        }
    }

    public void a(int i7) {
        this.f44377i = i7;
    }

    public void a(String str) {
        this.f44373e.append(str);
    }

    public void a(char c7) {
        this.f44373e.append(c7);
    }

    public int a() {
        return this.f44373e.length();
    }
}
