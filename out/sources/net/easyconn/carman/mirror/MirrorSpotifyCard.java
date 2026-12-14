package net.easyconn.carman.mirror;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import net.easyconn.carman.common.R;
import net.easyconn.carman.common.view.IMirrorCard;
import net.easyconn.carman.music.layer.SpotifyMusicListLayer;
import net.easyconn.carman.utils.Accounts;
import net.easyconn.carman.utils.Config;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.NetUtils;
import net.easyconn.carman.utils.OrientationManager;

/* JADX INFO: loaded from: classes7.dex */
public class MirrorSpotifyCard extends IMirrorCard {
    private ImageView vIcon;
    private TextView vTitle;

    class a extends net.easyconn.carman.common.view.f {
        a() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            MirrorSpotifyCard.this.onGetMirrorSpotifyStatus();
        }
    }

    public MirrorSpotifyCard(@NonNull Context context) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onGetMirrorSpotifyStatus() {
        if (Config.isSdk() && !m2.e.h().H()) {
            net.easyconn.carman.common.base.mirror.h.f().a(new SpotifyMusicListLayer());
            return;
        }
        if (!NetUtils.isOpenNetWork(getContext())) {
            net.easyconn.carman.common.base.mirror.v.e(R.string.net_err_spotify);
            return;
        }
        if (y3.b.g()) {
            net.easyconn.carman.common.base.mirror.h.f().a(new SpotifyMusicListLayer());
            uploadStats("Spotify");
            y3.b.j();
        } else if (Accounts.isLogin(getContext())) {
            net.easyconn.carman.common.base.mirror.h.f().b(new v4.m(), v4.m.L("spotify_monthly"));
        } else {
            v4.i.M(getContext());
        }
    }

    @Override // net.easyconn.carman.common.view.IMirrorCard
    public i2.c getCardType() {
        return i2.c.SPOTIFY;
    }

    @Override // net.easyconn.carman.common.view.IMirrorCard
    public void onCreate() {
        super.onCreate();
        if (OrientationManager.get().isLand(getContext())) {
            View.inflate(getContext(), net.easyconn.carman.ec.R.layout.mirror_full_fill_card_land, this);
        } else {
            View.inflate(getContext(), net.easyconn.carman.ec.R.layout.mirror_full_fill_card_port, this);
        }
        ImageView imageView = (ImageView) findViewById(net.easyconn.carman.ec.R.id.iv_icon);
        this.vIcon = imageView;
        imageView.setImageResource(net.easyconn.carman.theme.dark.R.drawable.theme_ivi_cardhome_ic_spotify);
        this.vIcon.setOnClickListener(new a());
        refreshVipIcon();
        TextView textView = (TextView) findViewById(R.id.tv_title);
        this.vTitle = textView;
        textView.setText(R.string.title_spotify);
    }

    public void refreshVipIcon() {
        ImageView imageView = (ImageView) findViewById(net.easyconn.carman.ec.R.id.iv_vip);
        if (Config.isSdk()) {
            imageView.setVisibility(8);
        } else {
            imageView.setVisibility(net.easyconn.carman.sdk_communication.b0.f0() ? 8 : 0);
        }
        L.d("MirrorSpotifyCard", "isFactoryInstall: " + net.easyconn.carman.sdk_communication.b0.f0());
    }
}
