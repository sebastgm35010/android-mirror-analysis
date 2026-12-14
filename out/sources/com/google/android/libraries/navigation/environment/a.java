package com.google.android.libraries.navigation.environment;

import android.content.Context;
import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements com.google.android.libraries.navigation.internal.nn.b {
    @Override // com.google.android.libraries.navigation.internal.nn.b
    public final void a(Context context) {
        for (int i7 = 0; i7 < 2; i7++) {
            try {
                File file = new File(context.getFilesDir(), "SavedClientParameters.data.cs");
                if (file.exists()) {
                    file.delete();
                    return;
                }
                return;
            } catch (RuntimeException unused) {
            }
        }
    }
}
