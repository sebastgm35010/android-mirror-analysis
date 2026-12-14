package com.ta.utdid2.device;

/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f45802d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f45803e = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f45804f = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f45805g = "";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f45800a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f45801b = 0;

    void a(long j7) {
        this.f45801b = j7;
    }

    void b(long j7) {
        this.f45800a = j7;
    }

    void c(String str) {
        this.f45803e = str;
    }

    void d(String str) {
        this.f45804f = str;
    }

    public String e() {
        return this.f45802d;
    }

    public String f() {
        return this.f45805g;
    }

    public String getDeviceId() {
        return this.f45804f;
    }

    public String getImsi() {
        return this.f45803e;
    }

    long a() {
        return this.f45800a;
    }

    void b(String str) {
        this.f45802d = str;
    }

    void e(String str) {
        this.f45805g = str;
    }
}
