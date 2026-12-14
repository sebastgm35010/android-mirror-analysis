package androidx.transition;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes.dex */
public class SidePropagation extends VisibilityPropagation {
    private float mPropagationSpeed = 3.0f;
    private int mSide = 80;

    /* JADX WARN: Code duplicated, block: B:6:0x0010  */
    /* JADX WARN: Code duplicated, block: B:7:0x0012  */
    private int distance(View view, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14) {
        int i15 = this.mSide;
        if (i15 == 8388611) {
            if (ViewCompat.getLayoutDirection(view) == 1) {
                i15 = 5;
            } else {
                i15 = 3;
            }
        } else if (i15 == 8388613) {
            if (ViewCompat.getLayoutDirection(view) == 1) {
                i15 = 3;
            } else {
                i15 = 5;
            }
        }
        if (i15 == 3) {
            return Math.abs(i10 - i8) + (i13 - i7);
        }
        if (i15 == 5) {
            return Math.abs(i10 - i8) + (i7 - i11);
        }
        if (i15 == 48) {
            return Math.abs(i9 - i7) + (i14 - i8);
        }
        if (i15 != 80) {
            return 0;
        }
        return Math.abs(i9 - i7) + (i8 - i12);
    }

    private int getMaxDistance(ViewGroup viewGroup) {
        int i7 = this.mSide;
        return (i7 == 3 || i7 == 5 || i7 == 8388611 || i7 == 8388613) ? viewGroup.getWidth() : viewGroup.getHeight();
    }

    @Override // androidx.transition.TransitionPropagation
    public long getStartDelay(ViewGroup viewGroup, Transition transition, TransitionValues transitionValues, TransitionValues transitionValues2) {
        int i7;
        int iCenterX;
        int iCenterY;
        TransitionValues transitionValues3 = transitionValues;
        if (transitionValues3 == null && transitionValues2 == null) {
            return 0L;
        }
        Rect epicenter = transition.getEpicenter();
        if (transitionValues2 == null || getViewVisibility(transitionValues3) == 0) {
            i7 = -1;
        } else {
            transitionValues3 = transitionValues2;
            i7 = 1;
        }
        int viewX = getViewX(transitionValues3);
        int viewY = getViewY(transitionValues3);
        int[] iArr = new int[2];
        viewGroup.getLocationOnScreen(iArr);
        int iRound = iArr[0] + Math.round(viewGroup.getTranslationX());
        int iRound2 = iArr[1] + Math.round(viewGroup.getTranslationY());
        int width = iRound + viewGroup.getWidth();
        int height = iRound2 + viewGroup.getHeight();
        if (epicenter != null) {
            iCenterX = epicenter.centerX();
            iCenterY = epicenter.centerY();
        } else {
            iCenterX = (iRound + width) / 2;
            iCenterY = (iRound2 + height) / 2;
        }
        float fDistance = distance(viewGroup, viewX, viewY, iCenterX, iCenterY, iRound, iRound2, width, height) / getMaxDistance(viewGroup);
        long duration = transition.getDuration();
        if (duration < 0) {
            duration = 300;
        }
        return Math.round(((duration * ((long) i7)) / this.mPropagationSpeed) * fDistance);
    }

    public void setPropagationSpeed(float f7) {
        if (f7 == 0.0f) {
            throw new IllegalArgumentException("propagationSpeed may not be 0");
        }
        this.mPropagationSpeed = f7;
    }

    public void setSide(int i7) {
        this.mSide = i7;
    }
}
