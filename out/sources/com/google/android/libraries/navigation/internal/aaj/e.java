package com.google.android.libraries.navigation.internal.aaj;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.mapbox.search.result.SearchAddress;

/* JADX INFO: loaded from: classes4.dex */
final class e implements com.google.android.libraries.navigation.internal.b.y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ i f7124a;

    public e(i iVar) {
        this.f7124a = iVar;
    }

    @Override // com.google.android.libraries.navigation.internal.b.y
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        String strReplace = ((String) obj).replace("[", "").replace("]", "").replace("\"", "").replace(",", SearchAddress.SEPARATOR);
        i iVar = this.f7124a;
        iVar.f7139l = ("©" + iVar.f7131d.get(1) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + strReplace).trim();
        this.f7124a.c();
    }
}
