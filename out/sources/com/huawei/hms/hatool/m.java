package com.huawei.hms.hatool;

/* JADX INFO: loaded from: classes5.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k f43440a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public k f43441b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public k f43442c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public k f43443d;

    public m(String str) {
    }

    public k a() {
        return this.f43442c;
    }

    public k b() {
        return this.f43440a;
    }

    public k c() {
        return this.f43441b;
    }

    public k d() {
        return this.f43443d;
    }

    public k a(String str) {
        if (str.equals("oper")) {
            return c();
        }
        if (str.equals("maint")) {
            return b();
        }
        if (str.equals("diffprivacy")) {
            return a();
        }
        if (str.equals("preins")) {
            return d();
        }
        y.f("hmsSdk", "HiAnalyticsInstData.getConfig(type): wrong type: " + str);
        return null;
    }

    public void b(k kVar) {
        this.f43441b = kVar;
    }

    public void a(k kVar) {
        this.f43440a = kVar;
    }
}
