package com.google.android.libraries.navigation.internal.iw;

import android.content.Context;
import android.content.ContextWrapper;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.libraries.navigation.internal.ya.an;
import com.google.android.libraries.navigation.internal.ya.ar;

/* JADX INFO: loaded from: classes4.dex */
public final class a {
    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated
    public static an a(Class cls, Context context) {
        ar.q(context);
        if (context instanceof c) {
            return an.h(((c) context).a());
        }
        return (!(context instanceof ContextWrapper) || (context instanceof AppCompatActivity)) ? com.google.android.libraries.navigation.internal.ya.a.f39427a : a(cls, ((ContextWrapper) context).getBaseContext());
    }
}
