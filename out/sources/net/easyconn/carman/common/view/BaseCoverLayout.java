package net.easyconn.carman.common.view;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Pair;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import net.easyconn.carman.common.base.y0;

/* JADX INFO: loaded from: classes7.dex */
public abstract class BaseCoverLayout extends FrameLayout implements y0 {
    public static final String ADD_COVER_FROM_CARD_VIEW = "cardView";
    public static final String ADD_COVER_FROM_GOOGLE_NAVI_START = "google navi start";
    public static final String ADD_COVER_FROM_HIDE_INPUT = "hide input";
    public static final String ADD_COVER_FROM_HIDE_SAFE_DIVER_DIALOG = "hide safe driver dialog";
    public static final String ADD_COVER_FROM_HUID = "HUID";
    public static final String ADD_COVER_FROM_NAVI_STATE = "navi state";
    public static final String ADD_COVER_FROM_ON_CREATE = "onCreate";
    public static final String ADD_COVER_FROM_PXC_CONNECT = "pxc connect";
    public static final String ADD_COVER_FROM_SWITCH_VIEW = "switchView";
    public static final int PAGE_DANGER_PERMISSION = 6;
    public static final int PAGE_LOGIN = 0;
    public static final int PAGE_NONE = -1;
    public static final int PAGE_OTA_MANAGER = 2;
    public static final int PAGE_PERSONAL_CENTER = 1;
    public static final int PAGE_TALKIE_JOIN = 3;
    public static final int PAGE_TRUE_MIRROR = 5;
    public static final int PAGE_WECHAT_PERMISSION = 4;
    public static final String SHOWING_PAGE = "show_page";

    @Retention(RetentionPolicy.SOURCE)
    public @interface CoverTransientState {
    }

    public enum a {
        PAGE_COVER,
        PAGE_INPUT,
        PAGE_SAFE_DRIVER,
        PAGE_DIALOG,
        PAGE_PAY_LAYOUT,
        PAGE_NORMAL_LAYOUT,
        PAGE_MAP_VIEW,
        PAGE_VIRTUAL_MAP
    }

    public BaseCoverLayout(@NonNull Context context) {
        super(context);
    }

    public abstract void addCoverView(@NonNull CoverStateView coverStateView);

    public abstract void addToCover(String str);

    public abstract void addToInput(i2.a aVar);

    public abstract a getTopPageType();

    @Nullable
    public abstract CoverStateView getTopView();

    public abstract void hideCoverByTag(@NonNull String str);

    public abstract boolean isShowing();

    public abstract CoverStateView newCoverLayout(a aVar);

    @Override // net.easyconn.carman.common.base.y0
    public abstract /* synthetic */ boolean onBackPressed();

    public abstract void onEasyConnect(boolean z6);

    public abstract void onHide();

    public abstract boolean popTop();

    public abstract void sendDatas(ArrayList<Pair<String, String>> arrayList);

    public abstract void showSoftInput();

    public BaseCoverLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public BaseCoverLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
    }
}
