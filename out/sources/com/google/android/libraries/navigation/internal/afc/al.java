package com.google.android.libraries.navigation.internal.afc;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class al {
    @Deprecated
    public static Float a(am amVar, Object obj) {
        float fO = amVar.o(obj);
        if (fO != 0.0f || amVar.containsKey(obj)) {
            return Float.valueOf(fO);
        }
        return null;
    }

    @Deprecated
    public static Float b(am amVar, Object obj, Float f7) {
        boolean zContainsKey = amVar.containsKey(obj);
        float fA = amVar.a(obj, f7.floatValue());
        if (zContainsKey) {
            return Float.valueOf(fA);
        }
        return null;
    }

    @Deprecated
    public static Float c(am amVar, Object obj) {
        if (amVar.containsKey(obj)) {
            return Float.valueOf(amVar.b(obj));
        }
        return null;
    }
}
