package com.google.android.libraries.navigation.internal.hp;

import android.content.Context;
import com.google.android.libraries.navigation.internal.ya.br;
import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
final class g implements br {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f26037a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f26038b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f26039c;

    public g(Context context, boolean z6, String str) {
        this.f26037a = context;
        this.f26038b = z6;
        this.f26039c = str;
    }

    @Override // com.google.android.libraries.navigation.internal.ya.br
    public final /* bridge */ /* synthetic */ Object a() {
        File fileA = i.a(this.f26037a, this.f26038b, this.f26039c);
        try {
            if (!fileA.exists() && !fileA.mkdirs()) {
                fileA.getPath();
            }
        } catch (SecurityException unused) {
            ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 617)).s("Unable to create directory: %s", fileA.getPath());
        }
        return fileA;
    }
}
