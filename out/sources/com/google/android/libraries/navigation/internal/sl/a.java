package com.google.android.libraries.navigation.internal.sl;

import com.google.android.libraries.navigation.internal.yu.bt;
import com.google.android.libraries.navigation.internal.yu.bu;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final bt f35666a = (bt) bu.f41105a.q();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f35667b = new ArrayList();

    public final void a() {
        bt btVar = this.f35666a;
        if (btVar.f15116a.G()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        btVar.f15117b = btVar.u();
        this.f35667b.clear();
    }
}
