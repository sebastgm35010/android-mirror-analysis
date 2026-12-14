package net.easyconn.carman.google.map.base;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import net.easyconn.carman.google.map.R;

/* JADX INFO: loaded from: classes7.dex */
public class CustomDrawableTextView extends AppCompatTextView {
    private int mDrawableDimen;

    public CustomDrawableTextView(Context context) {
        super(context);
        this.mDrawableDimen = -1;
    }

    private void init(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.CustomDrawableTextView);
            this.mDrawableDimen = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.CustomDrawableTextView_drawableDimen, -1);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    private void updateDrawableSize() {
        if (this.mDrawableDimen <= 0) {
            return;
        }
        Drawable[] compoundDrawables = getCompoundDrawables();
        for (Drawable drawable : compoundDrawables) {
            if (drawable != null) {
                int i7 = this.mDrawableDimen;
                drawable.setBounds(0, 0, i7, i7);
            }
        }
        setCompoundDrawables(compoundDrawables[0], compoundDrawables[1], compoundDrawables[2], compoundDrawables[3]);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onLayout(boolean z6, int i7, int i8, int i9, int i10) {
        updateDrawableSize();
        super.onLayout(z6, i7, i8, i9, i10);
    }

    public CustomDrawableTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mDrawableDimen = -1;
        init(context, attributeSet);
    }

    public CustomDrawableTextView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.mDrawableDimen = -1;
        init(context, attributeSet);
    }
}
