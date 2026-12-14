package net.easyconn.carman.thirdapp.adapter;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.Glide;
import java.util.List;
import net.easyconn.carman.thirdapp.R;
import net.easyconn.carman.thirdapp.entity.AppInfo;
import net.easyconn.carman.utils.AppIconCacheContainer;

/* JADX INFO: loaded from: classes8.dex */
public class LocalListAdapter extends AppListShowingBaseAdapter {

    class a extends AppListShowingBaseAdapter.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ImageView f57506b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        TextView f57507c;

        a() {
        }
    }

    public LocalListAdapter(Activity activity, List<AppInfo> list, GridView gridView) {
        super(activity, list, gridView);
    }

    private void showSystemAppView(@NonNull a aVar, @NonNull AppInfo appInfo) {
        aVar.f57507c.setText(appInfo.getName());
        Glide.with(this.mContext).load(AppIconCacheContainer.getInstance().getAppIconBitmap(this.mContext, appInfo.getPackage_name())).into(aVar.f57506b);
    }

    @Override // android.widget.Adapter
    @Nullable
    public View getView(int i7, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = LayoutInflater.from(this.mContext).inflate(R.layout.third_app_select_app_list_item, viewGroup, false);
            a aVar = new a();
            aVar.f57506b = (ImageView) view.findViewById(R.id.iv_app_icon);
            aVar.f57507c = (TextView) view.findViewById(R.id.tv_app_name);
            view.findViewById(R.id.vp_progress).setVisibility(8);
            view.setTag(aVar);
        }
        AppInfo appInfo = this.mAppList.get(i7);
        a aVar2 = (a) view.getTag();
        if (i7 == this.mSelectPosition) {
            view.setBackgroundResource(R.drawable.third_app_list_checked_item_bg);
            aVar2.a(true);
        } else {
            view.setBackgroundResource(R.drawable.third_app_list_item_selector);
            aVar2.a(false);
        }
        showSystemAppView(aVar2, appInfo);
        return view;
    }
}
