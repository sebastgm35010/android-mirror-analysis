package com.google.android.libraries.navigation.internal.bs;

import com.google.android.libraries.navigation.internal.aco.id;
import com.google.android.libraries.navigation.internal.yc.go;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class at {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f20934a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f20936c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f20935b = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public id f20937d = null;

    private at(List list) {
        this.f20934a = list;
    }

    static at a() {
        return new at(new ArrayList());
    }

    final bn b() {
        return (bn) go.d(this.f20934a);
    }

    final void c() {
        this.f20935b = 0;
    }

    final bn[] d() {
        return (bn[]) this.f20934a.toArray(new bn[0]);
    }
}
