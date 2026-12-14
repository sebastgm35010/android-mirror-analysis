package com.google.android.libraries.navigation.internal.pb;

import com.google.android.libraries.geo.mapcore.api.model.ap;
import com.google.android.libraries.geo.mapcore.api.model.z;
import com.google.android.libraries.navigation.internal.ya.am;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f31039a = new b(null, new ap(new z(), new z()));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f31040b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.geo.mapcore.api.model.e f31041c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public z f31042d = null;

    public b(a aVar, com.google.android.libraries.geo.mapcore.api.model.e eVar) {
        this.f31040b = aVar;
        this.f31041c = eVar;
    }

    public final com.google.android.libraries.geo.mapcore.api.model.e a() {
        com.google.android.libraries.geo.mapcore.api.model.e eVar = this.f31041c;
        return eVar instanceof com.google.android.libraries.geo.mapcore.api.model.f ? eVar.a() : eVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        b bVar = (b) obj;
        return am.a(this.f31040b, bVar.f31040b) && am.a(a(), bVar.a());
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f31040b, a()});
    }

    public final String toString() {
        return String.format("%s - %s", this.f31040b, this.f31041c.a());
    }
}
