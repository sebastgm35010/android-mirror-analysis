package net.easyconn.carman.adapter;

import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import com.google.android.material.imageview.ShapeableImageView;
import com.google.android.material.shape.ShapeAppearanceModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.easyconn.carman.common.base.mirror.v;
import net.easyconn.carman.common.base.x;
import net.easyconn.carman.theme.dark.R;
import net.easyconn.carman.thirdapp.entity.AppInfo;
import net.easyconn.carman.utils.AppIconCacheContainer;
import net.easyconn.carman.utils.AppIconLoadListener;
import net.easyconn.carman.utils.DimenUtil;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class ManagerAppPagerItemAdapter extends BaseAdapter {
    private static final String TAG = "ManagerAppPagerItemAdapter";

    @NonNull
    private final List<j5.a.C0227a> data;
    private final List<List<j5.a.C0227a>> mPageAppList;
    private final ShapeAppearanceModel model = new ShapeAppearanceModel.Builder().setAllCorners(0, DimenUtil.getDimensionPixelSize(x.a(), R.dimen.r_6)).build();

    class a extends net.easyconn.carman.common.view.f {
        a() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
        }
    }

    class b implements AppIconLoadListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ d f53813a;

        b(d dVar) {
            this.f53813a = dVar;
        }

        @Override // net.easyconn.carman.utils.AppIconLoadListener
        public void onAppIconLoad(Bitmap bitmap) {
            this.f53813a.f53818a.setImageBitmap(bitmap);
        }
    }

    class c extends net.easyconn.carman.common.view.f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ d f53815b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        final /* synthetic */ j5.a.C0227a f53816f0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(int i7, d dVar, j5.a.C0227a c0227a) {
            super(i7);
            this.f53815b = dVar;
            this.f53816f0 = c0227a;
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            boolean z6 = !this.f53815b.f53819b.isChecked();
            if (z6) {
                ManagerAppPagerItemAdapter managerAppPagerItemAdapter = ManagerAppPagerItemAdapter.this;
                if (managerAppPagerItemAdapter.getTotalSize(managerAppPagerItemAdapter.getAddAppInfoList(), ManagerAppPagerItemAdapter.this.getRemoveAppInfoList()) >= 50) {
                    v.e(net.easyconn.carman.common.R.string.app_max_add_hint);
                    return;
                }
            }
            this.f53815b.f53819b.setChecked(z6);
            this.f53816f0.f48549d = Boolean.valueOf(z6);
        }
    }

    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ShapeableImageView f53818a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        CheckBox f53819b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        View f53820c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        TextView f53821d;

        private d() {
        }

        /* synthetic */ d(a aVar) {
            this();
        }
    }

    public ManagerAppPagerItemAdapter(@NonNull List<j5.a.C0227a> list, List<List<j5.a.C0227a>> list2) {
        this.data = list;
        this.mPageAppList = list2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    public ArrayList<AppInfo> getAddAppInfoList() {
        Boolean bool;
        ArrayList<AppInfo> arrayList = new ArrayList<>();
        Iterator<List<j5.a.C0227a>> it = this.mPageAppList.iterator();
        while (it.hasNext()) {
            for (j5.a.C0227a c0227a : it.next()) {
                if (!c0227a.f48548c && (bool = c0227a.f48549d) != null && bool.booleanValue()) {
                    arrayList.add(c0227a.f48547b);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    public List<AppInfo> getRemoveAppInfoList() {
        Boolean bool;
        ArrayList arrayList = new ArrayList();
        Iterator<List<j5.a.C0227a>> it = this.mPageAppList.iterator();
        while (it.hasNext()) {
            for (j5.a.C0227a c0227a : it.next()) {
                if (c0227a.f48548c && (bool = c0227a.f48549d) != null && !bool.booleanValue()) {
                    arrayList.add(c0227a.f48547b);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getTotalSize(@NonNull List<AppInfo> list, @NonNull List<AppInfo> list2) {
        int size = list.size();
        int size2 = list2.size();
        int size3 = g5.f.D().y().size();
        int i7 = (size + size3) - size2;
        L.d(TAG, String.format("getTotalSize() addSize:%s removeSize:%s currentSize:%s totalSize:%s", Integer.valueOf(size), Integer.valueOf(size2), Integer.valueOf(size3), Integer.valueOf(i7)));
        return i7 - 1;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.data.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i7) {
        return this.data.get(i7);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i7) {
        return i7;
    }

    @Override // android.widget.Adapter
    public View getView(int i7, View view, ViewGroup viewGroup) {
        d dVar;
        if (view == null) {
            view = LayoutInflater.from(viewGroup.getContext()).inflate(net.easyconn.carman.ec.R.layout.view_item_manager_app, viewGroup, false);
            dVar = new d(null);
            dVar.f53818a = (ShapeableImageView) view.findViewById(net.easyconn.carman.ec.R.id.iv_icon);
            dVar.f53819b = (CheckBox) view.findViewById(net.easyconn.carman.ec.R.id.cb_selected);
            dVar.f53820c = view.findViewById(net.easyconn.carman.ec.R.id.v_click);
            dVar.f53821d = (TextView) view.findViewById(net.easyconn.carman.ec.R.id.tv_title);
            view.setTag(dVar);
        } else {
            dVar = (d) view.getTag();
        }
        j5.a.C0227a c0227a = this.data.get(i7);
        if (c0227a.f48546a == 2 && c0227a.f48547b == null) {
            dVar.f53821d.setText(net.easyconn.carman.common.R.string.app_land_setting);
            dVar.f53821d.setTextColor(ContextCompat.getColor(viewGroup.getContext(), R.color.c_t1));
            dVar.f53818a.setImageResource(R.drawable.theme_ivi_app_ic_setting_orientation_selector);
            dVar.f53818a.setShapeAppearanceModel(this.model);
            dVar.f53819b.setVisibility(8);
            dVar.f53818a.setOnClickListener(new a());
        } else {
            dVar.f53821d.setText(c0227a.f48547b.getName());
            dVar.f53821d.setTextColor(ContextCompat.getColor(viewGroup.getContext(), R.color.c_t1));
            dVar.f53818a.setShapeAppearanceModel(this.model);
            dVar.f53819b.setVisibility(0);
            dVar.f53819b.setBackground(ContextCompat.getDrawable(viewGroup.getContext(), R.drawable.theme_ivi_third_ic_install_delete));
            Boolean bool = c0227a.f48549d;
            if (bool == null) {
                dVar.f53819b.setChecked(c0227a.f48548c);
            } else {
                dVar.f53819b.setChecked(bool.booleanValue());
            }
            AppIconCacheContainer.getInstance().getLocalAppIconWithBitmap(viewGroup.getContext(), c0227a.f48547b.getPackage_name(), (AppIconLoadListener) new b(dVar), false, (String) null);
            dVar.f53820c.setOnClickListener(new c(0, dVar, c0227a));
        }
        return view;
    }
}
