package com.google.android.libraries.geo.mapcore.api.model;

import net.easyconn.carman.utils.FileUtils;

/* JADX INFO: loaded from: classes4.dex */
public final class aw implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3669a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3670b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.acg.an f3671c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f3672d;

    public aw(String str, String str2, com.google.android.libraries.navigation.internal.acg.an anVar, boolean z6) {
        this.f3670b = str;
        this.f3669a = str2;
        this.f3671c = anVar;
        this.f3672d = z6;
    }

    public static aw a() {
        return new aw("m", com.google.android.libraries.navigation.internal.acg.an.GMM_VECTOR_BASE);
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return this.f3670b.compareTo(((aw) obj).f3670b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof aw) {
            return com.google.android.libraries.navigation.internal.ya.am.a(this.f3670b, ((aw) obj).f3670b);
        }
        return false;
    }

    public final int hashCode() {
        return this.f3670b.hashCode();
    }

    public final String toString() {
        return this.f3670b;
    }

    public aw(String str, com.google.android.libraries.navigation.internal.acg.an anVar) {
        this(str + FileUtils.FILE_EXTENSION_SEPARATOR + anVar.name(), str, anVar, true);
    }
}
