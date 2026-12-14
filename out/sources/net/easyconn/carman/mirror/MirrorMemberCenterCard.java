package net.easyconn.carman.mirror;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import net.easyconn.carman.common.view.IMirrorCard;
import net.easyconn.carman.ec.R;
import net.easyconn.carman.utils.Accounts;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.OrientationManager;

/* JADX INFO: loaded from: classes7.dex */
public class MirrorMemberCenterCard extends IMirrorCard {

    class a extends net.easyconn.carman.common.view.f {
        a() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            if (!Accounts.isLogin(MirrorMemberCenterCard.this.getContext())) {
                v4.i.M(MirrorMemberCenterCard.this.getContext());
                return;
            }
            new Bundle().putBoolean("fromCard", true);
            v4.i.G("mapbox");
            MirrorMemberCenterCard.this.uploadStats("vip-center");
            L.d("MirrorMemberCenterCard", "to MemberCenterLayer from card");
        }
    }

    public MirrorMemberCenterCard(@NonNull Context context) {
        super(context);
    }

    @Override // net.easyconn.carman.common.view.IMirrorCard
    public i2.c getCardType() {
        return i2.c.MEMBER_CENTER;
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
        imageView.setImageResource(net.easyconn.carman.theme.dark.R.drawable.theme_ivi_cardhome_ic_vip);
        imageView.setOnClickListener(new a());
        ((TextView) findViewById(R.id.tv_title)).setText(net.easyconn.carman.common.R.string.member_center);
    }
}
