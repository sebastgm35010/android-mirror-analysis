package net.easyconn.carman.view;

import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import net.easyconn.carman.utils.OrientationManager;
import net.easyconn.server.R;

/* JADX INFO: loaded from: classes8.dex */
public class HudScanHintView extends FrameLayout {
    public HudScanHintView(Context context) {
        this(context, null);
    }

    public void hide() {
        setVisibility(8);
    }

    public void show() {
        setVisibility(0);
    }

    public HudScanHintView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public HudScanHintView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        View.inflate(context, R.layout.view_hud_scan_hint, this);
        ImageView imageView = (ImageView) findViewById(R.id.iv_device_icon);
        if (OrientationManager.get().isLand(context)) {
            ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) imageView.getLayoutParams())).topMargin = (int) TypedValue.applyDimension(1, 24.0f, getResources().getDisplayMetrics());
        }
    }
}
