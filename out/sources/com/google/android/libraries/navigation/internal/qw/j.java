package com.google.android.libraries.navigation.internal.qw;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f33922b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f33921a = new HashMap();

    public final synchronized long a() {
        long j7;
        j7 = this.f33922b + 1;
        this.f33922b = j7;
        return j7;
    }
}
