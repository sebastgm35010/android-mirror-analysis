package com.google.android.libraries.navigation.internal.yg;

/* JADX INFO: loaded from: classes4.dex */
public enum i implements h {
    DEFAULT,
    NO_OP,
    SIMPLE_CLASSNAME;

    @Override // com.google.android.libraries.navigation.internal.yg.h
    public final /* synthetic */ boolean a(com.google.android.libraries.navigation.internal.ye.t tVar, StringBuilder sb) {
        int iOrdinal = ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                return false;
            }
            if (iOrdinal != 2) {
                throw null;
            }
            throw null;
        }
        if (tVar == com.google.android.libraries.navigation.internal.ye.t.f40299a) {
            return false;
        }
        sb.append(tVar.b());
        sb.append('.');
        sb.append(tVar.d());
        sb.append(':');
        sb.append(tVar.a());
        return true;
    }
}
