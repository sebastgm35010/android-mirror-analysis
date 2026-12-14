package com.google.android.libraries.navigation.environment;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public final class w implements com.google.android.libraries.navigation.internal.nn.b {
    @Override // com.google.android.libraries.navigation.internal.nn.b
    public final void a(Context context) {
        for (int i7 = 0; i7 < 2; i7++) {
            try {
                ArrayList arrayList = new ArrayList(3);
                try {
                    for (File file : context.getExternalFilesDirs(null)) {
                        if (file != null) {
                            arrayList.add(new File(new File(com.google.android.libraries.navigation.internal.hp.f.b(file), "cache"), "diskcache"));
                        }
                    }
                } catch (RuntimeException unused) {
                }
                arrayList.add(new File(context.getCacheDir(), "diskcache"));
                for (File file2 : (File[]) arrayList.toArray(new File[0])) {
                    com.google.android.libraries.navigation.internal.hp.f.d(file2);
                }
                return;
            } catch (RuntimeException unused2) {
            }
        }
    }
}
