package com.google.android.libraries.navigation.internal.mu;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.TypedValue;
import androidx.annotation.AttrRes;
import androidx.annotation.ColorInt;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.content.ContextCompat;

/* JADX INFO: loaded from: classes4.dex */
final class u extends x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @AttrRes
    private final int f29096a;

    public u(@AttrRes int i7) {
        super(new Object[]{Integer.valueOf(i7)}, null);
        this.f29096a = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.mu.x
    @ColorInt
    public final int b(Context context) {
        int i7 = this.f29096a;
        TypedValue typedValueB = com.google.android.libraries.navigation.internal.mq.b.b(i7, context);
        if (typedValueB.type == 1) {
            return typedValueB.data;
        }
        if (com.google.android.libraries.navigation.internal.mq.b.a(typedValueB)) {
            return typedValueB.data;
        }
        if (typedValueB.type == 3) {
            return ContextCompat.getColor(context, typedValueB.resourceId);
        }
        throw new IllegalArgumentException(String.format("%s holds an unexpected type: %s (TypedValue.type = %d)", com.google.android.libraries.navigation.internal.mq.g.a(i7, context), typedValueB.coerceToString(), Integer.valueOf(typedValueB.type)));
    }

    @Override // com.google.android.libraries.navigation.internal.mu.x
    public final ColorStateList c(Context context) {
        int i7 = this.f29096a;
        TypedValue typedValueB = com.google.android.libraries.navigation.internal.mq.b.b(i7, context);
        int i8 = typedValueB.type;
        if (i8 == 3) {
            return AppCompatResources.getColorStateList(context, typedValueB.resourceId);
        }
        if (i8 == 1) {
            return ColorStateList.valueOf(typedValueB.data);
        }
        if (com.google.android.libraries.navigation.internal.mq.b.a(typedValueB)) {
            return ColorStateList.valueOf(typedValueB.data);
        }
        throw new IllegalArgumentException(String.format("%s holds an unexpected type: %s (TypedValue.type = %d)", com.google.android.libraries.navigation.internal.mq.g.a(i7, context), typedValueB.coerceToString(), Integer.valueOf(typedValueB.type)));
    }
}
