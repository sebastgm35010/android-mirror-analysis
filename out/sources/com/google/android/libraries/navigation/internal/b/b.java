package com.google.android.libraries.navigation.internal.b;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f20378a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f20379b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f20380c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f20381d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f20382e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f20383f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map f20384g = Collections.emptyMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public List f20385h;

    public static /* synthetic */ String b(int i7, String str) {
        return str + i7;
    }

    public static /* synthetic */ String e(Object obj, String str, String str2) {
        return str + String.valueOf(obj) + str2;
    }

    public static /* synthetic */ String g(String str, String str2, String str3) {
        return str2 + str + str3;
    }

    public static /* synthetic */ String j(int i7, String str, String str2) {
        return str + i7 + str2;
    }

    public static /* synthetic */ String k(int i7, int i8, String str, String str2, String str3) {
        return str + i8 + str2 + i7 + str3;
    }

    public static /* synthetic */ String l(int i7, int i8, String str, String str2) {
        return str + i8 + str2 + i7;
    }

    public static /* synthetic */ String m(int i7, int i8, int i9, String str, String str2, String str3) {
        return str + i9 + str2 + i8 + str3 + i7;
    }

    public static /* synthetic */ String n(Object obj, String str, String str2) {
        return str + obj.toString() + str2;
    }

    final boolean a(long j7) {
        return this.f20382e < j7;
    }
}
