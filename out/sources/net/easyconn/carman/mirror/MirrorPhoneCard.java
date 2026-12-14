package net.easyconn.carman.mirror;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import net.easyconn.carman.common.utils.BlueToothPhoneTools;
import net.easyconn.carman.common.view.IMirrorCard;
import net.easyconn.carman.ec.R;
import net.easyconn.carman.utils.OrientationManager;

/* JADX INFO: loaded from: classes7.dex */
public class MirrorPhoneCard extends IMirrorCard {
    private static final String TAG = "MirrorPhoneCard";
    private ImageView vIcon;
    private TextView vTitle;

    class a extends net.easyconn.carman.common.view.f {
        a() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            MirrorPhoneCard.performIconClick(MirrorPhoneCard.this.getContext());
        }
    }

    public MirrorPhoneCard(@NonNull Context context) {
        super(context);
    }

    public static void performIconClick(Context context) {
        if (BlueToothPhoneTools.c() && !BlueToothPhoneTools.b() && !f2.b.e().p()) {
            BlueToothPhoneTools.f();
        } else if (!(net.easyconn.carman.common.base.mirror.h.f().k() instanceof net.easyconn.carman.phone.layer.g) || !net.easyconn.carman.sdk_communication.b0.r0()) {
            net.easyconn.carman.common.base.mirror.h.f().A(new net.easyconn.carman.phone.layer.g());
        }
        IMirrorCard.uploadStats(context, PalaceGridItemLocal.KEY_PHONE);
    }

    @Override // net.easyconn.carman.common.view.IMirrorCard
    public i2.c getCardType() {
        return i2.c.PHONE;
    }

    @Override // net.easyconn.carman.common.view.IMirrorCard
    public void onCreate() {
        super.onCreate();
        if (OrientationManager.get().isLand(getContext())) {
            View.inflate(getContext(), R.layout.mirror_full_fill_card_land, this);
        } else {
            View.inflate(getContext(), R.layout.mirror_full_fill_card_port, this);
        }
        ImageView imageView = (ImageView) findViewById(R.id.iv_icon);
        this.vIcon = imageView;
        imageView.setImageResource(net.easyconn.carman.theme.dark.R.drawable.theme_ivi_cardhome_ic_phone);
        this.vIcon.setOnClickListener(new a());
        TextView textView = (TextView) findViewById(R.id.tv_title);
        this.vTitle = textView;
        textView.setText(net.easyconn.carman.common.R.string.phonename);
    }
}
