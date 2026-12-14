package net.easyconn.carman.thirdapp.ui.fragment;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;
import net.easyconn.carman.common.base.BaseActivity;
import net.easyconn.carman.common.base.BaseFragment;
import net.easyconn.carman.common.dialog.ExitAutoDialog;
import net.easyconn.carman.common.dialog.StandardDialog;
import net.easyconn.carman.common.entity.AutoApp;
import net.easyconn.carman.common.view.OnItemSingleClickListener;
import net.easyconn.carman.j;
import net.easyconn.carman.theme.dark.R;
import net.easyconn.carman.utils.AppIconCacheContainer;
import net.easyconn.carman.utils.GsonUtils;
import net.easyconn.carman.utils.SpUtil;

/* JADX INFO: loaded from: classes8.dex */
public class AutoListFragment extends BaseFragment {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private ImageView f57583f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private GridView f57584g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private List f57585h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private TextView f57586i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private g f57587j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private AutoApp f57588k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private String f57589l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private boolean f57590m0 = false;

    class a extends OnItemSingleClickListener {
        a(int i7) {
            super(i7);
        }

        @Override // net.easyconn.carman.common.view.OnItemSingleClickListener
        public void onItemSingleClick(AdapterView adapterView, View view, int i7, long j7) {
            AutoApp autoApp = (AutoApp) AutoListFragment.this.f57585h0.get(i7);
            if (AutoListFragment.this.f57588k0 != null) {
                if (AutoListFragment.this.f57588k0.getAppPackage().equalsIgnoreCase(autoApp.getAppPackage())) {
                    AutoListFragment.this.f57588k0 = null;
                } else {
                    AutoListFragment.this.f57588k0 = autoApp;
                }
                AutoListFragment.this.f57587j0.a(AutoListFragment.this.f57588k0 == null ? "" : AutoListFragment.this.f57588k0.getAppPackage());
                AutoListFragment.this.f57587j0.notifyDataSetChanged();
            } else {
                AutoListFragment.this.f57588k0 = autoApp;
                AutoListFragment.this.f57587j0.a(AutoListFragment.this.f57588k0.getAppPackage());
                AutoListFragment.this.f57587j0.notifyDataSetChanged();
            }
            AutoListFragment.this.f57586i0.setTextColor(AutoListFragment.this.getResources().getColor(R.color.all_text_blue));
        }
    }

    class b extends StandardDialog.d {
        b() {
        }

        @Override // net.easyconn.carman.common.dialog.StandardDialog.d
        public void a() {
        }

        @Override // net.easyconn.carman.common.dialog.StandardDialog.d
        public void d() {
            if (((BaseFragment) AutoListFragment.this).mActivity == null || !(((BaseFragment) AutoListFragment.this).mActivity instanceof BaseActivity)) {
                return;
            }
            ((BaseActivity) ((BaseFragment) AutoListFragment.this).mActivity).D0(true);
        }
    }

