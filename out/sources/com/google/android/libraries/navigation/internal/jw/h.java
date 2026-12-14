package com.google.android.libraries.navigation.internal.jw;

/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Integer f27136a = null;

    public final synchronized Integer a() {
        return this.f27136a;
    }

    public final synchronized void b(Integer num) {
        if (this.f27136a != null) {
            this.f27136a = num;
        }
    }
}
