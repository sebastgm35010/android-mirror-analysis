package com.google.android.libraries.navigation.internal.aak;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
final class g extends ContextWrapper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final com.google.android.libraries.navigation.internal.aaf.be f7531a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    private final ClassLoader f7532b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(@NonNull com.google.android.libraries.navigation.internal.aaf.be beVar) {
        super(beVar.f6308a);
        ClassLoader classLoader = g.class.getClassLoader();
        com.google.android.libraries.navigation.internal.aad.s.k(beVar, "contextManager");
        this.f7531a = beVar;
        com.google.android.libraries.navigation.internal.aad.s.k(classLoader, "classLoader");
        this.f7532b = classLoader;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Context getApplicationContext() {
        return this;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final ClassLoader getClassLoader() {
        return this.f7532b;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Resources getResources() {
        return this.f7531a.j();
    }
}
