package com.google.android.apps.gmm.base.views.textview;

import android.content.Context;
import android.text.Layout;
import android.util.AttributeSet;
import androidx.annotation.AttrRes;
import androidx.appcompat.widget.AppCompatTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class ShortVersionEllipsizingTextView extends AppCompatTextView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CharSequence f2362a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CharSequence f2363b;

    public ShortVersionEllipsizingTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    protected final void onMeasure(int i7, int i8) {
        Layout layout;
        int lineCount;
        CharSequence charSequence = this.f2363b;
        if (charSequence != null) {
            super.setText(charSequence);
        }
        super.onMeasure(i7, i8);
        if (length() != 0 && (layout = getLayout()) != null && (lineCount = layout.getLineCount()) > 0 && layout.getEllipsisCount(lineCount - 1) > 0) {
            super.setText(this.f2362a);
            super.onMeasure(i7, i8);
        }
    }

    public final void setOriginalText(CharSequence charSequence) {
        this.f2363b = charSequence;
        super.setText(charSequence);
    }

    public ShortVersionEllipsizingTextView(Context context, AttributeSet attributeSet, @AttrRes int i7) {
        super(context, attributeSet, i7);
    }
}
