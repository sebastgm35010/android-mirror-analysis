package net.easyconn.carman.common.base.mirror;

import android.animation.FloatEvaluator;
import android.animation.ValueAnimator;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public abstract class MirrorToast extends FrameLayout {
    private static final int COLOR_BACKGROUND_SHADER = 0;
    private static final int DURATION_SHOW_ANIMATOR = 120;
    public static final int LENGTH_LONG = 3000;
    public static final int LENGTH_SHORT = 1000;
    public static final int LENGTH_STANDARD = 2000;
    private View mContentView;
    private int mDuration;

    @NonNull
    private ToastContainer mToastLayer;
    protected FrameLayout vShade;

    @Retention(RetentionPolicy.SOURCE)
    public @interface Duration {
    }

    public MirrorToast(@NonNull ToastContainer toastContainer) {
        super(toastContainer.getContext());
        this.mDuration = 1000;
        this.mToastLayer = toastContainer;
        setClickable(false);
        setFocusable(false);
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.vShade = frameLayout;
        addView(frameLayout, new FrameLayout.LayoutParams(-1, -1));
        if (initBySelf()) {
            return;
        }
        View viewInflate = LayoutInflater.from(getContext()).inflate(getToastLayoutId(), (ViewGroup) null);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(getToastWidth(), getToastHeight());
        layoutParams.gravity = 81;
        layoutParams.bottomMargin = (int) TypedValue.applyDimension(1, 72.0f, getResources().getDisplayMetrics());
        addView(viewInflate, layoutParams);
        initView();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$runShowAnimator$0(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        View view = this.mContentView;
        if (view != null) {
            view.setScaleX(fFloatValue);
            this.mContentView.setScaleY(fFloatValue);
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view) {
        if (!view.equals(this.vShade)) {
            this.mContentView = view;
        }
        super.addView(view);
    }

    protected int getContainerWidth() {
        return this.mToastLayer.getWidth();
    }

    int getDuration() {
        return this.mDuration;
    }

    public int getShadeColor() {
        return 0;
    }

    public int getShowAnimatorDuration() {
        return 120;
    }

    protected int getStandardTextSize() {
        return this.mToastLayer.getStandardTextSize();
    }

    public int getToastHeight() {
        return -2;
    }

    @LayoutRes
    public abstract int getToastLayoutId();

    public int getToastWidth() {
        return -2;
    }

    public boolean initBySelf() {
        return false;
    }

    protected void initView() {
    }

    void onDismiss() {
    }

    public void onShow() {
    }

    public void runShowAnimator() {
        this.vShade.setBackgroundColor(getShadeColor());
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new FloatEvaluator(), Float.valueOf(0.9f), Float.valueOf(1.0f));
        valueAnimatorOfObject.setDuration(getShowAnimatorDuration());
        valueAnimatorOfObject.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: net.easyconn.carman.common.base.mirror.a0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f54480b.lambda$runShowAnimator$0(valueAnimator);
            }
        });
        valueAnimatorOfObject.start();
    }

    public void setDuration(int i7) {
        this.mDuration = i7;
    }

    public void show() {
        L.ps("MirrorToast", "show");
        this.mToastLayer.show(this);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (!view.equals(this.vShade)) {
            this.mContentView = view;
        }
        super.addView(view, layoutParams);
    }
}
