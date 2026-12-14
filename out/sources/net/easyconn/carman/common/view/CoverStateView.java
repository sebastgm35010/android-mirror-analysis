package net.easyconn.carman.common.view;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import net.easyconn.carman.common.base.BaseActivity;

/* JADX INFO: loaded from: classes7.dex */
public abstract class CoverStateView extends FrameLayout {
    private static final int COLOR_BACKGROUND_SHADER = Color.argb(100, 0, 0, 0);
    private Bundle bundle;

    @Nullable
    protected String from;

    @NonNull
    protected BaseActivity mActivity;

    public CoverStateView(@NonNull Context context) {
        this(context, null, 0);
    }

    private void instantiate() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(getViewWidth(), getViewHeight());
        layoutParams.gravity = getGravity();
        if (getPage() == BaseCoverLayout.a.PAGE_DIALOG) {
            setBackgroundColor(COLOR_BACKGROUND_SHADER);
        }
        addView(LayoutInflater.from(getContext()).inflate(getLayoutId(), (ViewGroup) null), layoutParams);
        onCreate();
    }

    @Nullable
    public Bundle getBundle() {
        return this.bundle;
    }

    protected int getGravity() {
        return 17;
    }

    @LayoutRes
    protected abstract int getLayoutId();

    public abstract BaseCoverLayout.a getPage();

    public int getViewHeight() {
        return -1;
    }

    public int getViewWidth() {
        return -1;
    }

    public abstract boolean onBackPressed();

    protected abstract void onCreate();

    public void onEasyConnect(boolean z6) {
    }

    public abstract void onHide();

    public abstract void onShow();

    public void setFrom(String str) {
    }

    protected void setStatusBarColor(@ColorInt int i7) {
        if (getContext() instanceof Activity) {
            ((Activity) getContext()).getWindow().setStatusBarColor(i7);
        }
    }

    @NonNull
    public abstract String tag();

    public CoverStateView(@NonNull Context context, Bundle bundle) {
        super(context);
        this.bundle = bundle;
        this.mActivity = (BaseActivity) getContext();
        instantiate();
    }

    public CoverStateView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CoverStateView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.mActivity = (BaseActivity) getContext();
        instantiate();
    }
}
