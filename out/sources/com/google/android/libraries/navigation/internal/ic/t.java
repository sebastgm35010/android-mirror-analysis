package com.google.android.libraries.navigation.internal.ic;

import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public class t implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f26193a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f26194b;

    public t(s sVar, String str) {
        this.f26193a = sVar;
        this.f26194b = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return Intrinsics.e(this.f26193a.a(), tVar.f26193a.a()) && Intrinsics.e(this.f26194b, tVar.f26194b);
    }

    public final int hashCode() {
        return Objects.hash(this.f26193a.a(), this.f26194b);
    }

    public final String toString() {
        return this.f26193a.a() + "-" + this.f26194b;
    }
}
