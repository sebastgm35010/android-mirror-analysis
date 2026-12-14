package v3;

import android.view.View;
import net.easyconn.carman.common.base.mirror.LayerStandardTitleView;
import net.easyconn.carman.ec.R;
import net.easyconn.carman.view.ThirdAppManagerView;

/* JADX INFO: loaded from: classes7.dex */
public class n extends net.easyconn.carman.common.base.mirror.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ThirdAppManagerView f60480b;

    @Override // net.easyconn.carman.common.base.mirror.f
    public String TAG() {
        return "PhoneMirrorAppManagerLayer";
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    public int getLayoutId() {
        return R.layout.layer_phone_mirror_app_manager;
    }

    @Override // net.easyconn.carman.common.base.mirror.b
    public void onCreate(View view) {
        super.onCreate(view);
        ((LayerStandardTitleView) view.findViewById(R.id.title_view)).setTitle(net.easyconn.carman.common.R.string.split_mirror_setting);
        this.f60480b = (ThirdAppManagerView) view.findViewById(R.id.third_app_manager);
    }

    @Override // net.easyconn.carman.common.base.mirror.b
    public void onDestroy() {
        super.onDestroy();
        ThirdAppManagerView thirdAppManagerView = this.f60480b;
        if (thirdAppManagerView != null) {
            thirdAppManagerView.onDestroy();
        }
    }
}
