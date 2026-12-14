package net.easyconn.carman.mirror;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.ViewAnimator;
import androidx.annotation.AnimRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.SpUtil;

/* JADX INFO: loaded from: classes7.dex */
public class SplitScreenViewAnimator extends FrameLayout {
    private static final String KEY_WHICH_CHILD = "KEY_WHICH_CHILD";
    private static final String TAG = "SplitScreenViewAnimator";

    @Nullable
    private a mActionListener;
    boolean mAnimateFirstTime;
    boolean mFirstTime;
    Animation mInAnimation;
    Animation mOutAnimation;
    int mWhichChild;

    public interface a {
    }

    public SplitScreenViewAnimator(Context context) {
        this(context, null);
    }

    private void callbackStatus() {
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i7, ViewGroup.LayoutParams layoutParams) {
        int i8;
        super.addView(view, i7, layoutParams);
        if (indexOfChild(view) == this.mWhichChild) {
            view.setVisibility(0);
        } else {
            view.setVisibility(8);
        }
        L.d(TAG, "addView() index: " + i7 + " mWhichChild: " + this.mWhichChild);
        if (i7 < 0 || (i8 = this.mWhichChild) < i7) {
            return;
        }
        setDisplayedChild(i8 + 1);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return ViewAnimator.class.getName();
    }

    public boolean getAnimateFirstView() {
        return this.mAnimateFirstTime;
    }

    @Override // android.view.View
    public int getBaseline() {
        return getCurrentView() != null ? getCurrentView().getBaseline() : super.getBaseline();
    }

    public View getCurrentView() {
        return getChildAt(this.mWhichChild);
    }

    public int getDisplayedChild() {
        return this.mWhichChild;
    }

    public Animation getInAnimation() {
        return this.mInAnimation;
    }

    public Animation getOutAnimation() {
        return this.mOutAnimation;
    }

    @Override // android.view.ViewGroup
    public void removeAllViews() {
        super.removeAllViews();
        this.mWhichChild = 0;
        this.mFirstTime = true;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        int iIndexOfChild = indexOfChild(view);
        if (iIndexOfChild >= 0) {
            removeViewAt(iIndexOfChild);
        }
    }

    @Override // android.view.ViewGroup
    public void removeViewAt(int i7) {
        super.removeViewAt(i7);
        int childCount = getChildCount();
        if (childCount == 0) {
            this.mWhichChild = 0;
            this.mFirstTime = true;
            return;
        }
        int i8 = this.mWhichChild;
        if (i8 >= childCount) {
            setDisplayedChild(childCount - 1);
        } else if (i8 == i7) {
            setDisplayedChild(i8);
        }
    }

    @Override // android.view.ViewGroup
    public void removeViewInLayout(View view) {
        removeView(view);
    }

    @Override // android.view.ViewGroup
    public void removeViews(int i7, int i8) {
        super.removeViews(i7, i8);
        if (getChildCount() == 0) {
            this.mWhichChild = 0;
            this.mFirstTime = true;
            return;
        }
        int i9 = this.mWhichChild;
        if (i9 < i7 || i9 >= i7 + i8) {
            return;
        }
        setDisplayedChild(i9);
    }

    @Override // android.view.ViewGroup
    public void removeViewsInLayout(int i7, int i8) {
        removeViews(i7, i8);
    }

    public void setActionListener(@Nullable a aVar) {
        callbackStatus();
    }

    public void setAnimateFirstView(boolean z6) {
        this.mAnimateFirstTime = z6;
    }

    public void setDisplayedChild(int i7) {
        if (this.mWhichChild != i7) {
            SpUtil.put(getContext(), KEY_WHICH_CHILD, Integer.valueOf(i7));
        }
        this.mWhichChild = i7;
        if (i7 >= getChildCount()) {
            this.mWhichChild = 0;
        } else if (i7 < 0) {
            this.mWhichChild = getChildCount() - 1;
        }
        boolean z6 = getFocusedChild() != null;
        showOnly(this.mWhichChild);
        if (z6) {
            requestFocus(2);
        }
    }

    public void setInAnimation(Animation animation) {
        this.mInAnimation = animation;
    }

    public void setOutAnimation(Animation animation) {
        this.mOutAnimation = animation;
    }

    public void showNext() {
        setDisplayedChild(this.mWhichChild + 1);
    }

    void showOnly(int i7, boolean z6) {
        Animation animation;
        int childCount = getChildCount();
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            if (i8 == i7) {
                if (z6 && (animation = this.mInAnimation) != null) {
                    childAt.startAnimation(animation);
                }
                childAt.setVisibility(0);
                this.mFirstTime = false;
            } else {
                if (z6 && this.mOutAnimation != null && childAt.getVisibility() == 0) {
                    childAt.startAnimation(this.mOutAnimation);
                } else if (childAt.getAnimation() == this.mInAnimation) {
                    childAt.clearAnimation();
                }
                childAt.setVisibility(8);
            }
        }
    }

    public void showPrevious() {
        setDisplayedChild(this.mWhichChild - 1);
    }

    public SplitScreenViewAnimator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void setInAnimation(Context context, @AnimRes int i7) {
        setInAnimation(AnimationUtils.loadAnimation(context, i7));
    }

    public void setOutAnimation(Context context, @AnimRes int i7) {
        setOutAnimation(AnimationUtils.loadAnimation(context, i7));
    }

    public SplitScreenViewAnimator(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.mWhichChild = 0;
        this.mFirstTime = true;
        this.mAnimateFirstTime = true;
        setMeasureAllChildren(true);
        this.mWhichChild = SpUtil.getInt(context, KEY_WHICH_CHILD, 1);
    }

    void showOnly(int i7) {
        showOnly(i7, !this.mFirstTime || this.mAnimateFirstTime);
    }
}
