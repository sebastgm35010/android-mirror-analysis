package com.google.android.libraries.navigation.internal.cv;

import com.google.android.libraries.navigation.internal.aco.bm;
import com.google.android.libraries.navigation.internal.cs.bb;
import com.google.android.libraries.navigation.internal.yc.er;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class i extends v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public er f22173a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public er f22174b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public er f22175c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f22176d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public bb f22177e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f22178f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public bm.a f22179g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public byte f22180h;

    @Override // com.google.android.libraries.navigation.internal.cv.v
    public final void a(List list) {
        this.f22174b = er.o(list);
    }

    @Override // com.google.android.libraries.navigation.internal.cv.v
    public final void b(List list) {
        this.f22175c = er.o(list);
    }

    @Override // com.google.android.libraries.navigation.internal.cv.v
    public final void c(er erVar) {
        Objects.requireNonNull(erVar);
        this.f22173a = erVar;
    }

    @Override // com.google.android.libraries.navigation.internal.cv.v
    public final void d(int i7) {
        this.f22176d = i7;
        this.f22180h = (byte) 1;
    }
}
