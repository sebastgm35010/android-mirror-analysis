package com.google.android.libraries.navigation.internal.c;

import androidx.annotation.VisibleForTesting;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@VisibleForTesting
final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    long f21458a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final String f21459b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final String f21460c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final long f21461d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final long f21462e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final long f21463f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final long f21464g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final List f21465h;

    public f(String str, String str2, long j7, long j8, long j9, long j10, List list) {
        this.f21459b = str;
        this.f21460c = true == "".equals(str2) ? null : str2;
        this.f21461d = j7;
        this.f21462e = j8;
        this.f21463f = j9;
        this.f21464g = j10;
        this.f21465h = list;
    }

    static f a(g gVar) throws IOException {
        if (h.e(gVar) != 538247942) {
            throw new IOException();
        }
        String strH = h.h(gVar);
        String strH2 = h.h(gVar);
        long jF = h.f(gVar);
        long jF2 = h.f(gVar);
        long jF3 = h.f(gVar);
        long jF4 = h.f(gVar);
        int iE = h.e(gVar);
        if (iE < 0) {
            throw new IOException(com.google.android.libraries.navigation.internal.b.b.b(iE, "readHeaderList size="));
        }
        List listEmptyList = iE == 0 ? Collections.emptyList() : new ArrayList();
        for (int i7 = 0; i7 < iE; i7++) {
            listEmptyList.add(new com.google.android.libraries.navigation.internal.b.k(h.h(gVar).intern(), h.h(gVar).intern()));
        }
        return new f(strH, strH2, jF, jF2, jF3, jF4, listEmptyList);
    }
}
