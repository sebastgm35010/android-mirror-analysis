package net.easyconn.carman.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import net.easyconn.carman.ec.R;

/* JADX INFO: loaded from: classes8.dex */
public class FakeMapboxView extends LinearLayout {
    private static final String TAG = "FakeMapboxView";
    private TextView tvHint;

    public FakeMapboxView(Context context) {
        this(context, null);
    }

    private void init(Context context) {
        View.inflate(context, R.layout.layout_fake_mapbox, this);
        this.tvHint = (TextView) findViewById(R.id.tv_hint);
    }

    public void hideHint() {
        TextView textView = this.tvHint;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    public void setTvHint(String str) {
        TextView textView = this.tvHint;
        if (textView != null) {
            textView.setVisibility(0);
            this.tvHint.setText(str);
        }
    }

    public FakeMapboxView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FakeMapboxView(Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        init(context);
    }
}
