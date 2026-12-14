package com.google.android.libraries.geo.navcore.turncard.views;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.LinearLayout;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends LinearLayout.LayoutParams {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5414a;

    public a(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5414a = Integer.MAX_VALUE;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.google.android.libraries.navigation.internal.tc.a.f36375a);
        this.f5414a = typedArrayObtainStyledAttributes.getInt(com.google.android.libraries.navigation.internal.tc.a.f36376b, Integer.MAX_VALUE);
        typedArrayObtainStyledAttributes.recycle();
    }
}
