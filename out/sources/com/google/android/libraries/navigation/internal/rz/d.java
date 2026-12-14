package com.google.android.libraries.navigation.internal.rz;

import com.google.android.libraries.navigation.internal.acv.al;
import java.io.Serializable;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public abstract class d implements Serializable {
    public static d d(al alVar) {
        a aVar = new a();
        List listEmptyList = Collections.emptyList();
        if (listEmptyList == null) {
            throw new NullPointerException("Null fakeImplicitDestinations");
        }
        aVar.f34851b = listEmptyList;
        aVar.f34852c = (byte) 1;
        if (alVar == null) {
            throw new NullPointerException("Null travelMode");
        }
        aVar.f34850a = alVar;
        return new b(alVar, listEmptyList);
    }

    public abstract al a();

    public abstract List b();

    public abstract void c();
}
