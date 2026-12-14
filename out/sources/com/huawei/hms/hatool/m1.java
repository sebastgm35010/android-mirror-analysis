package com.huawei.hms.hatool;

import android.content.Context;

/* JADX INFO: loaded from: classes5.dex */
public class m1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k f43446a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public k f43447b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Context f43448c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f43449d;

    public m1(Context context) {
        if (context != null) {
            this.f43448c = context.getApplicationContext();
        }
        this.f43446a = new k();
        this.f43447b = new k();
    }

    public m1 a(int i7, String str) {
        k kVar;
        y.c("hmsSdk", "Builder.setCollectURL(int type,String collectURL) is execute.TYPE : " + i7);
        if (!v0.b(str)) {
            str = "";
        }
        if (i7 != 0) {
            if (i7 != 1) {
                y.f("hmsSdk", "Builder.setCollectURL(int type,String collectURL): invalid type!");
            } else {
                kVar = this.f43447b;
            }
            return this;
        }
        kVar = this.f43446a;
        kVar.b(str);
        return this;
    }

    @Deprecated
    public m1 b(boolean z6) {
        y.c("hmsSdk", "Builder.setEnableSN(boolean isReportSN) is execute.");
        this.f43446a.j().b(z6);
        this.f43447b.j().b(z6);
        return this;
    }

    @Deprecated
    public m1 c(boolean z6) {
        y.c("hmsSdk", "Builder.setEnableUDID(boolean isReportUDID) is execute.");
        this.f43446a.j().c(z6);
        this.f43447b.j().c(z6);
        return this;
    }

    public m1 a(String str) {
        y.c("hmsSdk", "Builder.setAppID is execute");
        this.f43449d = str;
        return this;
    }

    @Deprecated
    public m1 a(boolean z6) {
        y.c("hmsSdk", "Builder.setEnableImei(boolean isReportAndroidImei) is execute.");
        this.f43446a.j().a(z6);
        this.f43447b.j().a(z6);
        return this;
    }

    public void a() {
        if (this.f43448c == null) {
            y.b("hmsSdk", "analyticsConf create(): context is null,create failed!");
            return;
        }
        y.c("hmsSdk", "Builder.create() is execute.");
        j1 j1Var = new j1("_hms_config_tag");
        j1Var.b(new k(this.f43446a));
        j1Var.a(new k(this.f43447b));
        h1.a().a(this.f43448c);
        i1.a().a(this.f43448c);
        o1.c().a(j1Var);
        h1.a().a(this.f43449d);
    }
}
