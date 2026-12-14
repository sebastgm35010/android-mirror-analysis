package net.easyconn.carman.google.map.dialog;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import l2.x;
import net.easyconn.carman.common.view.f;
import net.easyconn.carman.ec.R;
import net.easyconn.carman.mirror.PalaceGridItemGoogleMap;
import net.easyconn.carman.utils.DimenUtil;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.OrientationManager;
import net.easyconn.carman.utils.OutlineProvider;
import net.easyconn.carman.utils.SpUtil;
import v3.i;

/* JADX INFO: loaded from: classes7.dex */
public class a extends i {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private b f55328f0;

    /* JADX INFO: renamed from: net.easyconn.carman.google.map.dialog.a$a, reason: collision with other inner class name */
    class C0285a extends f {
        C0285a() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            a.this.finish();
            if (view.getId() == R.id.iv_close) {
                SpUtil.put(a.this.getContext(), "KEY_GOOGLE_MAPS_TIPS_DIALOG", Boolean.TRUE);
                L.d("GoogleMapsTipsDialog", "点击了关闭按钮");
            } else if (view.getId() == R.id.tv_experience_now) {
                PalaceGridItemGoogleMap.onCardClick(a.this.getContext());
                if (a.this.f55328f0 != null) {
                    a.this.f55328f0.a();
                }
            }
        }
    }

    public interface b {
        void a();
    }

    @Override // v3.i
    public int A() {
        return ContextCompat.getColor(getContext(), net.easyconn.carman.theme.dark.R.color.c_s);
    }

    @Override // v3.i
    public void B(View view) {
        ImageView imageView = (ImageView) view.findViewById(R.id.iv_close);
        TextView textView = (TextView) view.findViewById(R.id.tv_experience_now);
        C0285a c0285a = new C0285a();
        ImageView imageView2 = (ImageView) view.findViewById(R.id.iv_pic);
        if (x.b(getContext())) {
            imageView2.setImageResource(net.easyconn.carman.theme.dark.R.drawable.theme_ivi_googlepop_img_navi_rtl);
        }
        OutlineProvider.clipRoundRect((View) imageView2, net.easyconn.carman.theme.dark.R.dimen.r_4);
        imageView.setOnClickListener(c0285a);
        textView.setOnClickListener(c0285a);
    }

    public void E(b bVar) {
        this.f55328f0 = bVar;
    }

    @Override // net.easyconn.carman.common.base.mirror.b, net.easyconn.carman.common.base.mirror.f
    public int containerId() {
        return OrientationManager.get().isLand(getContext()) ? super.containerId() : net.easyconn.carman.common.R.id.mirror_dialog_layer_container;
    }

    @Override // net.easyconn.carman.common.base.mirror.b
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // v3.i
    public int w() {
        return OrientationManager.get().isLand(getContext()) ? DimenUtil.dp2PixelSize(getContext(), 252.0f) : DimenUtil.dp2PixelSize(getContext(), 420.0f);
    }

    @Override // v3.i
    public int y() {
        return OrientationManager.get().isLand(getContext()) ? DimenUtil.dp2PixelSize(getContext(), 480.0f) : DimenUtil.dp2PixelSize(getContext(), 330.0f);
    }

    @Override // v3.i
    public int z() {
        return OrientationManager.get().isLand(getContext()) ? R.layout.dialog_google_maps_tips : R.layout.dialog_google_maps_tips_port;
    }
}
