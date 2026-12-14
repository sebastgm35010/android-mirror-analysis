package net.easyconn.carman.common.base.mirror;

import android.animation.FloatEvaluator;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.OrientationManager;

/* JADX INFO: loaded from: classes7.dex */
public abstract class MirrorDialog extends FrameLayout {
    protected static final long DURATION_DISMISS = 60;
    protected static final long DURATION_SHOW = 200;
    private static final String TAG = "MirrorDialog";
    public static final int TYPE_NORMAL = 1;
    public static final int TYPE_OUT_SIDE = 3;
    public static final int TYPE_PHONE_BACK = 2;
    protected boolean mCancelable;
    protected boolean mCanceledOnTouchOutside;
    private View mContentView;

    @Nullable
    protected DialogContainer mDialogLayer;
    protected boolean mDismissOnProjectionConnected;

    @Nullable
    private b mOnDismissListener;
    protected FrameLayout vShade;

    @Retention(RetentionPolicy.SOURCE)
    public @interface DismissType {
    }

    class a extends net.easyconn.carman.common.view.f {
        a() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            MirrorDialog mirrorDialog = MirrorDialog.this;
            if (mirrorDialog.mCanceledOnTouchOutside) {
                mirrorDialog.dismiss(3);
            }
        }
    }

    public interface b {
        void a(int i7);
    }

    public MirrorDialog(@NonNull DialogContainer dialogContainer) {
        super(dialogContainer.getContext());
        this.mCancelable = true;
        this.mCanceledOnTouchOutside = true;
        this.mDismissOnProjectionConnected = true;
        this.mDialogLayer = dialogContainer;
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.vShade = frameLayout;
        addView(frameLayout, new FrameLayout.LayoutParams(-1, -1));
        this.vShade.setOnClickListener(new a());
        if (initBySelf()) {
            L.d(TAG, "init view by self: " + getClass().getSimpleName());
            return;
        }
        View viewInflate = LayoutInflater.from(getContext()).inflate(getDialogLayoutId(), (ViewGroup) null);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(getDialogWidth(), getDialogHeight());
        layoutParams.gravity = 17;
        addView(viewInflate, layoutParams);
        viewInflate.setClickable(true);
        initView();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$runShowAnimator$0(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        contentView().setScaleX(fFloatValue);
        contentView().setScaleY(fFloatValue);
    }

    @Override // android.view.ViewGroup
    public void addView(View view) {
        if (!view.equals(this.vShade)) {
            this.mContentView = view;
        }
        super.addView(view);
    }

    public boolean cancelable() {
        return this.mCancelable;
    }

    public boolean canceledOnTouchOutside() {
        return this.mCanceledOnTouchOutside;
    }

    public View contentView() {
        return this.mContentView;
    }

    public void dismiss() {
        dismiss(1);
    }

    public void dismissOnMainUI() {
        DialogContainer dialogContainer = this.mDialogLayer;
        if (dialogContainer != null) {
            dialogContainer.dismissOnMainUI(this, 1);
        }
    }

    public boolean dismissOnProjectionConnected() {
        return this.mDismissOnProjectionConnected;
    }

    public int getDialogHeight() {
        return -2;
    }

    public abstract int getDialogLayoutId();

    public int getDialogWidth() {
        float f7;
        float f8;
        try {
            Resources resources = getResources();
            if (resources == null) {
                return -1;
            }
            int i7 = resources.getDisplayMetrics().widthPixels;
            if (!OrientationManager.get().isLand(getContext())) {
                f7 = i7;
                f8 = 0.8f;
            } else if (OrientationManager.get().getMirrorScreenType() == 1) {
                f7 = i7;
                f8 = 0.35f;
            } else {
                f7 = i7;
                f8 = 0.5f;
            }
            return (int) (f7 * f8);
        } catch (Exception e7) {
            e7.printStackTrace();
            return -1;
        }
    }

    @Nullable
    public String getLabel() {
        return null;
    }

    public int getShadeColor() {
        return Color.parseColor("#B3000000");
    }

    public boolean initBySelf() {
        return false;
    }

    public abstract void initView();

    public boolean isShowing() {
        DialogContainer dialogContainer = this.mDialogLayer;
        return dialogContainer != null && dialogContainer.isShowing(this);
    }

    public void onDismiss() {
    }

    public void onShow() {
    }

    public void runDismissAnimator(@NonNull Runnable runnable) {
        this.vShade.setBackgroundColor(0);
        runnable.run();
    }

    public void runShowAnimator() {
        this.vShade.setBackgroundColor(getShadeColor());
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new FloatEvaluator(), Float.valueOf(0.8f), Float.valueOf(1.0f));
        valueAnimatorOfObject.setDuration(DURATION_SHOW);
        valueAnimatorOfObject.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: net.easyconn.carman.common.base.mirror.x
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f54542b.lambda$runShowAnimator$0(valueAnimator);
            }
        });
        valueAnimatorOfObject.start();
    }

    public void setCancelable(boolean z6) {
        this.mCancelable = z6;
    }

    public void setCanceledOnTouchOutside(boolean z6) {
        this.mCanceledOnTouchOutside = z6;
    }

    public void setDismissOnProjectionConnected(boolean z6) {
        this.mDismissOnProjectionConnected = z6;
    }

    public void setOnDismissListener(@Nullable b bVar) {
        this.mOnDismissListener = bVar;
    }

    public void show() {
        DialogContainer dialogContainer = this.mDialogLayer;
        if (dialogContainer != null) {
            dialogContainer.show(this);
        }
    }

    public void showOnMainUI() {
        DialogContainer dialogContainer = this.mDialogLayer;
        if (dialogContainer != null) {
            dialogContainer.showOnMainUI(this);
        }
    }

    public boolean supportControlSplitMirror() {
        return true;
    }

    public void dismiss(int i7) {
        DialogContainer dialogContainer = this.mDialogLayer;
        if (dialogContainer != null) {
            dialogContainer.dismiss(this, i7);
        }
    }

    public void onDismiss(int i7) {
        this.mDialogLayer = null;
        onDismiss();
        b bVar = this.mOnDismissListener;
        if (bVar != null) {
            bVar.a(i7);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (!view.equals(this.vShade)) {
            this.mContentView = view;
        }
        super.addView(view, layoutParams);
    }
}
