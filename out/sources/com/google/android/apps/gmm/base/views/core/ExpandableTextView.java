package com.google.android.apps.gmm.base.views.core;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import com.google.android.libraries.navigation.internal.f.j;

/* JADX INFO: loaded from: classes3.dex */
public final class ExpandableTextView extends AppCompatTextView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f2305a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f2306b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2307c;

    public ExpandableTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, j.f24317i);
        this.f2307c = typedArrayObtainStyledAttributes.getInt(j.f24318j, 0);
        typedArrayObtainStyledAttributes.recycle();
        setOnClickListener(new a(this));
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i7, int i8, int i9) {
        super.onTextChanged(charSequence, i7, i8, i9);
        setMaxLines(this.f2306b ? Integer.MAX_VALUE : this.f2307c);
    }

    public final void setExpanded$ar$ds(boolean z6) {
        if (this.f2305a || z6 == this.f2306b) {
            return;
        }
        this.f2306b = z6;
        setMaxLines(z6 ? Integer.MAX_VALUE : this.f2307c);
    }
}
