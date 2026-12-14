package net.easyconn.carman.thirdapp.adapter;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageManager;
import android.view.View;
import android.widget.BaseAdapter;
import android.widget.GridView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.List;
import net.easyconn.carman.common.base.BaseActivity;
import net.easyconn.carman.thirdapp.entity.AppInfo;

/* JADX INFO: loaded from: classes8.dex */
public abstract class AppListShowingBaseAdapter extends BaseAdapter {
    public static final String TAG = "AppListShowingBaseAdapter";
    protected List<AppInfo> mAppList;
    Context mContext;
    GridView mGridView;
    protected PackageManager mPackageManager;
    int mSelectPosition;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f57504a;

        public void a(boolean z6) {
            this.f57504a = z6;
        }
    }

    public AppListShowingBaseAdapter(@NonNull Activity activity, List<AppInfo> list, GridView gridView) {
        this.mContext = activity;
        this.mAppList = list;
        this.mGridView = gridView;
        this.mPackageManager = activity.getPackageManager();
    }

    private void setItemChecked(int i7) {
        this.mGridView.smoothScrollToPositionFromTop(i7, 0);
        this.mSelectPosition = i7;
        notifyDataSetChanged();
    }

    @Nullable
    public String getBroadcastContent(int i7) {
        AppInfo appInfo;
        if (this.mAppList.isEmpty() || (appInfo = this.mAppList.get(i7)) == null) {
            return null;
        }
        return appInfo.getName();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.mAppList.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i7) {
        return this.mAppList.get(i7);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i7) {
        return i7;
    }

    @Nullable
    public View getItemView(int i7) {
        int firstVisiblePosition = this.mGridView.getFirstVisiblePosition();
        int lastVisiblePosition = this.mGridView.getLastVisiblePosition();
        if (i7 < firstVisiblePosition || i7 > lastVisiblePosition) {
            return null;
        }
        return this.mGridView.getChildAt(Math.abs(i7 - firstVisiblePosition));
    }

    public int getSelectPosition() {
        return this.mSelectPosition;
    }

    public void selectDefaultItem() {
        Context context = this.mContext;
        if (context != null && (context instanceof BaseActivity)) {
            if (((BaseActivity) context).l0()) {
                this.mSelectPosition = 0;
            } else {
                this.mSelectPosition = -1;
            }
        }
        setItemChecked(this.mSelectPosition);
    }

    public void selectDownItem() {
        if (this.mSelectPosition < this.mAppList.size() - 1) {
            setItemChecked(this.mSelectPosition + 1);
        } else {
            setItemChecked(this.mAppList.size() - 1);
        }
    }

    public void selectUpItem() {
        int i7 = this.mSelectPosition;
        if (i7 > 0) {
            setItemChecked(i7 - 1);
        } else {
            setItemChecked(0);
        }
    }
}
