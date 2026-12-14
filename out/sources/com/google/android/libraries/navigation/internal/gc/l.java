package com.google.android.libraries.navigation.internal.gc;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension({"SMAP\nDeviceStatus.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeviceStatus.kt\ncom/google/android/apps/gmm/shared/devicestate/DeviceStatus\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,208:1\n1557#2:209\n1628#2,3:210\n*S KotlinDebug\n*F\n+ 1 DeviceStatus.kt\ncom/google/android/apps/gmm/shared/devicestate/DeviceStatus\n*L\n88#1:209\n88#1:210,3\n*E\n"})
public final class l implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f24765a = new k();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f24766d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f24767b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.nc.a f24768c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final d f24769e;

    static {
        com.google.android.libraries.navigation.internal.ye.j jVarE = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.gc.l");
        Intrinsics.i(jVarE, "forInjectedClassName(...)");
        f24766d = jVarE;
    }

    public l(Context applicationContext, d networkState, com.google.android.libraries.navigation.internal.nc.a gservicesWrapper) {
        Intrinsics.j(applicationContext, "applicationContext");
        Intrinsics.j(networkState, "networkState");
        Intrinsics.j(gservicesWrapper, "gservicesWrapper");
        this.f24767b = applicationContext;
        this.f24769e = networkState;
        this.f24768c = gservicesWrapper;
        new j(applicationContext);
    }

    @Override // com.google.android.libraries.navigation.internal.gc.d
    public final c a() {
        return this.f24769e.a();
    }

    @Override // com.google.android.libraries.navigation.internal.gc.d
    public final void b() {
        this.f24769e.b();
    }

    @Override // com.google.android.libraries.navigation.internal.gc.d
    public final boolean c() {
        return this.f24769e.c();
    }

    @Override // com.google.android.libraries.navigation.internal.gc.d
    public final boolean d() {
        return this.f24769e.d();
    }

    @Override // com.google.android.libraries.navigation.internal.gc.d
    public final boolean e() {
        return this.f24769e.e();
    }

    @Override // com.google.android.libraries.navigation.internal.gc.d
    public final boolean f() {
        return this.f24769e.f();
    }

    @Override // com.google.android.libraries.navigation.internal.gc.d
    public final boolean g() {
        return this.f24769e.g();
    }

    public final List h() {
        try {
            Set<String> setKeySet = this.f24768c.a("user_location_reporting:experiment:").keySet();
            ArrayList arrayList = new ArrayList(kotlin.collections.g.v(setKeySet, 10));
            for (String str : setKeySet) {
                Intrinsics.g(str);
                arrayList.add(kotlin.text.m.E(str, "user_location_reporting:experiment:", "", false, 4, null));
            }
            return arrayList;
        } catch (SecurityException unused) {
            ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F(484)).p("Failed to read from GServices. Missing READ_GSERVICES permission?");
            return kotlin.collections.f.k();
        }
    }
}
