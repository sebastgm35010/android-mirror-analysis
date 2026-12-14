package net.easyconn.carman.view.cover;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import net.easyconn.carman.common.R;
import net.easyconn.carman.t2;
import org.greenrobot.eventbus.EventBus;

/* JADX INFO: loaded from: classes8.dex */
public class CoverMaskView extends FrameLayout {
    private static final String TAG = "CoverMaskView";
    private i2.h mActionListener;
    private View vBottom;
    private ImageView vContent;
    private TextView vEnter;
    private View vRoot;
    private TextView vTitle;
    private View vTop;

    class a extends net.easyconn.carman.common.view.f {
        a() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            EventBus.getDefault().post("event_car_info_browser_keyboard_cancel");
        }
    }

    public CoverMaskView(@NonNull Context context) {
        this(context, null);
    }

    private void initView() {
        this.vRoot = findViewById(R.id.root_dialog_view);
        this.vTop = findViewById(R.id.v_top);
        this.vTitle = (TextView) findViewById(R.id.tv_title);
        this.vContent = (ImageView) findViewById(R.id.im_content);
        TextView textView = (TextView) findViewById(R.id.enter_button);
        this.vEnter = textView;
        textView.setOnClickListener(new a());
        onThemeChanged();
    }

    private void onThemeChanged() {
        this.vTop.setBackgroundColor(getContext().getColor(net.easyconn.carman.theme.dark.R.color.c_popup_bg));
        this.vTitle.setTextColor(getContext().getColor(net.easyconn.carman.theme.dark.R.color.c_t1));
        this.vEnter.setBackgroundResource(net.easyconn.carman.theme.dark.R.drawable.theme_safe_driver_sure_button);
        this.vEnter.setTextColor(getContext().getColor(net.easyconn.carman.theme.dark.R.color.c_t3));
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onVisibilityChanged(@NonNull View view, int i7) {
        super.onVisibilityChanged(view, i7);
        if (i7 != 8 || t2.b().c() == null) {
            return;
        }
        t2.b().c().d();
    }

    public void setActionListener(i2.h hVar) {
        this.mActionListener = hVar;
    }

    public CoverMaskView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        addView(LayoutInflater.from(getContext()).inflate(R.layout.dialog_mirror_mask, (ViewGroup) null), new FrameLayout.LayoutParams(-1, -1));
        initView();
    }
}
