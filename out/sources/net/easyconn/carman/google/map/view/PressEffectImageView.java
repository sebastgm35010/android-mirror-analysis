package net.easyconn.carman.google.map.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;

/* JADX INFO: loaded from: classes7.dex */
public class PressEffectImageView extends AppCompatImageView {
    public PressEffectImageView(Context context) {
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

    public PressEffectImageView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public PressEffectImageView(Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
    }
}
