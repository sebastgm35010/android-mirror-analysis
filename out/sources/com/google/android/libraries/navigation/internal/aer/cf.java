package com.google.android.libraries.navigation.internal.aer;

import java.util.Comparator;

/* JADX INFO: loaded from: classes4.dex */
final class cf implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ cg f18408a;

    public cf(cg cgVar) {
        this.f18408a = cgVar;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        cg cgVar = this.f18408a;
        cgVar.a(obj);
        cgVar.a(obj2);
        return obj.getClass().getName().compareTo(obj2.getClass().getName());
    }
}
