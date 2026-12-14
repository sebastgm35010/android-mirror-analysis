package net.easyconn.carman;

import android.app.Activity;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import net.easyconn.carman.adapter.PermissionAdapter;
import net.easyconn.carman.common.base.BaseFragment;
import net.easyconn.carman.common.base.BaseProjectableActivity;
import net.easyconn.carman.common.base.mirror.MirrorDialog;
import net.easyconn.carman.common.base.mirror.MirrorPermissionDialog;
import net.easyconn.carman.utils.ActivityResultApi;
import net.easyconn.carman.utils.AppInfoUtil;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.OutlineProvider;
import net.easyconn.carman.utils.TranslucentStatusUtil;
import net.easyconn.carman.widge.CustomDividerItemDecoration;

/* JADX INFO: loaded from: classes7.dex */
public class PermissionFragment extends BaseFragment {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private TextView f53714f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private TextView f53715g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private TextView f53716h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private ImageView f53717i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private List f53718j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private RecyclerView f53719k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private PermissionAdapter f53720l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private MirrorPermissionDialog f53721m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private boolean f53722n0 = true;

    private void S() {
        for (PermissionAdapter.a aVar : this.f53718j0) {
            if (((net.easyconn.carman.permission.e) aVar.f53838d.get(0)).f() == net.easyconn.carman.permission.e.a.STATE_GRANT) {
                this.f53718j0.remove(aVar);
            }
        }
    }

