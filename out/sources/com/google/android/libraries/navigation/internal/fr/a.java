package com.google.android.libraries.navigation.internal.fr;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f24441a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f24442b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f24443c;

    public a(int i7, int i8, long j7) {
        this.f24442b = i7;
        this.f24443c = i8;
        this.f24441a = j7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f24443c == aVar.f24443c && this.f24441a == aVar.f24441a && this.f24442b == aVar.f24442b;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f24443c), Long.valueOf(this.f24441a), Integer.valueOf(this.f24442b));
    }
}
