package com.google.android.libraries.navigation.internal.zi;

import android.content.Context;
import com.google.maps.android.BuildConfig;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f42440a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f42441b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f42442c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f42443d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f42444e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f42445f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f42446g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final l f42447h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f42448i;

    public b(Context context, String str, boolean z6, boolean z7, boolean z8, int i7, String str2, l lVar, int i8) {
        this.f42442c = context;
        this.f42440a = str;
        this.f42443d = z6;
        this.f42441b = z7;
        this.f42444e = z8;
        this.f42445f = i7;
        this.f42446g = str2;
        this.f42447h = lVar;
        this.f42448i = i8;
    }

    @Override // com.google.android.libraries.navigation.internal.zi.k
    public final int a() {
        return this.f42445f;
    }

    @Override // com.google.android.libraries.navigation.internal.zi.k
    public final int b() {
        return this.f42448i;
    }

    @Override // com.google.android.libraries.navigation.internal.zi.k
    public final Context c() {
        return this.f42442c;
    }

    @Override // com.google.android.libraries.navigation.internal.zi.k
    public final l d() {
        return this.f42447h;
    }

    @Override // com.google.android.libraries.navigation.internal.zi.k
    public final String e() {
        return this.f42446g;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof k) {
            k kVar = (k) obj;
            Context context = this.f42442c;
            if (context != null ? context.equals(kVar.c()) : kVar.c() == null) {
                String str = this.f42440a;
                if (str != null ? str.equals(kVar.f()) : kVar.f() == null) {
                    if (this.f42443d == kVar.i()) {
                        kVar.j();
                        if (this.f42441b == kVar.g()) {
                            kVar.k();
                            if (this.f42444e == kVar.h() && this.f42445f == kVar.a()) {
                                kVar.l();
                                kVar.m();
                                String str2 = this.f42446g;
                                if (str2 != null ? str2.equals(kVar.e()) : kVar.e() == null) {
                                    l lVar = this.f42447h;
                                    if (lVar != null ? lVar.equals(kVar.d()) : kVar.d() == null) {
                                        if (this.f42448i == kVar.b()) {
                                            return true;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.zi.k
    public final String f() {
        return this.f42440a;
    }

    @Override // com.google.android.libraries.navigation.internal.zi.k
    public final boolean g() {
        return this.f42441b;
    }

    @Override // com.google.android.libraries.navigation.internal.zi.k
    public final boolean h() {
        return this.f42444e;
    }

    public final int hashCode() {
        Context context = this.f42442c;
        int iHashCode = context == null ? 0 : context.hashCode();
        String str = this.f42440a;
        int iHashCode2 = (((((((((((((iHashCode ^ 1000003) * 1000003) ^ (str == null ? 0 : str.hashCode())) * 1000003) ^ (true != this.f42443d ? 1237 : 1231)) * 1000003) ^ 1237) * 1000003) ^ (true != this.f42441b ? 1237 : 1231)) * 1000003) ^ 1237) * 1000003) ^ (true != this.f42444e ? 1237 : 1231)) * 1000003;
        int i7 = this.f42445f;
        String str2 = this.f42446g;
        int iHashCode3 = (((iHashCode2 ^ i7) * 583896283) ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        l lVar = this.f42447h;
        return ((iHashCode3 ^ (lVar != null ? lVar.hashCode() : 0)) * 1000003) ^ this.f42448i;
    }

    @Override // com.google.android.libraries.navigation.internal.zi.k
    public final boolean i() {
        return this.f42443d;
    }

    @Override // com.google.android.libraries.navigation.internal.zi.k
    public final void j() {
    }

    @Override // com.google.android.libraries.navigation.internal.zi.k
    public final void k() {
    }

    @Override // com.google.android.libraries.navigation.internal.zi.k
    public final void l() {
    }

    @Override // com.google.android.libraries.navigation.internal.zi.k
    public final void m() {
    }

    public final String toString() {
        l lVar = this.f42447h;
        return "CronetConfig{context=" + String.valueOf(this.f42442c) + ", storagePath=" + this.f42440a + ", enableQuic=" + this.f42443d + ", enableBrotli=false, enableCertificateCache=" + this.f42441b + ", enableHttpCache=false, enableNetworkQualityEstimator=" + this.f42444e + ", diskCacheSizeBytes=" + this.f42445f + ", inMemoryFallbackCacheSizeBytes=0, libraryLoader=" + BuildConfig.TRAVIS + ", experimentalOptions=" + this.f42446g + ", cronetEngineBuilderFactory=" + String.valueOf(lVar) + ", threadPriority=" + this.f42448i + "}";
    }
}
