package com.google.android.libraries.navigation.internal.zb;

import com.google.android.libraries.navigation.internal.yc.lk;
import java.util.Comparator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class k extends lk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Comparator f42244a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Map f42245b;

    public k(Comparator comparator, Map map) {
        this.f42244a = comparator;
        this.f42245b = map;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.lk, java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Object obj3 = this.f42245b.get(obj);
        Objects.requireNonNull(obj3);
        Object obj4 = this.f42245b.get(obj2);
        Objects.requireNonNull(obj4);
        return this.f42244a.compare(obj3, obj4);
    }
}
