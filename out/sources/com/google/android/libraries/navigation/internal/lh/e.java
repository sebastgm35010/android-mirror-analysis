package com.google.android.libraries.navigation.internal.lh;

import android.content.Context;
import com.google.android.libraries.navigation.internal.kz.az;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes4.dex */
final class e implements k {
    @Override // com.google.android.libraries.navigation.internal.lh.k
    public final int a(Context context) {
        Boolean bool = n.f28308a;
        int i7 = 0;
        try {
            Class<?> clsLoadClass = context.getApplicationContext().getClassLoader().loadClass("com.google.android.gms.dynamite.descriptors.com.google.android.gms.googlecertificates.ModuleDescriptor");
            Field declaredField = clsLoadClass.getDeclaredField("MODULE_ID");
            Field declaredField2 = clsLoadClass.getDeclaredField("MODULE_VERSION");
            if (az.a(declaredField.get(null), "com.google.android.gms.googlecertificates")) {
                i7 = declaredField2.getInt(null);
            } else {
                declaredField.get(null);
            }
        } catch (ClassNotFoundException unused) {
        } catch (Exception e7) {
            e7.getMessage();
        }
        return i7;
    }

    @Override // com.google.android.libraries.navigation.internal.lh.k
    public final int b(Context context, boolean z6) throws j {
        return n.c(context, z6);
    }
}
