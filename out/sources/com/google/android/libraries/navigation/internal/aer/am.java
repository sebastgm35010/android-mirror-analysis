package com.google.android.libraries.navigation.internal.aer;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class am {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List f18337b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f18338c = c.f18396a;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object[][] f18336a = (Object[][]) Array.newInstance((Class<?>) Object.class, 0, 2);

    public final ao a() {
        return new ao(this.f18337b, this.f18338c, this.f18336a);
    }

    public final void b(List list) {
        com.google.android.libraries.navigation.internal.ya.ar.b(!list.isEmpty(), "addrs is empty");
        this.f18337b = Collections.unmodifiableList(new ArrayList(list));
    }
}
