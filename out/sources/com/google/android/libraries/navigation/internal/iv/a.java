package com.google.android.libraries.navigation.internal.iv;

import com.google.android.libraries.navigation.internal.ya.br;
import com.google.android.libraries.navigation.internal.ya.bv;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements com.google.android.libraries.navigation.internal.aei.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final br f26745a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    volatile transient boolean f26746b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    transient Object f26747c;

    public a(br brVar) {
        this.f26745a = brVar;
    }

    public static a b(br brVar) {
        return new a(brVar);
    }

    public static a c(Object obj) {
        return b(new bv(obj));
    }

    @Override // com.google.android.libraries.navigation.internal.aei.a
    public final Object a() {
        if (!this.f26746b) {
            synchronized (this) {
                try {
                    if (!this.f26746b) {
                        Object objA = this.f26745a.a();
                        this.f26747c = objA;
                        this.f26746b = true;
                        return objA;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f26747c;
    }

    public final String toString() {
        return "LazySingleton.of(" + String.valueOf(this.f26745a) + ")";
    }
}
