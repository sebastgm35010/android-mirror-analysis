package com.google.android.libraries.navigation.internal.aai;

import android.content.Context;
import com.google.android.libraries.navigation.internal.aad.p;
import com.google.android.libraries.navigation.internal.nn.b;
import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f7105a = "a";

    private static final void b(String str, String str2) {
        String str3 = f7105a;
        p.f(str3, 4);
        if (new File(str, str2).delete()) {
            p.f(str3, 4);
        } else {
            p.f(str3, 4);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.nn.b
    public final void a(Context context) {
        String absolutePath = context.getFilesDir().getAbsolutePath();
        b(absolutePath, "SavedClientParameters.data.cs");
        b(absolutePath, "DATA_ServerControlledParametersManager.data.v1.".concat(String.valueOf(context.getPackageName())));
    }
}
