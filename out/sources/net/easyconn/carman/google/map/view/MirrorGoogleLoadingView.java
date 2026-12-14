package net.easyconn.carman.google.map.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import net.easyconn.carman.google.map.R;

/* JADX INFO: loaded from: classes7.dex */
public class MirrorGoogleLoadingView extends FrameLayout {
    public MirrorGoogleLoadingView(@NonNull Context context) {
        super(context);
        init();
    }

    private void init() {
        LayoutInflater.from(getContext()).inflate(R.layout.layout_mirror_google_loading, (ViewGroup) this, true);
        ((ImageView) findViewById(R.id.view_loading_progress)).startAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.wlan_loading));
    }

    public MirrorGoogleLoadingView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        init();
    }

    public MirrorGoogleLoadingView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        init();
    }
}
