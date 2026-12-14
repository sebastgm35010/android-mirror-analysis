package com.google.android.libraries.navigation.internal.ye;

/* JADX INFO: loaded from: classes4.dex */
public final class am extends t {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final StackTraceElement f40261b;

    public am(StackTraceElement stackTraceElement) {
        this.f40261b = stackTraceElement;
    }

    @Override // com.google.android.libraries.navigation.internal.ye.t
    public final int a() {
        return Math.max(this.f40261b.getLineNumber(), 0);
    }

    @Override // com.google.android.libraries.navigation.internal.ye.t
    public final String b() {
        return this.f40261b.getClassName();
    }

    @Override // com.google.android.libraries.navigation.internal.ye.t
    public final String c() {
        return this.f40261b.getFileName();
    }

    @Override // com.google.android.libraries.navigation.internal.ye.t
    public final String d() {
        return this.f40261b.getMethodName();
    }

    public final boolean equals(Object obj) {
        return (obj instanceof am) && this.f40261b.equals(((am) obj).f40261b);
    }

    public final int hashCode() {
        return this.f40261b.hashCode();
    }
}
