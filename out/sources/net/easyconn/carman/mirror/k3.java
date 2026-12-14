package net.easyconn.carman.mirror;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import net.easyconn.carman.ec.R;
import net.easyconn.carman.utils.GeneralUtil;

/* JADX INFO: loaded from: classes7.dex */
public class k3 extends net.easyconn.carman.common.base.mirror.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ImageView f55921b;

    class a extends net.easyconn.carman.common.view.f {
        a() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            net.easyconn.carman.common.base.mirror.h.f().v();
        }
    }

    private void w() {
        this.f55921b.setOnClickListener(new a());
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    public String TAG() {
        return "WifiConnectHelpLayer";
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    public int getLayoutId() {
        return R.layout.layer_wifi_helper;
    }

    @Override // net.easyconn.carman.common.base.mirror.b
    public void onCreate(View view) {
        super.onCreate(view);
        this.f55921b = (ImageView) view.findViewById(R.id.iv_back);
        w();
        ((TextView) view.findViewById(R.id.tv_title_1_1)).setText(GeneralUtil.getFormatString(getContext().getString(net.easyconn.carman.common.R.string.hot_point_1)));
        ((TextView) view.findViewById(R.id.tv_title_1_1_1_2_desc)).setText(GeneralUtil.getFormatString(getContext().getString(net.easyconn.carman.common.R.string.hot_point_1_2)));
        ((TextView) view.findViewById(R.id.tv_title_1_2)).setText(GeneralUtil.getFormatString(getContext().getString(net.easyconn.carman.common.R.string.hot_point_2)));
        ((TextView) view.findViewById(R.id.tv_title_1_2_1_desc)).setText(GeneralUtil.getFormatString(getContext().getString(net.easyconn.carman.common.R.string.hot_point_2_1)));
        ((TextView) view.findViewById(R.id.tv_title_1_2_2_desc)).setText(GeneralUtil.getFormatString(getContext().getString(net.easyconn.carman.common.R.string.hot_point_2_2)));
        ((TextView) view.findViewById(R.id.tv_title_1_3)).setText(GeneralUtil.getFormatString(getContext().getString(net.easyconn.carman.common.R.string.hot_point_3)));
        ((TextView) view.findViewById(R.id.tv_title_1_3_2_desc)).setText(GeneralUtil.getFormatString(getContext().getString(net.easyconn.carman.common.R.string.hot_point_3_2)));
    }
}
