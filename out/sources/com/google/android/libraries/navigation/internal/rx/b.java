package com.google.android.libraries.navigation.internal.rx;

import com.google.android.libraries.navigation.internal.rl.i;
import com.google.android.libraries.navigation.internal.ya.an;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final an f34833a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f34834b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final i f34835c;

    public b(an anVar, boolean z6, i iVar) {
        this.f34833a = anVar;
        this.f34834b = z6;
        this.f34835c = iVar;
    }

    @Override // com.google.android.libraries.navigation.internal.rx.e
    public final i c() {
        return this.f34835c;
    }

    @Override // com.google.android.libraries.navigation.internal.rx.e
    public final an d() {
        return this.f34833a;
    }

    @Override // com.google.android.libraries.navigation.internal.rx.e
    public final boolean e() {
        return this.f34834b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof e) {
            e eVar = (e) obj;
            if (this.f34833a.equals(eVar.d()) && this.f34834b == eVar.e() && this.f34835c.equals(eVar.c())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((true != this.f34834b ? 1237 : 1231) ^ 2097800333) * 1000003) ^ this.f34835c.hashCode();
    }

    public final String toString() {
        return "ReportIncidentWithoutLocationEvent{typeOptional=Optional.absent(), cooloffActive=" + this.f34834b + ", speedLimit=" + this.f34835c.toString() + "}";
    }
}
