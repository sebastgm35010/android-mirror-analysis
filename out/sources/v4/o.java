package v4;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import net.easyconn.carman.common.base.mirror.MirrorStandardDialog;
import net.easyconn.carman.system.R;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.OutlineProvider;
import net.easyconn.carman.utils.SpUtil;

/* JADX INFO: loaded from: classes8.dex */
public class o extends net.easyconn.carman.common.base.mirror.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ImageView f60726b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private ImageView f60727f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private LinearLayout f60728g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private LinearLayout f60729h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private TextView f60730i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private TextView f60731j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    net.easyconn.carman.common.view.f f60732k0 = new a();

    class a extends net.easyconn.carman.common.view.f {
        a() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            boolean z6 = R.id.item_project_quality_high == view.getId();
            if (z6 == SpUtil.isProjectQualityHigh()) {
                return;
            }
            L.d(o.this.TAG(), "setProjectQualityType isHigh = " + z6);
            SpUtil.setProjectQualityType(o.this.getContext(), z6);
            o.this.y(z6);
            MirrorStandardDialog mirrorStandardDialog = (MirrorStandardDialog) net.easyconn.carman.common.base.mirror.d.f(MirrorStandardDialog.class);
            if (mirrorStandardDialog != null) {
                mirrorStandardDialog.setContent(net.easyconn.carman.common.R.string.please_restart_app);
                mirrorStandardDialog.setCenterEnterText(net.easyconn.carman.common.R.string.custom_keywords_dialog_ok);
                mirrorStandardDialog.show();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y(boolean z6) {
        this.f60726b.setImageDrawable(z6 ? ContextCompat.getDrawable(getContext(), net.easyconn.carman.theme.dark.R.drawable.theme_ivi_common_ic_selected) : null);
        this.f60727f0.setImageDrawable(z6 ? null : ContextCompat.getDrawable(getContext(), net.easyconn.carman.theme.dark.R.drawable.theme_ivi_common_ic_selected));
        this.f60728g0.setBackground(ContextCompat.getDrawable(getContext(), net.easyconn.carman.theme.dark.R.drawable.theme_selector_mirror_setting_item));
        this.f60729h0.setBackground(ContextCompat.getDrawable(getContext(), net.easyconn.carman.theme.dark.R.drawable.theme_selector_mirror_setting_item));
        this.f60730i0.setTextColor(ContextCompat.getColor(getContext(), net.easyconn.carman.theme.dark.R.color.c_t1));
        this.f60731j0.setTextColor(ContextCompat.getColor(getContext(), net.easyconn.carman.theme.dark.R.color.c_t1));
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    public String TAG() {
        return "ProjectQualityAdjustLayer";
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    public int getLayoutId() {
        return R.layout.layer_quality_adjust;
    }

    @Override // net.easyconn.carman.common.base.mirror.b
    public void onCreate(View view) {
        super.onCreate(view);
        this.f60727f0 = (ImageView) view.findViewById(R.id.switch_project_quality_smoothly);
        this.f60729h0 = (LinearLayout) view.findViewById(R.id.item_project_quality_smoothly);
        this.f60731j0 = (TextView) view.findViewById(R.id.tv_project_quality_smoothly);
        this.f60726b = (ImageView) view.findViewById(R.id.switch_project_quality_high);
        this.f60728g0 = (LinearLayout) view.findViewById(R.id.item_project_quality_high);
        this.f60730i0 = (TextView) view.findViewById(R.id.tv_project_quality_high);
        this.f60729h0.setOnClickListener(this.f60732k0);
        this.f60728g0.setOnClickListener(this.f60732k0);
        OutlineProvider.clipRoundRect((View) this.f60728g0, net.easyconn.carman.theme.dark.R.dimen.r_3);
        OutlineProvider.clipRoundRect((View) this.f60729h0, net.easyconn.carman.theme.dark.R.dimen.r_3);
        y(SpUtil.isProjectQualityHigh());
    }
}
