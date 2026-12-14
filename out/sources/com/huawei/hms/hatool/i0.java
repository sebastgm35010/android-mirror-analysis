package com.huawei.hms.hatool;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class i0 implements n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f43369a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f43370b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f43371c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f43372d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f43373e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public List<q> f43374f;

    public i0(byte[] bArr, String str, String str2, String str3, String str4, List<q> list) {
        this.f43369a = (byte[]) bArr.clone();
        this.f43370b = str;
        this.f43371c = str2;
        this.f43373e = str3;
        this.f43372d = str4;
        this.f43374f = list;
    }

    public final b0 a(Map<String, String> map) {
        return a0.a(this.f43370b, this.f43369a, map);
    }

    public final void b() {
        o0.c().a(new l0(this.f43374f, this.f43371c, this.f43372d, this.f43373e));
    }

    @Override // java.lang.Runnable
    public void run() {
        y.c("hmsSdk", "send data running");
        int iB = a(a()).b();
        if (iB != 200) {
            b();
            return;
        }
        y.b("hmsSdk", "events PostRequest sendevent TYPE : %s, TAG : %s, resultCode: %d ,reqID:" + this.f43372d, this.f43373e, this.f43371c, Integer.valueOf(iB));
    }

    public final Map<String, String> a() {
        return d1.b(this.f43371c, this.f43373e, this.f43372d);
    }
}
