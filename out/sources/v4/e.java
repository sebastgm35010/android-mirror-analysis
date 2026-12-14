package v4;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import net.easyconn.carman.system.R;

/* JADX INFO: loaded from: classes8.dex */
public class e extends net.easyconn.carman.common.base.mirror.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f60670b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private TextView f60671f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    ImageView f60672g0;

    @Override // net.easyconn.carman.common.base.mirror.f
    public String TAG() {
        return "ContactUsLayer";
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    public int getLayoutId() {
        return R.layout.layer_contacts_us;
    }

    @Override // net.easyconn.carman.common.base.mirror.b
    public void onCreate(View view) {
        super.onCreate(view);
        this.f60670b = (TextView) view.findViewById(R.id.tv_hint1);
        this.f60671f0 = (TextView) view.findViewById(R.id.tv_hint2);
        this.f60672g0 = (ImageView) view.findViewById(R.id.iv_qrcode);
    }
}
