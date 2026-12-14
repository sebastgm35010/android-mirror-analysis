package net.easyconn.carman.mirror;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import net.easyconn.carman.common.view.IMirrorCard;
import net.easyconn.carman.ec.R;
import net.easyconn.carman.utils.OpenAndSafeDriveAppState;
import net.easyconn.carman.utils.OrientationManager;
import net.easyconn.carman.utils.SpUtil;

/* JADX INFO: loaded from: classes7.dex */
public class MirrorManagerAppCard extends IMirrorCard {
    private static final String KEY_SHOW_CARD = "show_manage_app_card";
    private static boolean mShowCard;
    private ImageView vIcon;
    private TextView vTitle;

    class a extends net.easyconn.carman.common.view.f {
        a() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            MirrorManagerAppCard.topClick();
            MirrorManagerAppCard.this.uploadStats("manage-app");
        }
    }

    public MirrorManagerAppCard(@NonNull Context context) {
        super(context);
    }

    public static boolean isShowCard() {
        return mShowCard;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$topClick$0() {
        net.easyconn.carman.common.base.mirror.h.f().A(new j5.e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$topClick$1() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$topClick$2() {
    }

    public static void loadCardShowConfig() {
        mShowCard = SpUtil.getBoolean(net.easyconn.carman.common.base.x.a(), KEY_SHOW_CARD, false);
    }

    public static void setShowCard(boolean z6) {
        mShowCard = z6;
        SpUtil.put(net.easyconn.carman.common.base.x.a(), KEY_SHOW_CARD, Boolean.valueOf(z6));
    }

    public static void topClick() {
        Activity activityO = net.easyconn.carman.b.n().o();
        if (activityO == null) {
            return;
        }
        Runnable runnable = new Runnable() { // from class: net.easyconn.carman.mirror.x
            @Override // java.lang.Runnable
            public final void run() {
                MirrorManagerAppCard.lambda$topClick$0();
            }
        };
        OpenAndSafeDriveAppState.getInstance().openSafe(activityO, new Runnable() { // from class: net.easyconn.carman.mirror.y
            @Override // java.lang.Runnable
            public final void run() {
                MirrorManagerAppCard.lambda$topClick$1();
            }
        }, runnable, new Runnable() { // from class: net.easyconn.carman.mirror.z
            @Override // java.lang.Runnable
            public final void run() {
                MirrorManagerAppCard.lambda$topClick$2();
            }
        }, 7);
    }

    @Override // net.easyconn.carman.common.view.IMirrorCard
    public i2.c getCardType() {
        return i2.c.MANAGER_APP;
    }

    @Override // net.easyconn.carman.common.view.IMirrorCard
    public String getRecordedString() {
        return "blank";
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
        imageView.setImageResource(net.easyconn.carman.theme.dark.R.drawable.theme_ivi_cardhome_ic_manager_app);
        this.vIcon.setOnClickListener(new a());
        TextView textView = (TextView) findViewById(R.id.tv_title);
        this.vTitle = textView;
        textView.setText(net.easyconn.carman.common.R.string.phone_app_manager);
    }
}
