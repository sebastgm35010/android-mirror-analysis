package com.google.android.libraries.navigation.internal.sr;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public abstract class p {
    public static o a() {
        a aVar = new a();
        aVar.c("");
        aVar.k("");
        aVar.d("");
        aVar.h("");
        aVar.f("");
        aVar.g("");
        aVar.j("");
        aVar.i("");
        aVar.f36058a = "";
        aVar.e("");
        aVar.b("");
        aVar.l("");
        return aVar;
    }

    public final boolean equals(@Nullable Object obj) {
        return (obj instanceof p) && toString().equals(obj.toString());
    }

    public final int hashCode() {
        return toString().hashCode();
    }

    public abstract String toString();
}
