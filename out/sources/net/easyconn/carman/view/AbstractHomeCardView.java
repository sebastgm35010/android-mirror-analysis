package net.easyconn.carman.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import net.easyconn.carman.ec.R;

/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractHomeCardView extends FrameLayout implements u3.b {
    public AbstractHomeCardView(@NonNull Context context) {
        super(context);
    }

    private void initHomeListener() {
    }

    public abstract /* synthetic */ void bottomLeftClick();

    public abstract /* synthetic */ void bottomRightClick();

    @Override // u3.b
    public abstract /* synthetic */ i2.c getIHomeType();

    public View getTopView() {
        return findViewById(R.id.view_card_bg);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        initHomeListener();
    }

    public abstract /* synthetic */ void topClick();

    public AbstractHomeCardView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public AbstractHomeCardView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
    }
}
