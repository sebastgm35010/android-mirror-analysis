package net.easyconn.carman.phone;

import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import c4.d;
import e4.g;
import java.util.ArrayList;
import java.util.List;
import net.easyconn.carman.common.base.BaseActivity;
import net.easyconn.carman.phone.adapter.PhoneCallLogAdapter;
import net.easyconn.carman.phone.model.CallLogUnit;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public final class PhoneCallLogFragment extends PhoneBaseFragment implements d {

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private static final String f56512s0 = "PhoneCallLogFragment";

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private ListView f56513g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private ProgressBar f56514h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private c4.a f56515i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private PhoneCallLogAdapter f56516j0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private ArrayList f56518l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private TextView f56519m0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private ContentResolver f56523q0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private int f56517k0 = 0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private boolean f56520n0 = false;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private boolean f56521o0 = false;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private Handler f56522p0 = new a();

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private ContentObserver f56524r0 = new b(null);

    class a extends Handler {
        a() {
        }

        @Override // android.os.Handler
        public void dispatchMessage(Message message) {
            View view;
            if (message.what == 0 && (view = (View) message.obj) != null) {
                view.setPressed(false);
            }
        }
    }

    class b extends ContentObserver {
        b(Handler handler) {
            super(handler);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z6, Uri uri) {
            super.onChange(z6);
            L.i(PhoneCallLogFragment.f56512s0, "onChange");
            if (PhoneCallLogFragment.this.getActivity() != null) {
                b4.a.l().n(PhoneCallLogFragment.this.getActivity());
            }
        }
    }

    class c implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CallLogUnit f56527b;

        c(CallLogUnit callLogUnit) {
            this.f56527b = callLogUnit;
        }

        @Override // java.lang.Runnable
        public void run() {
            g.e(PhoneCallLogFragment.this.f56511f0, this.f56527b.getName(), this.f56527b.g());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void S() {
        L.i(f56512s0, "calllogUpdate");
        if (getActivity() != null) {
            b4.a.l().n(getActivity());
        }
    }

    @Override // c4.d
    public void F() {
        if (isAdded()) {
            Q();
            U(null);
            W();
        }
    }

    @Override // net.easyconn.carman.phone.PhoneBaseFragment
    public void M(int i7) {
        int i8;
        CallLogUnit callLogUnit;
        ArrayList arrayList = this.f56518l0;
        if (arrayList == null || arrayList.size() <= 0 || (i8 = (this.f56517k0 * 4) + i7) >= this.f56518l0.size() || (callLogUnit = (CallLogUnit) this.f56518l0.get(i8)) == null) {
            return;
        }
        View viewFindViewWithTag = this.f56513g0.findViewWithTag(Integer.valueOf(i8));
        if (viewFindViewWithTag != null) {
            viewFindViewWithTag.setPressed(true);
            Message messageObtainMessage = this.f56522p0.obtainMessage();
            messageObtainMessage.what = 0;
            messageObtainMessage.obj = viewFindViewWithTag;
            this.f56522p0.sendMessageDelayed(messageObtainMessage, 200L);
        }
        R(callLogUnit);
    }

    @Override // net.easyconn.carman.phone.PhoneBaseFragment
    public int N() {
        return R.layout.view_phone_calllog;
    }

    public void Q() {
        if (this.f56514h0.getVisibility() == 0) {
            this.f56514h0.setVisibility(8);
        }
        if (this.f56519m0.getVisibility() == 0) {
            this.f56519m0.setVisibility(8);
        }
    }

    public void R(CallLogUnit callLogUnit) {
        if (TextUtils.isEmpty(callLogUnit.g()) || "-1".equals(callLogUnit.g())) {
            return;
        }
        ((BaseActivity) this.f56511f0).runOnUiThread(new c(callLogUnit));
    }

    public void T() {
        PhoneCallLogAdapter phoneCallLogAdapter = new PhoneCallLogAdapter(this.f56511f0, this.f56518l0);
        this.f56516j0 = phoneCallLogAdapter;
        this.f56513g0.setAdapter((ListAdapter) phoneCallLogAdapter);
    }

    public void U(List list) {
        L.i(f56512s0, "-----setAdapter------");
        if (list == null || list.size() == 0) {
            return;
        }
        this.f56518l0.clear();
        this.f56518l0.addAll(list);
        T();
    }

    public void V(c4.a aVar) {
        this.f56515i0 = aVar;
    }

    public void W() {
        if (this.f56519m0.getVisibility() == 8) {
            this.f56519m0.setVisibility(0);
        }
        if (isAdded()) {
            this.f56519m0.setText(getString(net.easyconn.carman.common.R.string.phone_no_calllog));
        }
    }

    public ListView getListView() {
        return this.f56513g0;
    }

    @Override // net.easyconn.carman.common.base.BaseFragment
    public String getSelfTag() {
        return "PhoneCallLogFragment";
    }

    public void initData() {
        b4.a.l().q(this);
        b4.a.l().n(getActivity());
        Context context = this.f56511f0;
        if (context != null) {
            this.f56523q0 = context.getContentResolver();
        }
        g.q(new g.c() { // from class: z3.a
            @Override // e4.g.c
            public final void a() {
                this.f60886a.S();
            }
        });
    }

    @Override // net.easyconn.carman.phone.PhoneBaseFragment
    public void initView(View view) {
        L.i(f56512s0, "initView" + System.currentTimeMillis());
        this.f56513g0 = (ListView) view.findViewById(R.id.lv_call_log);
        this.f56514h0 = (ProgressBar) view.findViewById(R.id.pb_phone_calllog);
        this.f56519m0 = (TextView) view.findViewById(R.id.tv_no_calllog);
        this.f56518l0 = new ArrayList();
        initData();
    }

    @Override // c4.d
    public void j(CallLogUnit callLogUnit) {
    }

    @Override // net.easyconn.carman.common.base.BaseFragment
    public boolean onBackPressed() {
        return false;
    }

    @Override // c4.d
    public void x(List list) {
        L.i(f56512s0, "size=========" + list.size());
        if (isAdded()) {
            Q();
            U(list);
            c4.a aVar = this.f56515i0;
            if (aVar != null) {
                aVar.p();
            }
        }
    }
}
