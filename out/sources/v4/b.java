package v4;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import net.easyconn.carman.common.base.mirror.MirrorStandardDialog;
import net.easyconn.carman.system.R;
import net.easyconn.carman.utils.OutlineProvider;
import net.easyconn.carman.utils.SpUtil;

/* JADX INFO: loaded from: classes8.dex */
public class b extends net.easyconn.carman.common.base.mirror.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ImageView f60637b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private ImageView f60638f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    LinearLayout f60639g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    LinearLayout f60640h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    TextView f60641i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    TextView f60642j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    net.easyconn.carman.common.view.f f60643k0 = new a();

    class a extends net.easyconn.carman.common.view.f {
        a() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            boolean z6 = R.id.item_codec_hard == view.getId();
            if (z6 == SpUtil.isHardCoded(b.this.getContext())) {
                return;
            }
            SpUtil.setHardCoded(b.this.getContext(), z6);
            b.this.y(z6);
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
        this.f60638f0.setImageDrawable(z6 ? getContext().getDrawable(net.easyconn.carman.theme.dark.R.drawable.theme_ivi_common_ic_selected) : null);
        this.f60637b.setImageDrawable(z6 ? null : getContext().getDrawable(net.easyconn.carman.theme.dark.R.drawable.theme_ivi_common_ic_selected));
        this.f60639g0.setBackground(getContext().getDrawable(net.easyconn.carman.theme.dark.R.drawable.theme_selector_mirror_setting_item));
        this.f60640h0.setBackground(getContext().getDrawable(net.easyconn.carman.theme.dark.R.drawable.theme_selector_mirror_setting_item));
        this.f60641i0.setTextColor(getContext().getResources().getColor(net.easyconn.carman.theme.dark.R.color.c_t1));
        this.f60642j0.setTextColor(getContext().getResources().getColor(net.easyconn.carman.theme.dark.R.color.c_t1));
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    public String TAG() {
        return "CodecLayer";
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    public int getLayoutId() {
        return R.layout.layer_codec;
    }

    @Override // net.easyconn.carman.common.base.mirror.b
    public void onCreate(View view) {
        super.onCreate(view);
        this.f60638f0 = (ImageView) view.findViewById(R.id.switch_codec_hard);
        this.f60637b = (ImageView) view.findViewById(R.id.switch_codec_soft);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.item_codec_hard);
        this.f60639g0 = linearLayout;
        linearLayout.setOnClickListener(this.f60643k0);
        LinearLayout linearLayout2 = (LinearLayout) view.findViewById(R.id.item_codec_soft);
        this.f60640h0 = linearLayout2;
        linearLayout2.setOnClickListener(this.f60643k0);
        this.f60641i0 = (TextView) view.findViewById(R.id.tv_codec_hard);
        this.f60642j0 = (TextView) view.findViewById(R.id.tv_codec_soft);
        OutlineProvider.clipRoundRect((View) this.f60639g0, net.easyconn.carman.theme.dark.R.dimen.r_3);
        OutlineProvider.clipRoundRect((View) this.f60640h0, net.easyconn.carman.theme.dark.R.dimen.r_3);
        y(SpUtil.isHardCoded(getContext()));
    }
}