    class c extends net.easyconn.carman.common.view.f {
        c() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            AutoListFragment.this.e0();
        }
    }

    class d extends net.easyconn.carman.common.view.f {
        d() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            if (AutoListFragment.this.f57586i0.getCurrentTextColor() != AutoListFragment.this.getResources().getColor(R.color.all_text_blue)) {
                return;
            }
            if (AutoListFragment.this.f57588k0 != null) {
                String json = GsonUtils.toJson(AutoListFragment.this.f57588k0);
                if (!TextUtils.isEmpty(json)) {
                    SpUtil.put(((BaseFragment) AutoListFragment.this).mActivity, "sp_auto_package_json", json);
                }
            } else {
                SpUtil.put(((BaseFragment) AutoListFragment.this).mActivity, "sp_auto_package_json", "");
            }
            if (((BaseFragment) AutoListFragment.this).mActivity instanceof BaseActivity) {
                ((BaseActivity) ((BaseFragment) AutoListFragment.this).mActivity).V();
                ((BaseActivity) ((BaseFragment) AutoListFragment.this).mActivity).D0(true);
            }
        }
    }

    class e implements k5.h.a {

        class a implements Runnable {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ List f57596b;

            a(List list) {
                this.f57596b = list;
            }

            @Override // java.lang.Runnable
            public void run() {
                AutoListFragment.this.f57585h0.addAll(this.f57596b);
                AutoListFragment.this.f57587j0.notifyDataSetChanged();
            }
        }

        e() {
        }

        @Override // k5.h.a
        public void a(List list) {
            ((BaseFragment) AutoListFragment.this).mActivity.runOnUiThread(new a(list));
        }
    }

    public static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        TextView f57598a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ImageView f57599b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        ImageView f57600c;
    }

    private class g extends BaseAdapter {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f57601b;

        public g() {
        }

        public void a(String str) {
            this.f57601b = str;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return AutoListFragment.this.f57585h0.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i7) {
            return Integer.valueOf(i7);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i7) {
            return i7;
        }

        @Override // android.widget.Adapter
        public View getView(int i7, View view, ViewGroup viewGroup) {
            f fVar;
            if (view == null) {
                view = LayoutInflater.from(((BaseFragment) AutoListFragment.this).mActivity).inflate(net.easyconn.carman.thirdapp.R.layout.auto_app_select_app_list_item, viewGroup, false);
                fVar = new f();
                fVar.f57598a = (TextView) view.findViewById(net.easyconn.carman.thirdapp.R.id.tv_app_name);
                fVar.f57599b = (ImageView) view.findViewById(net.easyconn.carman.thirdapp.R.id.iv_app_icon);
                fVar.f57600c = (ImageView) view.findViewById(net.easyconn.carman.thirdapp.R.id.iv_app_select);
                view.setTag(fVar);
            } else {
                fVar = (f) view.getTag();
            }
            AutoApp autoApp = (AutoApp) AutoListFragment.this.f57585h0.get(i7);
            fVar.f57598a.setText(autoApp.getAppName());
            fVar.f57599b.setImageDrawable(AppIconCacheContainer.getAppIconDrawable(((BaseFragment) AutoListFragment.this).mActivity, autoApp.getAppPackage()));
            if (TextUtils.isEmpty(this.f57601b) || !this.f57601b.equals(autoApp.getAppPackage())) {
                fVar.f57600c.setVisibility(4);
            } else {
                fVar.f57600c.setVisibility(0);
            }
            return view;
        }
    }

    private class h implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private k5.h.a f57603b;

        public h(k5.h.a aVar) {
            this.f57603b = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            k5.h.a().b(((BaseFragment) AutoListFragment.this).mActivity, this.f57603b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e0() {
        if (!TextUtils.isEmpty(this.f57589l0)) {
            AutoApp autoApp = this.f57588k0;
            if (autoApp == null || !autoApp.getAppPackage().equals(this.f57589l0)) {
                this.f57590m0 = true;
            } else {
                this.f57590m0 = false;
            }
        } else if (this.f57588k0 != null) {
            this.f57590m0 = true;
        } else {
            this.f57590m0 = false;
        }
        if (this.f57590m0) {
            f0();
            return;
        }
        Activity activity = this.mActivity;
        if (activity == null || !(activity instanceof BaseActivity)) {
            return;
        }
        ((BaseActivity) activity).D0(true);
    }

    private void f0() {
        ExitAutoDialog exitAutoDialog = (ExitAutoDialog) net.easyconn.carman.common.dialog.c.a(ExitAutoDialog.class);
        if (exitAutoDialog != null) {
            exitAutoDialog.setContent(net.easyconn.carman.common.R.string.auto_dialog_content);
            exitAutoDialog.setEnterText(net.easyconn.carman.common.R.string.auto_dialog_ok);
            exitAutoDialog.setCancelText(net.easyconn.carman.common.R.string.auto_dialog_cancel);
            exitAutoDialog.show();
            exitAutoDialog.setActionListener(new b());
        }
    }

    private void initData() {
        this.f57585h0 = new ArrayList();
        g gVar = new g();
        this.f57587j0 = gVar;
        this.f57584g0.setAdapter((ListAdapter) gVar);
        this.f57584g0.setOnItemClickListener(new a(0));
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("packageName");
            this.f57589l0 = string;
            String string2 = arguments.getString("appName");
            if (TextUtils.isEmpty(string)) {
                return;
            }
            this.f57588k0 = new AutoApp(string2, string);
            this.f57587j0.a(string);
        }
    }

    private void initView(View view) {
        this.f57583f0 = (ImageView) view.findViewById(net.easyconn.carman.thirdapp.R.id.iv_back);
        this.f57584g0 = (GridView) view.findViewById(net.easyconn.carman.thirdapp.R.id.gv_app_list);
        this.f57586i0 = (TextView) view.findViewById(net.easyconn.carman.thirdapp.R.id.tv_select);
        this.f57583f0.setOnClickListener(new c());
        this.f57586i0.setOnClickListener(new d());
        j.i().f(new h(new e()));
    }

    @Override // net.easyconn.carman.common.base.BaseFragment
    public String getSelfTag() {
        return "AutoListFragment";
    }

    @Override // net.easyconn.carman.common.base.BaseFragment
    public boolean onBackPressed() {
        e0();
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(net.easyconn.carman.thirdapp.R.layout.auto_app_app_list, viewGroup, false);
        initView(viewInflate);
        initData();
        return viewInflate;
    }
}