    private void T(View view) {
        this.f53719k0 = (RecyclerView) view.findViewById(net.easyconn.carman.ec.R.id.rc_permission_list);
        this.f53714f0 = (TextView) view.findViewById(net.easyconn.carman.ec.R.id.tv_start);
        this.f53718j0 = new CopyOnWriteArrayList();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        ArrayList arrayList8 = new ArrayList();
        arrayList.add(net.easyconn.carman.permission.f.d(getContext(), 6));
        arrayList2.add(net.easyconn.carman.permission.f.d(getContext(), 8));
        arrayList3.add((net.easyconn.carman.permission.d) net.easyconn.carman.permission.f.d(getContext(), 17));
        arrayList4.add((net.easyconn.carman.permission.g) net.easyconn.carman.permission.f.d(getContext(), 18));
        arrayList5.add(net.easyconn.carman.permission.f.d(getContext(), 9));
        arrayList6.add(net.easyconn.carman.permission.f.d(getContext(), 2));
        arrayList7.add((net.easyconn.carman.permission.b) net.easyconn.carman.permission.f.d(getContext(), 23));
        arrayList8.add(net.easyconn.carman.permission.f.d(getContext(), 14));
        this.f53718j0.add(new PermissionAdapter.a(net.easyconn.carman.theme.dark.R.drawable.theme_ivi_virhome_purview_ic_position, getContext().getString(net.easyconn.carman.common.R.string.pxsj_permission_location), getContext().getString(net.easyconn.carman.common.R.string.pxsj_permission_location_notify), false, arrayList));
        this.f53718j0.add(new PermissionAdapter.a(net.easyconn.carman.theme.dark.R.drawable.theme_ivi_virhome_purview_ic_backend, getContext().getString(net.easyconn.carman.common.R.string.pxsj_permission_location_bg), getContext().getString(net.easyconn.carman.common.R.string.pxsj_permission_location_bg_notify), false, arrayList2));
        String str = (String) AppInfoUtil.getSelfAppName(getContext());
        this.f53718j0.add(new PermissionAdapter.a(net.easyconn.carman.theme.dark.R.drawable.theme_ivi_virhome_purview_ic_float, getContext().getString(net.easyconn.carman.common.R.string.permission_content_float_view), String.format(getString(net.easyconn.carman.common.R.string.permission_setting_text_float_window_on_car_2), str, str), false, arrayList3));
        this.f53718j0.add(new PermissionAdapter.a(net.easyconn.carman.theme.dark.R.drawable.theme_ivi_virhome_purview_ic_notification, getContext().getString(net.easyconn.carman.common.R.string.permission_content_notify), getContext().getString(net.easyconn.carman.common.R.string.pxsj_permission_notify), false, arrayList4));
        this.f53718j0.add(new PermissionAdapter.a(net.easyconn.carman.theme.dark.R.drawable.theme_ivi_virhome_purview_ic_camera, getContext().getString(net.easyconn.carman.common.R.string.permission_camera_tittle_onPhone), getContext().getString(net.easyconn.carman.common.R.string.pxsj_permission_carme_notify), false, arrayList5));
        this.f53718j0.add(new PermissionAdapter.a(net.easyconn.carman.theme.dark.R.drawable.theme_ivi_virhome_purview_ic_micro, getContext().getString(net.easyconn.carman.common.R.string.pxsj_permission_autdio), getContext().getString(net.easyconn.carman.common.R.string.pxsj_permission_autdio_notify), false, arrayList6));
        this.f53718j0.add(new PermissionAdapter.a(net.easyconn.carman.theme.dark.R.drawable.theme_ivi_virhome_purview_ic_battery, getContext().getString(net.easyconn.carman.common.R.string.pxsj_permission_metty), getContext().getString(net.easyconn.carman.common.R.string.pxsj_permission_metty_notify), false, arrayList7));
        this.f53718j0.add(new PermissionAdapter.a(net.easyconn.carman.theme.dark.R.drawable.theme_ivi_virhome_purview_ic_phone, getContext().getString(net.easyconn.carman.common.R.string.pxsj_permission_phone), getContext().getString(net.easyconn.carman.common.R.string.pxsj_permission_phone_notify), false, arrayList8));
        S();
        this.f53719k0.addItemDecoration(new CustomDividerItemDecoration(this.f53718j0.size()));
        this.f53719k0.setItemAnimator(null);
        RecyclerView recyclerView = this.f53719k0;
        PermissionAdapter permissionAdapter = new PermissionAdapter(this.f53718j0, new u3.f() { // from class: net.easyconn.carman.n1
            @Override // u3.f
            public final void a() {
                this.f56361a.U();
            }
        });
        this.f53720l0 = permissionAdapter;
        recyclerView.setAdapter(permissionAdapter);
        this.f53714f0.setEnabled(ActivityResultApi.isAllPermissionGranted(net.easyconn.carman.common.base.x.a()));
        this.f53714f0.setOnClickListener(new View.OnClickListener() { // from class: net.easyconn.carman.o1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f56375b.V(view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void U() {
        if (ActivityResultApi.isAllPermissionGranted(net.easyconn.carman.common.base.x.a()) && this.f53722n0) {
            this.f53722n0 = false;
            this.f53714f0.setEnabled(true);
            net.easyconn.carman.common.base.mirror.v.l(net.easyconn.carman.common.R.string.pxsj_permission_success);
            finish();
            net.easyconn.carman.mirror.vm.k.a(h2.a.VM2_PERMISSION_END);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void V(View view) {
        if (ActivityResultApi.isAllPermissionGranted(net.easyconn.carman.common.base.x.a())) {
            finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void W() {
        if (this.f53720l0 != null) {
            for (PermissionAdapter.a aVar : this.f53718j0) {
                boolean z6 = false;
                if (((net.easyconn.carman.permission.e) aVar.f53838d.get(0)).f() == net.easyconn.carman.permission.e.a.STATE_GRANT) {
                    z6 = true;
                }
                aVar.f53837c = z6;
                L.d("PermissionActivity", "mIsGranted:" + aVar.f53837c);
            }
            this.f53720l0.notifyDataSetChanged();
            this.f53720l0.d();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void X(View view) {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void Y(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Z(int i7) {
        finish();
    }

    @Override // net.easyconn.carman.common.base.BaseFragment
    public String getSelfTag() {
        return "PermissionActivity";
    }

    @Override // net.easyconn.carman.common.base.BaseFragment
    public boolean onBackPressed() {
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(net.easyconn.carman.ec.R.layout.activity_permission, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        L.d("PermissionActivity", "onDestroy: " + this);
        MirrorPermissionDialog mirrorPermissionDialog = this.f53721m0;
        if (mirrorPermissionDialog != null) {
            mirrorPermissionDialog.dismiss();
            this.f53721m0 = null;
        }
    }

    @Override // net.easyconn.carman.common.base.BaseFragment
    public void onPXCConnectStateChange(boolean z6) {
        super.onPXCConnectStateChange(z6);
        if (z6) {
            return;
        }
        finish();
    }

    @Override // net.easyconn.carman.common.base.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        L.d("PermissionActivity", "onResume()");
        this.f53714f0.postDelayed(new Runnable() { // from class: net.easyconn.carman.m1
            @Override // java.lang.Runnable
            public final void run() {
                this.f55563b.W();
            }
        }, 500L);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onCreate(bundle);
        L.d("PermissionActivity", "onCreate: " + bundle);
        net.easyconn.carman.mirror.vm.k.a(h2.a.VM2_PERMISSION_START);
        if (bundle != null) {
            finish();
        }
        Activity activity = this.mActivity;
        if (activity instanceof BaseProjectableActivity) {
            ((BaseProjectableActivity) activity).z();
        }
        l2.z.e();
        this.f53715g0 = (TextView) view.findViewById(net.easyconn.carman.ec.R.id.tv_title);
        this.f53716h0 = (TextView) view.findViewById(net.easyconn.carman.ec.R.id.tv_cont_1);
        ImageView imageView = (ImageView) view.findViewById(net.easyconn.carman.ec.R.id.im_close);
        this.f53717i0 = imageView;
        imageView.setOnClickListener(new View.OnClickListener() { // from class: net.easyconn.carman.j1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f55532b.X(view2);
            }
        });
        ViewGroup viewGroup = (ViewGroup) view.findViewById(net.easyconn.carman.ec.R.id.ct_root);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(getContext().getColor(net.easyconn.carman.theme.dark.R.color.P_Pop_Bg2));
        float dimension = getResources().getDimension(net.easyconn.carman.theme.dark.R.dimen.t_s7);
        gradientDrawable.setCornerRadii(new float[]{dimension, dimension, dimension, dimension, 0.0f, 0.0f, 0.0f, 0.0f});
        viewGroup.setBackground(gradientDrawable);
        TranslucentStatusUtil.applyStatusBarPadding(view.findViewById(net.easyconn.carman.ec.R.id.main));
        this.f53715g0.setTextColor(getContext().getColor(net.easyconn.carman.theme.dark.R.color.P_Text_main));
        this.f53716h0.setTextColor(getContext().getColor(net.easyconn.carman.theme.dark.R.color.P_Text_main));
        ImageView imageView2 = (ImageView) view.findViewById(net.easyconn.carman.ec.R.id.iv_bg_logo);
        OutlineProvider.clipRoundRect(imageView2, getResources().getDimension(net.easyconn.carman.theme.dark.R.dimen.t_s7));
        view.findViewById(net.easyconn.carman.ec.R.id.main).setOnClickListener(new View.OnClickListener() { // from class: net.easyconn.carman.k1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                PermissionFragment.Y(view2);
            }
        });
        imageView2.setImageDrawable(getContext().getDrawable(net.easyconn.carman.theme.dark.R.drawable.theme_ivi_virphone_img_popbg));
        this.f53717i0.setImageDrawable(getContext().getDrawable(net.easyconn.carman.theme.dark.R.drawable.theme_ivi_virphone_ic_popclose));
        T(view);
        MirrorPermissionDialog mirrorPermissionDialog = (MirrorPermissionDialog) net.easyconn.carman.common.base.mirror.d.a(MirrorPermissionDialog.class);
        this.f53721m0 = mirrorPermissionDialog;
        if (mirrorPermissionDialog != null) {
            mirrorPermissionDialog.setTitle(net.easyconn.carman.common.R.string.pxsj_permission);
            this.f53721m0.setTitle2(String.format(getContext().getString(net.easyconn.carman.common.R.string.pxsj_permisision_dialog_notify), (String) AppInfoUtil.getSelfAppName(net.easyconn.carman.common.base.x.a())));
            this.f53721m0.setCanceledOnTouchOutside(false);
            this.f53721m0.show();
            this.f53721m0.setOnDismissListener(new MirrorDialog.b() { // from class: net.easyconn.carman.l1
                @Override // net.easyconn.carman.common.base.mirror.MirrorDialog.b
                public final void a(int i7) {
                    this.f55537a.Z(i7);
                }
            });
        }
    }
}
