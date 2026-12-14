package net.easyconn.carman.view;

import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import net.easyconn.carman.ec.R;

/* JADX INFO: loaded from: classes8.dex */
public class TitleCard extends FrameLayout implements u3.c {
    private TextView vTitle;

    public TitleCard(@NonNull Context context) {
        this(context, null);
    }

    public void bottomLeftClick() {
    }

    public void bottomRightClick() {
    }

    @Override // u3.b
    public i2.c getIHomeType() {
        return i2.c.NONE;
    }

    @Override // u3.c
    public float getViewHeight() {
        return TypedValue.applyDimension(1, 48.0f, getResources().getDisplayMetrics());
    }

    @Override // u3.c
    public void onDestroy() {
    }

    public void onRefresh() {
    }

    @Override // u3.c
    public void onResume() {
    }

    public void topClick() {
    }

    public TitleCard(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TitleCard(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        View.inflate(context, R.layout.card_title, this);
        this.vTitle = (TextView) findViewById(R.id.tv_card_title_name);
    }
}
