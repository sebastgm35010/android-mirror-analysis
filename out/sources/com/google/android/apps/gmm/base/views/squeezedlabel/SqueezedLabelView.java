package com.google.android.apps.gmm.base.views.squeezedlabel;

import android.content.Context;
import android.text.Layout;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import androidx.annotation.StyleRes;
import androidx.appcompat.widget.AppCompatTextView;
import com.google.android.libraries.navigation.internal.ah.c;
import com.google.android.libraries.navigation.internal.mk.ch;
import com.google.android.libraries.navigation.internal.mk.dd;
import com.google.android.libraries.navigation.internal.mp.w;
import com.google.android.libraries.navigation.internal.mu.ap;

/* JADX INFO: loaded from: classes3.dex */
public final class SqueezedLabelView extends AppCompatTextView {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f2351b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f2352a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f2353c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f2354d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f2355e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f2356f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f2357g;

    public SqueezedLabelView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2355e = -1;
        this.f2353c = 0.7f;
        float fApplyDimension = TypedValue.applyDimension(1, 16.0f, getResources().getDisplayMetrics());
        this.f2354d = fApplyDimension;
        this.f2352a = 1.0f;
        setTextSize(0, fApplyDimension);
    }

    public static w a(dd ddVar) {
        return ch.d(c.DESIRED_TEXT_SIZE, ddVar);
    }

    public static w b(ap apVar) {
        return ch.e(c.DESIRED_TEXT_SIZE, apVar);
    }

    public static w c(ap apVar) {
        return ch.e(c.MIN_TEXT_SIZE, apVar);
    }

    private final void e() {
        this.f2356f = -1.0f;
        this.f2357g = -1;
    }

    public final void d(int i7) {
        this.f2357g = i7;
        float textSize = getTextSize();
        float f7 = this.f2354d;
        if (textSize != f7) {
            super.setTextSize(0, f7);
        }
        if (getTextScaleX() != 1.0f) {
            super.setTextScaleX(1.0f);
        }
        CharSequence text = getText();
        if (getTransformationMethod() != null) {
            text = getTransformationMethod().getTransformation(text, this);
        }
        float desiredWidth = Layout.getDesiredWidth(text, getPaint());
        this.f2356f = desiredWidth;
        float f8 = i7;
        if (desiredWidth > f8) {
            super.setTextScaleX(Math.max(this.f2353c, (f8 / desiredWidth) - 0.01f));
            float desiredWidth2 = Layout.getDesiredWidth(text, getPaint());
            while (desiredWidth2 > f8) {
                float fMax = (int) Math.max(this.f2352a, (f8 / desiredWidth2) * getTextSize());
                super.setTextSize(0, fMax);
                if (fMax == this.f2352a) {
                    return;
                } else {
                    desiredWidth2 = Layout.getDesiredWidth(text, getPaint());
                }
            }
        }
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onMeasure(int i7, int i8) {
        int mode = View.MeasureSpec.getMode(i7);
        int size = View.MeasureSpec.getSize(i7);
        int i9 = this.f2355e;
        if (i9 > 0 && mode != 0 && size > i9) {
            i7 = View.MeasureSpec.makeMeasureSpec(i9, mode);
            size = i9;
        }
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        if (mode == 0) {
            d(Integer.MAX_VALUE);
        } else if (this.f2356f < 0.0f || this.f2357g != paddingLeft) {
            d(paddingLeft);
        }
        super.onMeasure(i7, i8);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    protected final void onTextChanged(CharSequence charSequence, int i7, int i8, int i9) {
        e();
        requestLayout();
        invalidate();
    }

    public final void setDesiredTextSize(float f7) {
        float fMax = Math.max(1.0f, f7);
        if (fMax != this.f2354d) {
            this.f2354d = fMax;
            e();
            requestLayout();
            invalidate();
        }
    }

    @Override // android.widget.TextView
    public final void setMaxWidth(int i7) {
        if (i7 != this.f2355e) {
            this.f2355e = i7;
            e();
        }
    }

    public final void setMinScaleX(float f7) {
        float fMax = Math.max(0.0f, Math.min(1.0f, f7));
        if (fMax != this.f2353c) {
            this.f2353c = fMax;
            e();
            requestLayout();
            invalidate();
        }
    }

    public final void setMinTextSize(float f7) {
        float fMax = Math.max(1.0f, f7);
        if (fMax != this.f2352a) {
            this.f2352a = fMax;
            e();
            requestLayout();
            invalidate();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void setPadding(int i7, int i8, int i9, int i10) {
        super.setPadding(i7, i8, i9, i10);
        e();
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public final void setTextAppearance(Context context, @StyleRes int i7) {
        super.setTextAppearance(context, i7);
        setDesiredTextSize(getTextSize());
    }

    @Override // android.widget.TextView
    public final void setTextScaleX(float f7) {
        super.setTextScaleX(f7);
        e();
    }

    @Override // android.widget.TextView
    public final void setTextSize(float f7) {
        super.setTextSize(f7);
        e();
    }
}
