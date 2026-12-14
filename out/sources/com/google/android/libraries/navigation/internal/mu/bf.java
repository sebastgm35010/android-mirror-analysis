package com.google.android.libraries.navigation.internal.mu;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import androidx.annotation.FontRes;
import androidx.core.content.res.ResourcesCompat;

/* JADX INFO: loaded from: classes4.dex */
public final class bf extends j implements bh {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Typeface f29071h;

    public bf(@FontRes int i7, Typeface typeface) {
        super(i7);
        this.f29071h = typeface;
    }

    @Override // com.google.android.libraries.navigation.internal.mu.bh
    public final Typeface a(Context context) {
        try {
            Typeface font = ResourcesCompat.getFont(context, this.f29080g);
            return font != null ? font : this.f29071h;
        } catch (Resources.NotFoundException unused) {
            return this.f29071h;
        }
    }
}
