package com.google.android.libraries.navigation.internal.afb;

import java.util.Comparator;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class gj {
    @Deprecated
    public static int a(gk gkVar, Long l6, Long l7) {
        return gkVar.a(l6.longValue(), l7.longValue());
    }

    public static Comparator d(gk gkVar, Comparator comparator) {
        if (comparator instanceof gk) {
            return gkVar.d((gk) comparator);
        }
        throw new NoSuchMethodError();
    }
}
