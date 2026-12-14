package net.easyconn.carman.common.base.mirror;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import net.easyconn.carman.theme.dark.R;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.OrientationManager;

/* JADX INFO: loaded from: classes7.dex */
public abstract class LayerTitleView extends ConstraintLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f54455b;

    public LayerTitleView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f54455b = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        L.d("LayerTitleView", "onAttachedToWindow() ->>");
        if (this.f54455b) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (OrientationManager.get().isLand(getContext())) {
            layoutParams.height = getResources().getDimensionPixelSize(R.dimen.L_t);
        } else {
            layoutParams.height = getResources().getDimensionPixelSize(R.dimen.L_y);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        L.d("LayerTitleView", "onDetachedFromWindow() ->>");
    }

    public LayerTitleView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f54455b = false;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, net.easyconn.carman.common.R.styleable.LayerWebViewTitleView);
        this.f54455b = typedArrayObtainStyledAttributes.getBoolean(net.easyconn.carman.common.R.styleable.LayerWebViewTitleView_customHeight, false);
        typedArrayObtainStyledAttributes.recycle();
    }
}
