package net.easyconn.carman.mirror;

import android.content.Context;
import androidx.annotation.NonNull;
import net.easyconn.carman.common.view.IMirrorCard;
import net.easyconn.carman.music.layer.SpotifyMusicListLayer;
import net.easyconn.carman.utils.Accounts;
import net.easyconn.carman.utils.Config;

/* JADX INFO: loaded from: classes7.dex */
public class PalaceGridItemSpotify extends PalaceGridVIPItem {
    public static final String KEY_SPOTIFY = "spotify";
    private static final String TAG = "PalaceGridItemSpotify";

    public PalaceGridItemSpotify(@NonNull Context context, @NonNull net.easyconn.custom.home.palace_grid.g gVar) {
        super(context, gVar);
    }

    public static void onCardClick(Context context) {
        if (Config.isSdk() && !m2.e.h().H()) {
            net.easyconn.carman.common.base.mirror.h.f().a(new SpotifyMusicListLayer());
            return;
        }
        if (!Accounts.isLogin(context)) {
            v4.i.N(context, 2);
        } else if (y3.b.g()) {
            net.easyconn.carman.common.base.mirror.h.f().a(new SpotifyMusicListLayer());
        } else {
            v4.i.G(KEY_SPOTIFY);
        }
        y3.b.j();
        IMirrorCard.uploadStats(context, "Spotify");
    }

    @Override // net.easyconn.carman.mirror.PalaceGridVIPItem, net.easyconn.carman.mirror.PalaceGridThemeItem, net.easyconn.custom.home.palace_grid.PalaceGridItem, net.easyconn.custom.home.palace_grid.j
    public void onCreate() {
        super.onCreate();
    }

    @Override // net.easyconn.carman.mirror.PalaceGridVIPItem, net.easyconn.carman.mirror.PalaceGridThemeItem, net.easyconn.custom.home.palace_grid.PalaceGridItem, net.easyconn.custom.home.palace_grid.j
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // net.easyconn.custom.home.palace_grid.PalaceGridItem
    public boolean performClick() {
        onCardClick(getContext());
        return false;
    }
}
