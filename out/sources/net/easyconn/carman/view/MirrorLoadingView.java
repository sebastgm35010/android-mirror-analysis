package net.easyconn.carman.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import net.easyconn.carman.common.R;

/* JADX INFO: loaded from: classes8.dex */
public class MirrorLoadingView extends FrameLayout {
    public MirrorLoadingView(@NonNull Context context) {
        super(context);
        init();
    }

    private void init() {
        LayoutInflater.from(getContext()).inflate(R.layout.layout_mirror_loading, (ViewGroup) this, true);
        ((ImageView) findViewById(R.id.view_loading_progress)).startAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.wlan_loading));
        TextView textView = (TextView) findViewById(R.id.tv_msg);
        if (textView != null) {
            textView.setTextColor(getContext().getResources().getColor(net.easyconn.carman.theme.dark.R.color.c_t12));
        }
    }

    public MirrorLoadingView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        init();
    }

    public MirrorLoadingView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        init();
    }
}
