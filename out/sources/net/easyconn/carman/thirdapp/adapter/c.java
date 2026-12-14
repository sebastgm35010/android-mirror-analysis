package net.easyconn.carman.thirdapp.adapter;

import android.app.Activity;
import android.content.Context;
import android.util.SparseArray;
import android.view.DragEvent;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import g5.i;
import net.easyconn.carman.theme.dark.R;
import net.easyconn.carman.thirdapp.entity.AppInfo;
import net.easyconn.carman.thirdapp.ui.help.ThirdAppPageHelper;
import net.easyconn.carman.thirdapp.ui.view.GridAppView;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.OpenAndSafeDriveAppState;

/* JADX INFO: loaded from: classes8.dex */
class c extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    ImageView f57528f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    ImageView f57529g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    TextView f57530h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    CheckBox f57531i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    TextView f57532j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    RelativeLayout f57533k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private Context f57534l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private ThirdAppPageHelper f57535m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private f5.a f57536n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private g5.f.b f57537o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private SparseArray f57538p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private View.OnDragListener f57539q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private View.OnLongClickListener f57540r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private net.easyconn.carman.common.view.f f57541s0;

    class a implements View.OnLongClickListener {
        a() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            if (c.this.f57537o0 == null && c.this.f57535m0 == null) {
                return false;
            }
            if (!c.this.f57537o0.b()) {
                c.this.f57537o0.d(true);
                c.this.f57535m0.e(1);
                view.performHapticFeedback(0, 2);
                return true;
            }
            AppInfo appInfo = (AppInfo) c.this.f57538p0.get(c.this.getAdapterPosition());
            if (!appInfo.getPackage_name().equals("blank")) {
                net.easyconn.carman.thirdapp.ui.view.a aVar = new net.easyconn.carman.thirdapp.ui.view.a(view);
                c.this.f57537o0.f(true);
                c.this.f57537o0.e(appInfo.getPosition());
                view.startDragAndDrop(null, aVar, null, 0);
            }
            return false;
        }
    }

    class b extends net.easyconn.carman.common.view.f {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void f(AppInfo appInfo) {
            appInfo.setIs_landscape_srceen(appInfo.getIs_landscape_srceen() == 2 ? 1 : 2);
            h(appInfo);
            i.a().c(appInfo, appInfo.getIs_landscape_srceen());
        }

        private void d(AppInfo appInfo) {
            final int position = appInfo.getPosition();
            g5.f.D().b0(position, appInfo, new g5.f.e() { // from class: net.easyconn.carman.thirdapp.adapter.e
                @Override // g5.f.e
                public final void a() {
                    this.f57546a.e(position);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void e(int i7) {
            c.this.f57536n0.c(i7);
        }

        private void g(final AppInfo appInfo) {
            if (appInfo == null) {
                return;
            }
            OpenAndSafeDriveAppState.getInstance().changeLandscape((Activity) c.this.f57534l0, appInfo.getIs_landscape_srceen() == 2, null, new Runnable() { // from class: net.easyconn.carman.thirdapp.adapter.d
                @Override // java.lang.Runnable
                public final void run() {
                    this.f57544b.f(appInfo);
                }
            });
        }

        private void h(AppInfo appInfo) {
            if (c.this.f57537o0 == null || appInfo == null) {
                return;
            }
            if (appInfo.getPackage_name().equals("blank") || !c.this.f57537o0.b()) {
                c.this.f57533k0.setVisibility(8);
                return;
            }
            c.this.f57533k0.setVisibility(0);
            if (appInfo.getIs_landscape_srceen() == 2) {
                c.this.f57531i0.setChecked(true);
                c cVar = c.this;
                cVar.f57532j0.setTextColor(cVar.f57534l0.getResources().getColor(R.color.text_blue));
                c.this.f57531i0.setBackgroundResource(R.drawable.checkbox_checked);
                return;
            }
            c.this.f57531i0.setChecked(false);
            c cVar2 = c.this;
            cVar2.f57532j0.setTextColor(cVar2.f57534l0.getResources().getColor(R.color.white));
            c.this.f57531i0.setBackgroundResource(R.drawable.checkbox_normal);
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            if (c.this.f57537o0 != null) {
                AppInfo appInfo = (AppInfo) c.this.f57538p0.get(c.this.getAdapterPosition());
                if (!c.this.f57537o0.b()) {
                    if ("blank".equals(appInfo.getPackage_name())) {
                        c.this.f57536n0.b(c.this.getAdapterPosition());
                        return;
                    } else {
                        c.this.f57536n0.d(1, appInfo);
                        return;
                    }
                }
                c cVar = c.this;
                if (view == cVar.f57533k0) {
                    g(appInfo);
                } else if (view == cVar.f57529g0) {
                    d(appInfo);
                } else {
                    cVar.f57537o0.d(false);
                    c.this.f57535m0.e(0);
                }
            }
        }
    }

    public c(Context context, View view, ThirdAppPageHelper thirdAppPageHelper, f5.a aVar, SparseArray sparseArray) {
        super(view);
        this.f57539q0 = new View.OnDragListener() { // from class: net.easyconn.carman.thirdapp.adapter.a
            @Override // android.view.View.OnDragListener
            public final boolean onDrag(View view2, DragEvent dragEvent) {
                return this.f57524b.j(view2, dragEvent);
            }
        };
        this.f57540r0 = new a();
        this.f57541s0 = new b();
        if (view instanceof GridAppView) {
            this.f57534l0 = context;
            this.f57535m0 = thirdAppPageHelper;
            this.f57536n0 = aVar;
            this.f57538p0 = sparseArray;
            this.f57537o0 = g5.f.D().C();
            GridAppView gridAppView = (GridAppView) view;
            this.f57528f0 = gridAppView.getIv_app_icon();
            this.f57529g0 = gridAppView.getIv_delete_app();
            this.f57530h0 = gridAppView.getTv_app_name();
            this.f57531i0 = gridAppView.getCb_screen();
            this.f57532j0 = gridAppView.getTv_desc();
            this.f57533k0 = gridAppView.getRl_center2();
            h();
        }
    }

    private void h() {
        this.f57533k0.setOnClickListener(this.f57541s0);
        this.f57529g0.setOnClickListener(this.f57541s0);
        this.itemView.setOnClickListener(this.f57541s0);
        this.itemView.setOnLongClickListener(this.f57540r0);
        this.itemView.setOnDragListener(this.f57539q0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i(int i7, int i8) {
        this.f57535m0.o(i7, i8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean j(View view, DragEvent dragEvent) {
        final int iA;
        final int i7;
        L.d("AppRecycleViewHolder", "onDrag: event" + dragEvent.getAction());
        int action = dragEvent.getAction();
        if (action != 1) {
            if (action == 3) {
                this.f57535m0.x();
                if (view.getTag() != null && (i7 = Integer.parseInt((String) view.getTag())) != (iA = this.f57537o0.a()) && i7 != g5.f.D().y().size() - 1) {
                    g5.f.D().d0(iA, i7, new g5.f.l() { // from class: net.easyconn.carman.thirdapp.adapter.b
                        @Override // g5.f.l
                        public final void a() {
                            this.f57525a.i(iA, i7);
                        }
                    });
                }
                this.f57537o0.f(false);
            }
        } else if (this.f57537o0 != null && view.getTag() != null && this.f57537o0.c() && this.f57537o0.a() == Integer.parseInt((String) view.getTag())) {
            this.f57535m0.g(this.itemView);
        }
        return true;
    }
}
