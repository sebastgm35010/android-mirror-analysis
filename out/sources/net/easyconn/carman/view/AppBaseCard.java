package net.easyconn.carman.view;

import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Objects;
import net.easyconn.carman.thirdapp.entity.AppInfo;

/* JADX INFO: loaded from: classes8.dex */
public class AppBaseCard extends FrameLayout implements u3.c {
    protected AppInfo appInfo;

    public AppBaseCard(@NonNull Context context) {
        super(context);
    }

    public void bottomLeftClick() {
    }

    public void bottomRightClick() {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.appInfo, ((AppBaseCard) obj).appInfo);
    }

    @Override // u3.b
    public i2.c getIHomeType() {
        return i2.c.APP;
    }

    public String getPackageName() {
        AppInfo appInfo = this.appInfo;
        return appInfo == null ? "blank" : appInfo.getPackage_name();
    }

    @Override // u3.c
    public float getViewHeight() {
        return TypedValue.applyDimension(1, 110.0f, getResources().getDisplayMetrics());
    }

    public int hashCode() {
        return Objects.hash(this.appInfo);
    }

    public void onDestroy() {
    }

    public void onRefresh() {
    }

    @Override // u3.c
    public void onResume() {
    }

    public void setData(AppInfo appInfo) {
        this.appInfo = appInfo;
    }

    @Override // android.view.View
    public String toString() {
        return "AppBaseCard{appInfo=" + this.appInfo + '}';
    }

    public void topClick() {
    }

    public AppBaseCard(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public AppBaseCard(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
    }
}
