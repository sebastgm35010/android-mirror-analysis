package com.google.android.libraries.navigation.internal.aaq;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.util.Arrays;
import java.util.Stack;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f8037a = "c";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final b f8038b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final e f8039c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    @VisibleForTesting
    final int[] f8040d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    @VisibleForTesting
    final Stack f8041e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final com.google.android.libraries.navigation.internal.aau.i f8042f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f8043g;

    public c(int i7) {
        e eVar = e.f8045a;
        b bVar = b.f8036a;
        com.google.android.libraries.navigation.internal.aad.s.a(true, String.format("illegal cacheSize: %s", 16));
        com.google.android.libraries.navigation.internal.aad.s.k(eVar, "glUtils2");
        this.f8039c = eVar;
        this.f8038b = bVar;
        int[] iArr = new int[16];
        this.f8040d = iArr;
        Arrays.fill(iArr, 0);
        this.f8041e = new Stack();
        this.f8042f = new com.google.android.libraries.navigation.internal.aau.i(16, this);
        this.f8043g = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Integer a(@NonNull Object obj) {
        com.google.android.libraries.navigation.internal.aad.s.k(obj, "key");
        return (Integer) this.f8042f.get(obj);
    }

    public final /* bridge */ /* synthetic */ void b(@NonNull Object obj) {
        Integer num = (Integer) obj;
        if (num.intValue() != 0) {
            this.f8041e.add(num);
        }
    }

    public final String toString() {
        return String.format("pool|unused|active: %s => %s => %s", Arrays.toString(this.f8040d), this.f8041e, this.f8042f);
    }
}
