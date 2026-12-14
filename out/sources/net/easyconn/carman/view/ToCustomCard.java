package net.easyconn.carman.view;

import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import net.easyconn.carman.ec.R;

/* JADX INFO: loaded from: classes8.dex */
public class ToCustomCard extends FrameLayout implements u3.c {
    private View card;
    private net.easyconn.carman.common.view.f listener;

    class a extends net.easyconn.carman.common.view.f {
        a() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            view.getId();
        }
    }

    public ToCustomCard(@NonNull Context context) {
        this(context, null);
    }

    private void initListener() {
        this.card.setOnClickListener(this.listener);
    }

    private void initView() {
        this.card = findViewById(R.id.view_card_bg);
    }

    public void bottomLeftClick() {
    }

    public void bottomRightClick() {
    }

    @Override // u3.b
    public i2.c getIHomeType() {
        return i2.c.TO_CUSTOM;
    }

    @Override // u3.c
    public float getViewHeight() {
        return TypedValue.applyDimension(1, 110.0f, getResources().getDisplayMetrics());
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
        this.card.performClick();
    }

    public ToCustomCard(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ToCustomCard(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.listener = new a();
        View.inflate(context, R.layout.card_to_custom, this);
        initView();
        initListener();
    }
}
