package net.easyconn.carman.thirdapp.adapter;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.RotateAnimation;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import net.easyconn.carman.common.base.x;
import net.easyconn.carman.theme.dark.R;
import net.easyconn.carman.thirdapp.entity.AppChangeData;
import net.easyconn.carman.thirdapp.entity.AppInfo;
import net.easyconn.carman.thirdapp.ui.help.ThirdAppPageHelper;
import net.easyconn.carman.thirdapp.ui.view.GridAppView;
import net.easyconn.carman.utils.AppIconCacheContainer;

/* JADX INFO: loaded from: classes8.dex */
public class ThirdAppRecycleAdapter extends RecyclerView.Adapter<c> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f57519b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private SparseArray f57520c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private f5.a f57521d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private g5.f.b f57522e = g5.f.D().C();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ThirdAppPageHelper f57523f;

    public ThirdAppRecycleAdapter(Context context, SparseArray sparseArray, ThirdAppPageHelper thirdAppPageHelper, f5.a aVar) {
        this.f57519b = context;
        this.f57520c = sparseArray;
        this.f57521d = aVar;
        this.f57523f = thirdAppPageHelper;
    }

    private void d(c cVar, AppInfo appInfo) {
        if (this.f57522e != null) {
            if ("blank".equals(appInfo.getPackage_name())) {
                cVar.f57529g0.clearAnimation();
                cVar.f57529g0.setVisibility(8);
            } else if (this.f57522e.b()) {
                cVar.f57529g0.setVisibility(0);
                i(cVar.f57529g0);
            } else {
                cVar.f57529g0.clearAnimation();
                cVar.f57529g0.setVisibility(8);
            }
        }
    }

    private void e(c cVar, AppInfo appInfo) {
        if (appInfo.getPackage_name().equals("blank")) {
            cVar.f57528f0.setVisibility(0);
            return;
        }
        cVar.f57528f0.setImageBitmap(AppIconCacheContainer.getInstance().getAppIconBitmap(x.a(), appInfo.getPackage_name()));
    }

    private void f(c cVar, AppInfo appInfo) {
        if (this.f57522e != null) {
            if (appInfo.getPackage_name().equals("blank")) {
                cVar.f57530h0.setVisibility(0);
                cVar.f57530h0.setTextColor(this.f57519b.getResources().getColor(R.color.c_t2));
                cVar.f57530h0.setText(j(this.f57519b.getResources().getString(net.easyconn.carman.thirdapp.R.string.third_app_add_app)));
            } else {
                if (this.f57522e.b()) {
                    cVar.f57530h0.setVisibility(8);
                    return;
                }
                cVar.f57530h0.setVisibility(0);
                cVar.f57530h0.setTextColor(this.f57519b.getResources().getColor(R.color.c_t3));
                cVar.f57530h0.setText(j(appInfo.getName()));
            }
        }
    }

    private void g(c cVar, AppInfo appInfo) {
        if (this.f57522e != null) {
            if (appInfo.getPackage_name().equals("blank") || !this.f57522e.b()) {
                cVar.f57533k0.setVisibility(8);
            } else {
                h(cVar, appInfo);
            }
        }
    }

    private void h(c cVar, AppInfo appInfo) {
        if (cVar == null || appInfo == null) {
            return;
        }
        cVar.f57533k0.setVisibility(0);
        if (appInfo.getIs_landscape_srceen() == 2) {
            cVar.f57531i0.setChecked(true);
            cVar.f57532j0.setTextColor(this.f57519b.getResources().getColor(R.color.text_blue));
            cVar.f57531i0.setBackgroundResource(R.drawable.checkbox_checked);
        } else {
            cVar.f57531i0.setChecked(false);
            cVar.f57532j0.setTextColor(this.f57519b.getResources().getColor(R.color.white));
            cVar.f57531i0.setBackgroundResource(R.drawable.checkbox_normal);
        }
    }

    private void i(View view) {
        RotateAnimation rotateAnimation = new RotateAnimation(-2.0f, 2.0f);
        rotateAnimation.setDuration(100L);
        rotateAnimation.setRepeatCount(-1);
        rotateAnimation.setRepeatMode(2);
        view.startAnimation(rotateAnimation);
    }

    private String j(String str) {
        return !TextUtils.isEmpty(str) ? str.replaceAll("\\s", "") : "";
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(c cVar, int i7) {
        View view = cVar.itemView;
        if (view instanceof GridAppView) {
            ((GridAppView) view).setPosition(i7);
        }
        AppInfo appInfo = (AppInfo) this.f57520c.get(i7);
        if (appInfo != null && appInfo.getPackage_name() != null) {
            e(cVar, appInfo);
            f(cVar, appInfo);
            g(cVar, appInfo);
            d(cVar, appInfo);
        }
        cVar.itemView.setBackgroundResource(net.easyconn.carman.common.R.drawable.home_view_base_bg);
        if (appInfo != null) {
            cVar.itemView.setTag(String.valueOf(appInfo.getPosition()));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(c cVar, int i7, List list) {
        if (list == null || list.size() != 1) {
            super.onBindViewHolder(cVar, i7, list);
            return;
        }
        AppChangeData appChangeData = (AppChangeData) list.get(0);
        AppInfo appInfo = (AppInfo) this.f57520c.get(i7);
        if ("blank".equals(appInfo.getPackage_name())) {
            return;
        }
        if (1 == appChangeData.getChangeType()) {
            cVar.f57529g0.setVisibility(0);
            i(cVar.f57529g0);
            cVar.f57530h0.setVisibility(8);
            h(cVar, appInfo);
            return;
        }
        cVar.f57529g0.clearAnimation();
        cVar.f57529g0.setVisibility(8);
        cVar.f57533k0.setVisibility(8);
        cVar.f57530h0.setVisibility(0);
        cVar.f57530h0.setTextColor(this.f57519b.getResources().getColor(R.color.c_t3));
        cVar.f57530h0.setText(j(appInfo.getName()));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public c onCreateViewHolder(ViewGroup viewGroup, int i7) {
        return new c(this.f57519b, new GridAppView(this.f57519b), this.f57523f, this.f57521d, this.f57520c);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f57520c.size();
    }
}
