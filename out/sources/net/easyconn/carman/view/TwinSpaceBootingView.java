package net.easyconn.carman.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import net.easyconn.carman.ec.R;
import net.easyconn.carman.utils.Config;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.OutlineProvider;
import net.easyconn.carman.utils.SpUtil;
import net.easyconn.carman.utils.TranslucentStatusUtil;

/* JADX INFO: loaded from: classes8.dex */
public class TwinSpaceBootingView extends ConstraintLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ViewGroup f58127b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final TextView f58128f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private TextView f58129g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private final boolean f58130h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private String[] f58131i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private int f58132j0;

    public TwinSpaceBootingView(Context context) {
        this(context, null);
    }

    private void o() {
        this.f58132j0 = (this.f58132j0 + 1) % this.f58131i0.length;
        L.d("TwinSpaceBootingView", "saveTips() mTipIndex=" + this.f58132j0);
        SpUtil.put(net.easyconn.carman.common.base.x.a(), "tips_twin_space_booting", Integer.valueOf(this.f58132j0));
    }

    private void p() {
        int i7 = SpUtil.getInt(net.easyconn.carman.common.base.x.a(), "tips_twin_space_booting", 0);
        this.f58132j0 = i7;
        String[] strArr = this.f58131i0;
        if (i7 >= strArr.length || i7 < 0) {
            this.f58132j0 = 0;
        }
        this.f58129g0.setText(strArr[this.f58132j0]);
        this.f58129g0.setVisibility(0);
    }

    public int getLayoutId() {
        return R.layout.view_twin_space_booting;
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i7) {
        super.onVisibilityChanged(view, i7);
        if (i7 == 0 && this.f58130h0) {
            p();
            o();
        }
    }

    public TwinSpaceBootingView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TwinSpaceBootingView(Context context, @Nullable AttributeSet attributeSet, int i7) {
        this(context, attributeSet, i7, 0);
    }

    public TwinSpaceBootingView(Context context, AttributeSet attributeSet, int i7, int i8) {
        super(context, attributeSet, i7, i8);
        this.f58131i0 = new String[]{getContext().getString(net.easyconn.carman.common.R.string.vm_tips) + String.format(getContext().getString(net.easyconn.carman.common.R.string.vm_tips_startmirror_shutdown), new Object[0]), getContext().getString(net.easyconn.carman.common.R.string.vm_tips) + String.format(getContext().getString(net.easyconn.carman.common.R.string.vm_tips_not_consume_mobile_data), new Object[0]), getContext().getString(net.easyconn.carman.common.R.string.vm_tips) + String.format(getContext().getString(net.easyconn.carman.common.R.string.vm_tips_better_performance_mobile), new Object[0])};
        this.f58132j0 = 0;
        View.inflate(context, getLayoutId(), this);
        L.d("TwinSpaceBootingView", "init");
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.cl_root);
        this.f58127b = viewGroup;
        TranslucentStatusUtil.applyStatusBarPadding(viewGroup);
        this.f58128f0 = (TextView) findViewById(R.id.tv_loading);
        boolean zSupportVirtualLauncher = Config.supportVirtualLauncher();
        this.f58130h0 = zSupportVirtualLauncher;
        if (zSupportVirtualLauncher) {
            TextView textView = (TextView) findViewById(R.id.tv_tips);
            this.f58129g0 = textView;
            OutlineProvider.clipRoundRectByHeight(textView);
        }
    }
}
