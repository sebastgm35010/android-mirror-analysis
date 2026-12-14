package com.google.android.libraries.navigation.internal.gc;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.google.android.libraries.navigation.internal.abb.ln;
import kotlin.Deprecated;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.k0;
import kotlinx.coroutines.flow.v;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated(message = "use [DeviceNetworkStateImpl] instead on API 23+")
@SourceDebugExtension({"SMAP\nNetworkInfoBasedDeviceNetworkStatus.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NetworkInfoBasedDeviceNetworkStatus.kt\ncom/google/android/apps/gmm/shared/devicestate/NetworkInfoBasedDeviceNetworkStatus\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 Level.kt\ncom/google/android/libraries/geo/common/flogger/Level$Companion\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,321:1\n12511#2,2:322\n39#3:324\n1#4:325\n*S KotlinDebug\n*F\n+ 1 NetworkInfoBasedDeviceNetworkStatus.kt\ncom/google/android/apps/gmm/shared/devicestate/NetworkInfoBasedDeviceNetworkStatus\n*L\n169#1:322,2\n247#1:324\n*E\n"})
public final class q implements d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f24786b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v f24787a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f24788c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.gm.a f24789d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile NetworkInfo f24790e;

    static {
        com.google.android.libraries.navigation.internal.ye.j jVarE = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.gc.q");
        Intrinsics.i(jVarE, "forInjectedClassName(...)");
        f24786b = jVarE;
    }

    public q(Context applicationContext, com.google.android.libraries.navigation.internal.gm.a offlineModeController) {
        Intrinsics.j(applicationContext, "applicationContext");
        Intrinsics.j(offlineModeController, "offlineModeController");
        this.f24788c = applicationContext;
        this.f24789d = offlineModeController;
        this.f24787a = k0.a(new c(false, ln.f9339b, 4));
    }

    @Override // com.google.android.libraries.navigation.internal.gc.d
    public final /* synthetic */ c a() {
        return (c) this.f24787a.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0050 A[Catch: SecurityException -> 0x0045, TryCatch #0 {SecurityException -> 0x0045, blocks: (B:3:0x000f, B:5:0x0018, B:8:0x0021, B:23:0x0042, B:30:0x0052, B:32:0x005e, B:26:0x0047, B:27:0x004a, B:28:0x004d, B:29:0x0050, B:31:0x0056), top: B:36:0x000f }] */
    @Override // com.google.android.libraries.navigation.internal.gc.d
    public final void b() {
        c cVar;
        int i7;
        Object systemService = this.f24788c.getSystemService("connectivity");
        Intrinsics.h(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) systemService).getActiveNetworkInfo();
            this.f24790e = activeNetworkInfo;
            if (activeNetworkInfo == null || this.f24789d.a()) {
                cVar = new c(false, ln.f9339b, 4);
            } else {
                boolean zIsConnected = activeNetworkInfo.isConnected();
                int type = activeNetworkInfo.getType();
                if (type == 0) {
                    i7 = ln.f9341d;
                } else if (type == 1) {
                    i7 = ln.f9340c;
                } else if (type == 2 || type == 3 || type == 4 || type == 5) {
                    i7 = ln.f9341d;
                } else if (type != 7) {
                    i7 = type != 9 ? ln.f9338a : ln.f9343f;
                } else {
                    i7 = ln.f9342e;
                }
                cVar = new c(zIsConnected, i7, 4);
            }
            this.f24787a.setValue(cVar);
        } catch (SecurityException e7) {
            com.google.android.libraries.navigation.internal.nb.a aVar = com.google.android.libraries.navigation.internal.nb.a.f29224a;
            com.google.android.libraries.navigation.internal.ye.h hVarD = f24786b.d(com.google.android.libraries.navigation.internal.nb.a.f29224a);
            Intrinsics.i(hVarD, "at(...)");
            ((com.google.android.libraries.navigation.internal.ye.h) hVarD.g(e7).F(487)).p("Failed to get active network info");
        }
    }

    @Override // com.google.android.libraries.navigation.internal.gc.d
    public final boolean c() {
        return this.f24788c.getPackageManager().hasSystemFeature("android.hardware.telephony");
    }

    @Override // com.google.android.libraries.navigation.internal.gc.d
    public final boolean d() {
        NetworkInfo networkInfo;
        if (this.f24789d.a() || (networkInfo = this.f24790e) == null) {
            return false;
        }
        return networkInfo.isConnected();
    }

    @Override // com.google.android.libraries.navigation.internal.gc.d
    public final boolean e() {
        b();
        return d();
    }

    @Override // com.google.android.libraries.navigation.internal.gc.d
    public final boolean f() {
        NetworkInfo networkInfo = this.f24790e;
        return networkInfo != null && networkInfo.getType() == 1 && networkInfo.isConnected();
    }

    @Override // com.google.android.libraries.navigation.internal.gc.d
    public final boolean g() {
        Object objB;
        try {
            Result.Companion companion = Result.INSTANCE;
            objB = Result.b(Boolean.valueOf(Intrinsics.e("wifi-only", Class.forName("android.os.SystemProperties").getMethod("get", String.class).invoke(null, "ro.carrier"))));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objB = Result.b(ResultKt.a(th));
        }
        if (Result.d(objB) != null) {
            objB = Boolean.FALSE;
        }
        return ((Boolean) objB).booleanValue();
    }
}
