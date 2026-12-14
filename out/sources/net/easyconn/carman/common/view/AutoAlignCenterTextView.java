package net.easyconn.carman.common.view;

import android.content.Context;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;

/* JADX INFO: loaded from: classes7.dex */
public class AutoAlignCenterTextView extends AppCompatTextView {
    private static final String TAG = "AutoAlignCenterTextView";
    private float oneLineMaxWidth;
    private float oneTextWidth;

    public AutoAlignCenterTextView(Context context) {
        this(context, null);
    }

    public AutoAlignCenterTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AutoAlignCenterTextView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.oneLineMaxWidth = 0.0f;
        this.oneTextWidth = 0.0f;
    }
}
