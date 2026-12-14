package com.huawei.hms.scankit.aiscan.common;

import java.util.List;

/* JADX INFO: renamed from: com.huawei.hms.scankit.aiscan.common.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C0550e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f43726a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f43727b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f43728c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<byte[]> f43729d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f43730e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Integer f43731f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Integer f43732g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Object f43733h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f43734i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f43735j;

    public C0550e(byte[] bArr, String str, List<byte[]> list, String str2) {
        this(bArr, str, list, str2, -1, -1);
    }

    public int a() {
        return this.f43727b;
    }

    public void b(Integer num) {
        this.f43731f = num;
    }

    public byte[] c() {
        return this.f43726a;
    }

    public String d() {
        return this.f43728c;
    }

    public C0550e(byte[] bArr, String str, List<byte[]> list, String str2, int i7, int i8) {
        this.f43726a = bArr;
        this.f43727b = bArr == null ? 0 : bArr.length * 8;
        this.f43728c = str;
        this.f43729d = list;
        this.f43730e = str2;
        this.f43734i = i8;
        this.f43735j = i7;
    }

    public void a(int i7) {
        this.f43727b = i7;
    }

    public Object b() {
        return this.f43733h;
    }

    public void a(Integer num) {
        this.f43732g = num;
    }

    public void a(Object obj) {
        this.f43733h = obj;
    }
}
