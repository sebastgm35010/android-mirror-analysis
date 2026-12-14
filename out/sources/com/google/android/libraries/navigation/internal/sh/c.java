package com.google.android.libraries.navigation.internal.sh;

import com.google.android.libraries.navigation.internal.yc.lk;
import com.google.android.libraries.navigation.internal.yc.lz;

/* JADX INFO: loaded from: classes4.dex */
final class c extends lk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ d f35453a;

    public c(d dVar) {
        this.f35453a = dVar;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.lk, java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final synchronized int compare(String str, String str2) {
        return lz.f40168a.compare(Integer.valueOf(this.f35453a.f35454a.b(str)), Integer.valueOf(this.f35453a.f35454a.b(str2)));
    }
}
