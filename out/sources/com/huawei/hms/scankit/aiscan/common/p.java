package com.huawei.hms.scankit.aiscan.common;

import com.huawei.hms.scankit.p.L;

/* JADX INFO: loaded from: classes5.dex */
public class p implements Comparable<p> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public L f43775a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f43776b;

    public p(L l6, int i7) {
        this.f43775a = l6;
        this.f43776b = i7;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(p pVar) {
        return Float.compare((-pVar.f43775a.g()) + pVar.f43775a.h(), (-this.f43775a.g()) + this.f43775a.h());
    }
}
