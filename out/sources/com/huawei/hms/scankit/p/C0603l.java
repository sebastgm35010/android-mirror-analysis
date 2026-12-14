package com.huawei.hms.scankit.p;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.huawei.hms.scankit.p.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public class C0603l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f44484a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f44485b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<Integer> f44486c;

    public C0603l(int i7, int i8, List<Integer> list) {
        this.f44484a = i7;
        this.f44485b = i8;
        this.f44486c = new ArrayList(list);
    }

    public List<Integer> a() {
        return this.f44486c;
    }

    public int b() {
        return this.f44485b;
    }

    public int c() {
        return this.f44484a;
    }
}
