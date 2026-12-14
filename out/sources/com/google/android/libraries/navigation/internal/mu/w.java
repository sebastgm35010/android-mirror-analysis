package com.google.android.libraries.navigation.internal.mu;

import android.content.Context;
import android.content.res.ColorStateList;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.content.ContextCompat;

/* JADX INFO: loaded from: classes4.dex */
class w extends x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j f29102a;

    public w(j jVar) {
        super(new Object[]{jVar});
        this.f29102a = jVar;
    }

    @Override // com.google.android.libraries.navigation.internal.mu.x
    public final int b(Context context) {
        return ContextCompat.getColor(context, this.f29102a.f29080g);
    }

    @Override // com.google.android.libraries.navigation.internal.mu.x
    public final ColorStateList c(Context context) {
        return AppCompatResources.getColorStateList(context, this.f29102a.f29080g);
    }
}
