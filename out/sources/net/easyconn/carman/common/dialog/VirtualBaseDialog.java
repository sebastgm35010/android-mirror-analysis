package net.easyconn.carman.common.dialog;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import net.easyconn.carman.common.R;
import net.easyconn.carman.common.l;

/* JADX INFO: loaded from: classes7.dex */
public abstract class VirtualBaseDialog extends FrameLayout {
    private static final int COLOR_BACKGROUND_SHADER = Color.argb(200, 0, 0, 0);
    public static final int TYPE_NORMAL = 1;
    public static final int TYPE_OUT_SIDE = 3;
    public static final int TYPE_PHONE_BACK = 2;
    protected boolean mCancelable;
    protected boolean mCanceledOnTouchOutside;
    private View mContentView;
    private VirtualDialogLayer mDialogLayer;
    protected boolean mDismissOnPxcDisconnect;
    private FrameLayout vShade;

    @Retention(RetentionPolicy.SOURCE)
    public @interface DismissType {
    }

    public VirtualBaseDialog(@NonNull VirtualDialogLayer virtualDialogLayer) {
        super(virtualDialogLayer.getContext());
        this.mCancelable = true;
        this.mCanceledOnTouchOutside = true;
        this.mDismissOnPxcDisconnect = false;
        this.mDialogLayer = virtualDialogLayer;
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.vShade = frameLayout;
        addView(frameLayout, new FrameLayout.LayoutParams(-1, -1));
        if (initBySelf()) {
            return;
        }
        View viewInflate = LayoutInflater.from(getContext()).inflate(getDialogLayoutId(), (ViewGroup) null);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(getDialogWidth(), getDialogHeight());
        layoutParams.gravity = 17;
        addView(viewInflate, layoutParams);
        initView();
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        this.mContentView = view;
        super.addView(view, layoutParams);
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

    public boolean dismissOnPxcDisconnect() {
        return this.mDismissOnPxcDisconnect;
    }

    public int getDialogHeight() {
        return l.c() - ((int) getResources().getDimension(R.dimen.x500));
    }

    public abstract int getDialogLayoutId();

    public int getDialogWidth() {
        return l.c() - ((int) getResources().getDimension(R.dimen.x100));
    }

    public boolean initBySelf() {
        return false;
    }

    public abstract void initView();

    public boolean isShowing() {
        return this.mDialogLayer.isShowing(this);
    }

    public void onDismiss() {
    }

    public void onShow() {
        this.vShade.setBackgroundColor(COLOR_BACKGROUND_SHADER);
    }

    public void setCancelable(boolean z6) {
        this.mCancelable = z6;
    }

    public void setCanceledOnTouchOutside(boolean z6) {
        this.mCanceledOnTouchOutside = z6;
    }

    public void setDismissOnPxcDisconnect(boolean z6) {
        this.mDismissOnPxcDisconnect = z6;
    }

    public void show() {
        this.mDialogLayer.show(this);
    }

    public void dismiss(int i7) {
        this.mDialogLayer.dismiss(this, i7);
    }

    public void onDismiss(int i7) {
        onDismiss();
    }
}
