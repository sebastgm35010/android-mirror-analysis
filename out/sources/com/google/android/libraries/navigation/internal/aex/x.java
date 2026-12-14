package com.google.android.libraries.navigation.internal.aex;

import java.util.Comparator;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class x {
    @Deprecated
    public static int a(y yVar, Byte b7, Byte b8) {
        return yVar.a(b7.byteValue(), b8.byteValue());
    }

    public static Comparator d(y yVar, Comparator comparator) {
        if (comparator instanceof y) {
            return yVar.d((y) comparator);
        }
        throw new NoSuchMethodError();
    }
}
