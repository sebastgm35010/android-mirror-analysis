package net.easyconn.carman.permission;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Locale;
import net.easyconn.carman.PermissionRequestActivity;
import net.easyconn.carman.common.base.o0;
import net.easyconn.carman.utils.AppInfoUtil;
import net.easyconn.carman.utils.DialogTips;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.PermissionCheck;
import net.easyconn.carman.utils.ScreenBrightnessUtils;
import net.easyconn.carman.utils.ScreenUtils;
import net.easyconn.carman.utils.SpUtil;

/* JADX INFO: loaded from: classes7.dex */
public class FloatPermissionView extends ConstraintLayout implements o, ScreenBrightnessUtils.OnScreenStateUpdateListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TextView f56401b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final RecyclerView f56402f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final ArrayList f56403g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private int f56404h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private e f56405i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private final PermissionEmptyView f56406j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private boolean f56407k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private final Handler f56408l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private final net.easyconn.carman.b.AbstractC0272b f56409m0;

    class a extends Handler {
        a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what == 1) {
                FloatPermissionView.this.initDisplay();
            }
        }
    }

    class b extends net.easyconn.carman.b.AbstractC0272b {
        b() {
        }

        @Override // net.easyconn.carman.b.AbstractC0272b
        public void onActivityStart(Activity activity) {
            if (FloatPermissionView.this.w()) {
                FloatPermissionView.this.f56408l0.removeMessages(1);
                FloatPermissionView.this.f56408l0.sendEmptyMessageDelayed(1, 200L);
            }
        }

        @Override // net.easyconn.carman.b.AbstractC0272b
        public void onActivityStop(Activity activity, int i7) {
            if (FloatPermissionView.this.w()) {
                FloatPermissionView.this.f56408l0.removeMessages(1);
                FloatPermissionView.this.f56408l0.sendEmptyMessageDelayed(1, 200L);
            }
        }
    }

    class c extends RecyclerView.ItemDecoration {
        c() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
            super.getItemOffsets(rect, view, recyclerView, state);
            if (((RecyclerView.LayoutParams) view.getLayoutParams()).getViewLayoutPosition() == FloatPermissionView.this.f56403g0.size()) {
                rect.bottom = ScreenUtils.dp2px(FloatPermissionView.this.getContext(), 12);
            } else {
                rect.bottom = 0;
            }
        }
    }

    private static class d extends RecyclerView.ViewHolder {
        public d(View view) {
            super(view);
        }

        protected void a() {
        }
    }

    private class e extends RecyclerView.Adapter {
        private e() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(d dVar, int i7) {
            if (i7 == 0) {
                dVar.a();
            } else {
                if (i7 >= FloatPermissionView.this.f56403g0.size() + 1 || !(dVar instanceof f)) {
                    return;
                }
                ((f) dVar).c((net.easyconn.carman.permission.e) FloatPermissionView.this.f56403g0.get(i7 - 1));
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public d onCreateViewHolder(ViewGroup viewGroup, int i7) {
            if (i7 == 1) {
                return new g(LayoutInflater.from(FloatPermissionView.this.getContext()).inflate(net.easyconn.carman.ec.R.layout.item_float_mirror_head, viewGroup, false));
            }
            FloatPermissionView floatPermissionView = FloatPermissionView.this;
            return floatPermissionView.new f(LayoutInflater.from(floatPermissionView.getContext()).inflate(net.easyconn.carman.ec.R.layout.item_float_mirror_pemission, viewGroup, false));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return FloatPermissionView.this.f56403g0.size() + 1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemViewType(int i7) {
            return i7 == 0 ? 1 : 2;
        }

        /* synthetic */ e(FloatPermissionView floatPermissionView, a aVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    class f extends d {

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        private final TextView f56414f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        private final TextView f56415g0;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        private final LinearLayout f56416h0;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        private final TextView f56417i0;

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        private final ImageView f56418j0;

        /* JADX INFO: renamed from: k0, reason: collision with root package name */
        private ImageView f56419k0;

        class a extends net.easyconn.carman.common.view.f {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ FloatPermissionView f56421b;

            a(FloatPermissionView floatPermissionView) {
                this.f56421b = floatPermissionView;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static /* synthetic */ void b(boolean z6) {
                L.d("FloatPermissionView", "checkEasyConnPermissions: " + z6);
                if (z6) {
                    o0.z().C0(true);
                }
            }

            @Override // net.easyconn.carman.common.view.f
            public void onSingleClick(View view) {
                if (o0.z().T() || !FloatPermissionView.this.w()) {
                    return;
                }
                DialogTips dialogTips = new DialogTips();
                dialogTips.setShowLandScape(true);
                dialogTips.setShowSafeDrive(true);
                dialogTips.setShowToMirror(true);
                dialogTips.setShowPostNotificationBar(true);
                dialogTips.setShowOperateOnPhone(12);
                dialogTips.setSwitchFront(false);
                PermissionCheck.checkEasyConnPermissions(dialogTips, new PermissionCheck.RequestResultListener() { // from class: net.easyconn.carman.permission.n
                    @Override // net.easyconn.carman.utils.PermissionCheck.RequestResultListener
                    public final void onResult(boolean z6) {
                        FloatPermissionView.f.a.b(z6);
                    }
                });
            }
        }

        public f(View view) {
            super(view);
            this.f56414f0 = (TextView) view.findViewById(net.easyconn.carman.ec.R.id.tv_permission_name);
            this.f56415g0 = (TextView) view.findViewById(net.easyconn.carman.ec.R.id.tv_permission_desc);
            this.f56418j0 = (ImageView) view.findViewById(net.easyconn.carman.ec.R.id.iv_permission_icon);
            LinearLayout linearLayout = (LinearLayout) view.findViewById(net.easyconn.carman.ec.R.id.ll_retry);
            this.f56416h0 = linearLayout;
            this.f56417i0 = (TextView) view.findViewById(net.easyconn.carman.ec.R.id.tv_request_permission);
            this.f56419k0 = (ImageView) view.findViewById(net.easyconn.carman.ec.R.id.iv_icon);
            linearLayout.setOnClickListener(new a(FloatPermissionView.this));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void c(net.easyconn.carman.permission.e eVar) {
            this.f56416h0.setVisibility((FloatPermissionView.this.f56407k0 && getBindingAdapterPosition() == FloatPermissionView.this.f56404h0) ? 0 : 8);
            this.f56415g0.setVisibility(getBindingAdapterPosition() == FloatPermissionView.this.f56404h0 ? 0 : 8);
            boolean zQ = net.easyconn.carman.b.n().q();
            boolean z6 = SpUtil.getBoolean(FloatPermissionView.this.getContext(), eVar.q(), false);
            if (eVar.t()) {
                this.f56418j0.setImageResource(eVar.l());
            } else if (!eVar.s() && z6) {
                this.f56418j0.setImageResource(eVar.l());
            } else {
                this.f56418j0.setImageResource(eVar.k());
            }
            this.f56414f0.setText(eVar.o());
            this.f56419k0.setImageResource(eVar.u() == 20 ? net.easyconn.carman.ec.R.drawable.theme_ivi_purview_ic_screenshot : net.easyconn.carman.ec.R.drawable.theme_ivi_purview_ic_suspension);
            if (!zQ) {
                this.f56415g0.setText(String.format(Locale.getDefault(), FloatPermissionView.this.getContext().getString(net.easyconn.carman.common.R.string.please_open_app_and_go_setting), (String) AppInfoUtil.getSelfAppName(FloatPermissionView.this.getContext())));
            } else if (eVar.t() || z6) {
                this.f56415g0.setText(eVar.i());
            } else {
                this.f56415g0.setText(eVar.g());
            }
            String strR = eVar.r();
            if (!TextUtils.isEmpty(strR) && !eVar.t() && !z6) {
                this.f56415g0.setText(String.format("%s  (%s)", this.f56415g0.getText(), strR));
            }
            d();
        }

        private void d() {
            this.itemView.setBackgroundResource(net.easyconn.carman.common.R.drawable.bg_item_float_permission);
            this.f56414f0.setTextColor(FloatPermissionView.this.getContext().getResources().getColor(net.easyconn.carman.theme.dark.R.color.c_t1));
            this.f56415g0.setTextColor(FloatPermissionView.this.getContext().getResources().getColor(net.easyconn.carman.theme.dark.R.color.c_t5));
            this.f56416h0.setBackgroundResource(net.easyconn.carman.common.R.drawable.theme_bg_radius_5_button);
            this.f56417i0.setTextColor(FloatPermissionView.this.getContext().getResources().getColor(net.easyconn.carman.theme.dark.R.color.c_t3));
        }
    }

    private static class g extends d {

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        TextView f56423f0;

        public g(View view) {
            super(view);
            this.f56423f0 = (TextView) view.findViewById(net.easyconn.carman.ec.R.id.tv_title);
        }

        @Override // net.easyconn.carman.permission.FloatPermissionView.d
        protected void a() {
            this.f56423f0.setTextColor(net.easyconn.carman.common.base.x.a().getResources().getColor(net.easyconn.carman.theme.dark.R.color.c_t1));
        }
    }

    public FloatPermissionView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initDisplay() {
        if (ScreenBrightnessUtils.isScreenOffOrLocked()) {
            this.f56406j0.setVisibility(0);
            this.f56406j0.setEmptyType(2);
        } else if (net.easyconn.carman.b.n().q() || !w()) {
            this.f56406j0.setVisibility(8);
        } else {
            this.f56406j0.setVisibility(0);
            this.f56406j0.setEmptyType(1);
        }
    }

    private void initView() {
        this.f56402f0.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        e eVar = new e(this, null);
        this.f56405i0 = eVar;
        this.f56402f0.setAdapter(eVar);
        this.f56402f0.addItemDecoration(new c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean w() {
        return !(net.easyconn.carman.b.n().p() instanceof PermissionRequestActivity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x() {
        this.f56405i0.notifyItemChanged(this.f56404h0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y() {
        this.f56405i0.notifyItemChanged(this.f56404h0);
        this.f56406j0.setVisibility(8);
    }

    @Override // net.easyconn.carman.permission.o
    public void onSwitchPosition() {
    }

    @Override // net.easyconn.carman.permission.o
    public void setAgainRequest(boolean z6) {
        this.f56407k0 = z6;
    }

    @Override // net.easyconn.carman.permission.o
    public void setCurrentDisplayImg(int i7) {
        int i8 = i7 + 1;
        this.f56404h0 = i8;
        if (i8 < this.f56405i0.getItemCount()) {
            net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.permission.l
                @Override // java.lang.Runnable
                public final void run() {
                    this.f56447b.x();
                }
            });
        }
        this.f56408l0.removeMessages(1);
        this.f56408l0.sendEmptyMessage(1);
    }

    @Override // net.easyconn.carman.permission.o
    public void setResources(ArrayList<net.easyconn.carman.permission.e> arrayList) {
        if (!this.f56403g0.equals(arrayList)) {
            this.f56407k0 = false;
        }
        this.f56403g0.clear();
        this.f56403g0.addAll(arrayList);
        L.d("FloatPermissionView", " permissions size: " + arrayList.size() + ", isAgainRequest = " + this.f56407k0);
        this.f56402f0.setAdapter(this.f56405i0);
    }

    @Override // net.easyconn.carman.permission.o
    public void updateFrontDisplayTips() {
        net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.permission.m
            @Override // java.lang.Runnable
            public final void run() {
                this.f56448b.y();
            }
        });
    }

    @Override // net.easyconn.carman.utils.ScreenBrightnessUtils.OnScreenStateUpdateListener
    public void whenScreenOff() {
        this.f56408l0.removeMessages(1);
        this.f56408l0.sendEmptyMessageDelayed(1, 200L);
    }

    @Override // net.easyconn.carman.utils.ScreenBrightnessUtils.OnScreenStateUpdateListener
    public void whenScreenUserPresent() {
        this.f56408l0.removeMessages(1);
        this.f56408l0.sendEmptyMessageDelayed(1, 200L);
    }

    public FloatPermissionView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f56403g0 = new ArrayList();
        this.f56404h0 = 1;
        this.f56407k0 = false;
        this.f56408l0 = new a(Looper.getMainLooper());
        b bVar = new b();
        this.f56409m0 = bVar;
        View.inflate(context, net.easyconn.carman.ec.R.layout.view_float_mirror_permission, this);
        this.f56401b = (TextView) findViewById(net.easyconn.carman.ec.R.id.tv_title);
        this.f56402f0 = (RecyclerView) findViewById(net.easyconn.carman.ec.R.id.rcv_content);
        this.f56406j0 = (PermissionEmptyView) findViewById(net.easyconn.carman.ec.R.id.view_empty);
        initView();
        initDisplay();
        ScreenBrightnessUtils.addScreenListener(this);
        net.easyconn.carman.b.n().m(bVar);
        setBackgroundColor(getContext().getResources().getColor(net.easyconn.carman.theme.dark.R.color.c_nav_mask_bg));
    }
}
