package com.google.android.libraries.navigation.internal.aaf;

import com.mapbox.search.result.SearchAddress;

/* JADX INFO: loaded from: classes4.dex */
public final class gm {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f6810a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f6811b;

    public gm(String str) {
        this.f6810a = str == null ? "" : str;
        this.f6811b = "";
    }

    public final String a() {
        return this.f6810a + SearchAddress.SEPARATOR + this.f6811b;
    }
}
