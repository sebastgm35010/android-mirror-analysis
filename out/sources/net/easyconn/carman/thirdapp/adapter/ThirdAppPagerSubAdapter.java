package net.easyconn.carman.thirdapp.adapter;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.List;
import net.easyconn.carman.common.R;
import net.easyconn.carman.common.base.mirror.v;
import net.easyconn.carman.j;
import net.easyconn.carman.utils.AppIconCacheContainer;

/* JADX INFO: loaded from: classes8.dex */
public class ThirdAppPagerSubAdapter extends BaseAdapter {
    private final List<j5.a.C0227a> mAppInfoList;
    private final ThirdAppPagerAdapter.a mViewCallback;

    class a extends net.easyconn.carman.common.view.f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b f57512b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        final /* synthetic */ j5.a.C0227a f57513f0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(int i7, b bVar, j5.a.C0227a c0227a) {
            super(i7);
            this.f57512b = bVar;
            this.f57513f0 = c0227a;
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            boolean z6 = !this.f57512b.f57516b.isChecked();
            if (z6 && ThirdAppPagerSubAdapter.this.mViewCallback.c()) {
                v.e(R.string.app_max_add_hint);
                return;
            }
            this.f57512b.f57516b.setChecked(z6);
            this.f57513f0.f48549d = Boolean.valueOf(z6);
            ThirdAppPagerSubAdapter.this.mViewCallback.d(z6);
            this.f57513f0.f48551f = z6 ? 2 : 1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ImageView f57515a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        CheckBox f57516b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        View f57517c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        TextView f57518d;

        private b() {
        }

        /* synthetic */ b(a aVar) {
            this();
        }
    }

    public ThirdAppPagerSubAdapter(List<j5.a.C0227a> list, ThirdAppPagerAdapter.a aVar) {
        this.mAppInfoList = list;
        this.mViewCallback = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getView$0(Drawable drawable, b bVar) {
        if (drawable != null) {
            bVar.f57515a.setImageDrawable(drawable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getView$1(Context context, String str, final b bVar) {
        final Drawable appIconDrawable = AppIconCacheContainer.getAppIconDrawable(context, str);
        j.p(new Runnable() { // from class: net.easyconn.carman.thirdapp.adapter.g
            @Override // java.lang.Runnable
            public final void run() {
                ThirdAppPagerSubAdapter.lambda$getView$0(appIconDrawable, bVar);
            }
        });
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List<j5.a.C0227a> list = this.mAppInfoList;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i7) {
        return this.mAppInfoList.get(i7);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i7) {
        return i7;
    }

    @Override // android.widget.Adapter
    public View getView(int i7, View view, ViewGroup viewGroup) {
        View viewInflate;
        final b bVar;
        final Context context = viewGroup.getContext();
        if (view == null) {
            bVar = new b(null);
            viewInflate = LayoutInflater.from(context).inflate(net.easyconn.carman.thirdapp.R.layout.view_manager_app_item, viewGroup, false);
            bVar.f57515a = (ImageView) viewInflate.findViewById(net.easyconn.carman.thirdapp.R.id.iv_app_icon);
            bVar.f57516b = (CheckBox) viewInflate.findViewById(net.easyconn.carman.thirdapp.R.id.cb_selected);
            bVar.f57517c = viewInflate.findViewById(net.easyconn.carman.thirdapp.R.id.v_click);
            bVar.f57518d = (TextView) viewInflate.findViewById(net.easyconn.carman.thirdapp.R.id.tv_app_name);
            viewInflate.setTag(bVar);
        } else {
            viewInflate = view;
            bVar = (b) view.getTag();
        }
        j5.a.C0227a c0227a = this.mAppInfoList.get(i7);
        if (c0227a.f48547b != null) {
            if (c0227a.f48552g) {
                bVar.f57516b.setBackgroundResource(net.easyconn.carman.theme.dark.R.drawable.theme_ivi_third_ic_orientation);
                if (c0227a.f48551f == 2) {
                    bVar.f57516b.setChecked(true);
                } else {
                    bVar.f57516b.setChecked(c0227a.f48547b.getIs_landscape_srceen() == 2);
                }
            } else {
                bVar.f57516b.setBackgroundResource(net.easyconn.carman.theme.dark.R.drawable.theme_ivi_third_ic_select);
                if (c0227a.f48549d.booleanValue()) {
                    bVar.f57516b.setChecked(true);
                } else {
                    bVar.f57516b.setChecked(c0227a.f48548c);
                }
            }
            final String package_name = c0227a.f48547b.getPackage_name();
            j.s(new Runnable() { // from class: net.easyconn.carman.thirdapp.adapter.f
                @Override // java.lang.Runnable
                public final void run() {
                    ThirdAppPagerSubAdapter.lambda$getView$1(context, package_name, bVar);
                }
            });
            bVar.f57518d.setText(c0227a.f48547b.getName());
            bVar.f57518d.setTextColor(context.getResources().getColor(net.easyconn.carman.theme.dark.R.color.c_t1));
        }
        a aVar = new a(0, bVar, c0227a);
        bVar.f57517c.setOnClickListener(aVar);
        bVar.f57518d.setOnClickListener(aVar);
        return viewInflate;
    }
}
