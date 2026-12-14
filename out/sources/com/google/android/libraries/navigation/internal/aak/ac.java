package com.google.android.libraries.navigation.internal.aak;

import androidx.annotation.NonNull;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.lr;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public final class ac {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final com.google.android.libraries.navigation.internal.pb.a f7252a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    private final ab f7253b;

    public ac(@NonNull com.google.android.libraries.navigation.internal.pb.a aVar) {
        ab abVar = ab.f7251a;
        com.google.android.libraries.navigation.internal.aad.s.k(aVar, "phoenixIndoorBuilding");
        com.google.android.libraries.navigation.internal.pb.a aVar2 = aVar.f31038f;
        this.f7252a = aVar2 != null ? aVar2 : aVar;
        this.f7253b = abVar;
    }

    public final int a() {
        return this.f7252a.f31036d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NonNull
    public final er b() {
        er erVar = this.f7252a.f31034b;
        lr lrVar = (lr) erVar;
        ArrayList arrayList = new ArrayList(lrVar.f40144c);
        int i7 = lrVar.f40144c;
        for (int i8 = 0; i8 < i7; i8++) {
            arrayList.add(new ad((com.google.android.libraries.navigation.internal.pb.c) erVar.get(i8)));
        }
        return er.o(arrayList);
    }

    @NonNull
    public final Object c() {
        return this.f7252a.f31033a;
    }

    public final boolean d() {
        return this.f7252a.f31035c;
    }
}
