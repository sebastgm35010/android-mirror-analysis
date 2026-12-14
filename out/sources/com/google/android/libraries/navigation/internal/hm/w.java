package com.google.android.libraries.navigation.internal.hm;

import com.google.android.libraries.navigation.internal.ya.ar;

/* JADX INFO: loaded from: classes4.dex */
public abstract class w {
    public abstract x a();

    public abstract void b(boolean z6);

    public final x c() {
        x xVarA = a();
        e eVar = (e) xVarA;
        Integer num = eVar.f25977a;
        ar.b(num == null || num.intValue() > 0, "width <= 0");
        Integer num2 = eVar.f25978b;
        ar.b(num2 == null || num2.intValue() > 0, "height <= 0");
        return xVarA;
    }
}
