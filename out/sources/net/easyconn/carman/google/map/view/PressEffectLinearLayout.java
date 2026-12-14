package net.easyconn.carman.google.map.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public class PressEffectLinearLayout extends LinearLayout {
    public PressEffectLinearLayout(Context context) {
        super(context);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        float f7;
        if (motionEvent.getAction() != 0) {
            f7 = (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) ? 1.0f : 0.7f;
            return super.onTouchEvent(motionEvent);
        }
        setAlpha(f7);
        return super.onTouchEvent(motionEvent);
    }

    public PressEffectLinearLayout(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public PressEffectLinearLayout(Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
    }

    public PressEffectLinearLayout(Context context, @Nullable AttributeSet attributeSet, int i7, int i8) {
        super(context, attributeSet, i7, i8);
    }
}
