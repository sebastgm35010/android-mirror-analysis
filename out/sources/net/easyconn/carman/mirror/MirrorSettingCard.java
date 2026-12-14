package net.easyconn.carman.mirror;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import net.easyconn.carman.common.view.IMirrorCard;
import net.easyconn.carman.ec.R;
import net.easyconn.carman.utils.OrientationManager;

/* JADX INFO: loaded from: classes7.dex */
public class MirrorSettingCard extends IMirrorCard {
    private ImageView vIcon;
    private TextView vTitle;

    class a extends net.easyconn.carman.common.view.f {
        a() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            MirrorSettingCard.performIconClick(MirrorSettingCard.this.getContext());
        }
    }

    public MirrorSettingCard(@NonNull Context context) {
        super(context);
    }

    public static void performIconClick(Context context) {
        net.easyconn.carman.common.base.mirror.h.f().a(new v4.p());
        IMirrorCard.uploadStats(context, "local-music");
    }

    @Override // net.easyconn.carman.common.view.IMirrorCard
    public i2.c getCardType() {
        return i2.c.SETTING;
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
        imageView.setImageResource(net.easyconn.carman.theme.dark.R.drawable.theme_ivi_cardhome_ic_settings);
        this.vIcon.setOnClickListener(new a());
        TextView textView = (TextView) findViewById(R.id.tv_title);
        this.vTitle = textView;
        textView.setText(net.easyconn.carman.common.R.string.title_setting);
    }
}
