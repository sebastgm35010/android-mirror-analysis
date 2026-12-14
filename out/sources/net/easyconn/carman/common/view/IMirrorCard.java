package net.easyconn.carman.common.view;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.HashMap;
import net.easyconn.carman.common.stats.field.NewMotion;
import net.easyconn.carman.i1;
import net.easyconn.carman.utils.DrivingModeUtils;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.OverSeaHelper;

/* JADX INFO: loaded from: classes7.dex */
public abstract class IMirrorCard extends FrameLayout {
    public IMirrorCard(@NonNull Context context) {
        this(context, null);
    }

    public void checkDrivingMode() {
        i2.c cardType = getCardType();
        if (cardType != i2.c.APP && cardType != i2.c.GOOGLE_MAP) {
            setCardClickable(true);
            return;
        }
        if (getContext() instanceof Activity) {
            setCardClickable(true);
            return;
        }
        ArrayList canControlAndThrowing = OverSeaHelper.getInstance().getCanControlAndThrowing(getContext());
        if (DrivingModeUtils.getDrivingMode(getContext()) != h4.f.a.OPen) {
            setCardClickable(true);
        } else if (canControlAndThrowing == null || !canControlAndThrowing.contains(getRecordedString())) {
            setCardClickable(false);
        } else {
            setCardClickable(true);
        }
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof IMirrorCard) && getCardType() != null) {
            IMirrorCard iMirrorCard = (IMirrorCard) obj;
            if (iMirrorCard.getCardType() != null && getCardType() == iMirrorCard.getCardType()) {
                if (getCardType() == i2.c.APP) {
                    return getRecordedString().equals(iMirrorCard.getRecordedString());
                }
                return true;
            }
        }
        return false;
    }

    public abstract i2.c getCardType();

    public String getRecordedString() {
        i2.c cardType = getCardType();
        if (cardType == null) {
            L.e("IMirrorCard", "error getCardType = null");
            cardType = i2.c.NONE;
        }
        return cardType.g();
    }

    public void onCreate() {
        L.d("IMirrorCard", " new instance " + toString());
    }

    @CallSuper
    public void onDestroy() {
        L.d("IMirrorCard", "onDestroy " + toString());
    }

    public void onResume() {
    }

    protected void setCardClickable(boolean z6) {
    }

    public void uploadStats(String str) {
        String str2;
        HashMap map = new HashMap();
        String str3 = getContext() instanceof Activity ? "not-connect" : "connect";
        if (TextUtils.isEmpty(str)) {
            str = getCardType().g();
        }
        map.put(str3, str);
        if (y3.b.g() && y3.b.f()) {
            str2 = "vip-mapbox-spotify";
        } else if (y3.b.f()) {
            str2 = "vip-mapbox";
        } else {
            str2 = y3.b.g() ? "vip-spotify" : "vip-none";
        }
        map.put(str2, str);
        i1.onAction(NewMotion.APP_FUNCTION_CARD_USE.value, map);
    }

    public IMirrorCard(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public IMirrorCard(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        onCreate();
    }

    public static void uploadStats(Context context, @NonNull String str) {
        String str2;
        HashMap map = new HashMap();
        map.put(context instanceof Activity ? "not-connect" : "connect", str);
        if (y3.b.g() && y3.b.f()) {
            str2 = "vip-mapbox-spotify";
        } else if (y3.b.f()) {
            str2 = "vip-mapbox";
        } else if (y3.b.g()) {
            str2 = "vip-spotify";
        } else {
            str2 = "vip-none";
        }
        map.put(str2, str);
        i1.onAction(NewMotion.APP_FUNCTION_CARD_USE.value, map);
    }
}
