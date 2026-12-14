package com.google.android.libraries.navigation.internal.fo;

import android.content.Context;
import com.google.android.libraries.navigation.internal.yu.v;

/* JADX INFO: loaded from: classes4.dex */
public enum c {
    UNSUCCESSFUL_STARTUP,
    JAVA,
    JAVA_FOREGROUND,
    JAVA_BACKGROUND,
    NATIVE,
    ANR;

    static {
        new h();
        new com.google.android.libraries.navigation.internal.fp.h("java-crashloop", v.f41423c);
        int i7 = v.f41425e;
        int i8 = b.f24413d;
        new com.google.android.libraries.navigation.internal.fp.h("java-fg-crashloop", i7);
        new com.google.android.libraries.navigation.internal.fp.h("java-bg-crashloop", v.f41426f);
        new e() { // from class: com.google.android.libraries.navigation.internal.fo.a
            {
                new com.google.android.libraries.navigation.internal.fp.h("anr-crashloop", v.f41427g);
                int i9 = b.f24413d;
            }

            @Override // com.google.android.libraries.navigation.internal.fo.e
            public final void a(Context context) {
            }
        };
    }
}
