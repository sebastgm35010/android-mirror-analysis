package net.easyconn.carman.phone.layer;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.provider.CallLog;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.ViewAnimator;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Pattern;
import net.easyconn.carman.common.stats.field.NewMotion;
import net.easyconn.carman.i1;
import net.easyconn.carman.phone.R;
import net.easyconn.carman.phone.adapter.LayerPhoneCallLogAdapter;
import net.easyconn.carman.phone.adapter.LayerPhoneContactAdapter;
import net.easyconn.carman.phone.model.CallLogUnit;
import net.easyconn.carman.phone.model.CustomContact;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.OrientationManager;
import net.easyconn.carman.utils.PermissionCheck;
import net.easyconn.carman.view.MirrorCommonEmptyView;
import net.easyconn.carman.view.MirrorLoadingView;

/* JADX INFO: loaded from: classes7.dex */
public class g extends net.easyconn.carman.common.base.mirror.b implements c4.d, c4.e {
    private static final Pattern E0 = Pattern.compile("退出电话");
    private static final Pattern F0 = Pattern.compile("(拨号键?盘)|(打开拨号盘)");
    private static final Pattern G0 = Pattern.compile("(联系人)|(打开联系人)|(查看联系人)|(通讯录)|(打开通讯录)");
    private static final Pattern H0 = Pattern.compile("(通话记录)|(打开通话记录)|(最近通话)");
    private ContentResolver B0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f56643b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private ListView f56644f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private ListView f56645g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private ListView f56646h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private LayerPhoneCallLogAdapter f56647i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private RadioGroup f56648j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private RadioButton f56649k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private RadioButton f56650l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private RadioButton f56651m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private LayerPhoneContactAdapter f56652n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private LayerPhoneContactAdapter f56653o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private ArrayList f56654p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private List f56655q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private List f56656r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private ViewAnimator f56657s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    protected DialView f56658t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private MirrorCommonEmptyView f56659u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private MirrorLoadingView f56660v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private EditText f56661w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private ImageView f56662x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private int f56663y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private boolean f56664z0 = true;
    private int A0 = R.id.layer_phone_rb_history;
    private ContentObserver C0 = new d(null);
    RadioGroup.OnCheckedChangeListener D0 = new e();

    class a implements TextWatcher {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            g.this.f56661w0.setSelection(g.this.f56663y0);
            g.this.S(editable.toString());
            if ("*#123321#".equalsIgnoreCase(editable.toString())) {
                f2.b.e().S(!f2.b.e().w());
            }
            g.this.b0(!TextUtils.isEmpty(editable.toString()));
            g.this.f56662x0.setVisibility(TextUtils.isEmpty(editable) ? 8 : 0);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i7, int i8, int i9) {
            L.i(g.this.TAG(), "beforeTextChanged" + i7 + "---" + i8 + "---" + i9);
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i7, int i8, int i9) {
            g.this.f56663y0 = i7 + i9;
            L.i(g.this.TAG(), "onTextChanged=" + i7 + "---" + i8 + "---" + i9);
        }
    }

    class b implements ActionMode.Callback {
        b() {
        }

        @Override // android.view.ActionMode.Callback
        public boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
            return false;
        }

        @Override // android.view.ActionMode.Callback
        public boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
            return false;
        }

        @Override // android.view.ActionMode.Callback
        public void onDestroyActionMode(ActionMode actionMode) {
        }

        @Override // android.view.ActionMode.Callback
        public boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
            return false;
        }
    }

    class c implements DialView.b {
        c() {
        }

        @Override // net.easyconn.carman.phone.layer.DialView.b
        public void a() {
            if (!TextUtils.isEmpty(g.this.f56661w0.getText().toString())) {
                g.this.Q();
            } else {
                CallLogUnit callLogUnit = g.this.f56647i0 != null ? (CallLogUnit) g.this.f56647i0.getItem(0) : null;
                g.this.f56661w0.setText(callLogUnit != null ? callLogUnit.g() : null);
            }
        }

        @Override // net.easyconn.carman.phone.layer.DialView.b
        public void b(String str) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            g.this.f56661w0.getText().insert(g.this.f56661w0.getSelectionStart(), str);
        }
    }

    class d extends ContentObserver {
        d(Handler handler) {
            super(handler);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z6, Uri uri) {
            super.onChange(z6);
            if (g.this.f56649k0.isChecked()) {
                L.i(g.this.TAG(), "onChange");
                b4.a.l().n(g.this.getContext());
            }
        }
    }

    class e implements RadioGroup.OnCheckedChangeListener {
        e() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i7) {
            L.e(g.this.TAG(), "onCheckedChanged");
            g.this.N(i7);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N(int i7) {
        Activity activityO = net.easyconn.carman.b.n().o();
        if (i7 == R.id.layer_phone_rb_contact) {
            if (activityO == null || !PermissionCheck.checkPermissionGrant(activityO, "android.permission.READ_CONTACTS")) {
                u();
                PermissionCheck.startCheckPermission(4, new PermissionCheck.RequestResultListener() { // from class: net.easyconn.carman.phone.layer.b
                    @Override // net.easyconn.carman.utils.PermissionCheck.RequestResultListener
                    public final void onResult(boolean z6) {
                        this.f56638b.W(z6);
                    }
                });
            } else {
                b4.c.f().i(getContext());
            }
        } else if (i7 != R.id.layer_phone_rb_history) {
            g0(R.id.layer_phone_rb_dial);
        } else if (activityO == null || !PermissionCheck.checkPermissionGrant(activityO, "android.permission.READ_CALL_LOG")) {
            F();
            PermissionCheck.startCheckPermission(3, new PermissionCheck.RequestResultListener() { // from class: net.easyconn.carman.phone.layer.c
                @Override // net.easyconn.carman.utils.PermissionCheck.RequestResultListener
                public final void onResult(boolean z6) {
                    this.f56639b.X(z6);
                }
            });
        } else {
            b4.a.l().n(getContext());
            ContentResolver contentResolver = getContext().getContentResolver();
            this.B0 = contentResolver;
            if (contentResolver != null && PermissionCheck.checkPermissionGrant(getContext(), "android.permission.READ_CALL_LOG")) {
                this.B0.registerContentObserver(CallLog.Calls.CONTENT_URI, true, this.C0);
            }
        }
        this.f56648j0.check(i7);
    }

    private static int O(int i7) {
        if (i7 != 105) {
            return i7 != 106 ? R.id.layer_phone_rb_dial : R.id.layer_phone_rb_dial;
        }
        return R.id.layer_phone_rb_contact;
    }

    private void P() {
        if (this.f56661w0.getText().toString().length() > 0) {
            L.d(TAG(), "deleteSingleDialCharacter:" + this.f56661w0.getSelectionStart() + "     " + this.f56661w0.getSelectionEnd() + "    " + this.f56661w0.getSelectionStart());
            if (this.f56661w0.getSelectionEnd() > this.f56661w0.getSelectionStart()) {
                this.f56661w0.getText().delete(this.f56661w0.getSelectionStart(), this.f56661w0.getSelectionEnd());
            } else {
                if (this.f56661w0.getSelectionStart() == 0) {
                    return;
                }
                this.f56661w0.getText().delete(this.f56661w0.getSelectionStart() - 1, this.f56661w0.getSelectionStart());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Q() {
        String strG;
        LayerPhoneCallLogAdapter layerPhoneCallLogAdapter = this.f56647i0;
        String name = null;
        CallLogUnit callLogUnit = layerPhoneCallLogAdapter != null ? (CallLogUnit) layerPhoneCallLogAdapter.getItem(0) : null;
        if (callLogUnit != null) {
            name = callLogUnit.getName();
            strG = callLogUnit.g();
        } else {
            strG = null;
        }
        R(name, strG);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S(String str) {
        if (TextUtils.isEmpty(str)) {
            b4.c.f().l(null);
            this.f56646h0.setVisibility(8);
            this.f56646h0.smoothScrollToPosition(0);
        } else {
            b4.c.f().l(str);
            this.f56646h0.setVisibility(0);
        }
        h0();
    }

    private String T(String str) {
        if (this.f56655q0.size() <= 0) {
            return "";
        }
        for (CustomContact customContact : this.f56655q0) {
            if (customContact.l().equals(str)) {
                return customContact.getName();
            }
        }
        return "";
    }

    private static void U(EditText editText) {
        Window window;
        Context context = editText.getContext();
        if (!(context instanceof Activity) || (window = ((Activity) context).getWindow()) == null) {
            return;
        }
        window.setSoftInputMode(3);
        try {
            Method method = EditText.class.getMethod("setShowSoftInputOnFocus", Boolean.TYPE);
            method.setAccessible(true);
            method.invoke(editText, Boolean.FALSE);
        } catch (Exception e7) {
            L.e("hideEditTextKeyboard", e7);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void W(boolean z6) {
        if (this.f56648j0.getCheckedRadioButtonId() == R.id.layer_phone_rb_contact) {
            if (z6) {
                b4.c.f().i(getContext());
            } else {
                u();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void X(boolean z6) {
        if (this.f56648j0.getCheckedRadioButtonId() == R.id.layer_phone_rb_history) {
            if (!z6) {
                F();
                return;
            }
            b4.a.l().n(getContext());
            ContentResolver contentResolver = getContext().getContentResolver();
            this.B0 = contentResolver;
            if (contentResolver == null || !PermissionCheck.checkPermissionGrant(getContext(), "android.permission.READ_CALL_LOG")) {
                return;
            }
            this.B0.registerContentObserver(CallLog.Calls.CONTENT_URI, true, this.C0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Y() {
        if (this.f56664z0) {
            N(this.A0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean Z(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0) {
            return false;
        }
        P();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean a0(View view) {
        this.f56661w0.setText("");
        L.d(TAG(), "long click clear input");
        return true;
    }

    private void d0() {
        this.f56661w0.addTextChangedListener(new a());
        this.f56661w0.setCustomSelectionActionModeCallback(new b());
        this.f56662x0.setOnTouchListener(new View.OnTouchListener() { // from class: net.easyconn.carman.phone.layer.e
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return this.f56641b.Z(view, motionEvent);
            }
        });
        this.f56662x0.setOnLongClickListener(new View.OnLongClickListener() { // from class: net.easyconn.carman.phone.layer.f
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return this.f56642b.a0(view);
            }
        });
        this.f56658t0.setDialViewCallback(new c());
    }

    private void e0() {
        if (PermissionCheck.checkPermissionGrant(getContext(), "android.permission.READ_CONTACTS")) {
            this.f56659u0.setContent(net.easyconn.carman.common.R.string.phone_no_contact, 3);
        } else {
            this.f56659u0.setContent(net.easyconn.carman.common.R.string.contact_null, 3);
        }
    }

    private void f0() {
        if (PermissionCheck.checkPermissionGrant(getContext(), "android.permission.READ_CALL_LOG")) {
            this.f56659u0.setContent(net.easyconn.carman.common.R.string.phone_no_calllog, 3);
        } else {
            this.f56659u0.setContent(net.easyconn.carman.common.R.string.calllog_null, 3);
        }
    }

    private void h0() {
        List list = this.f56656r0;
        if (list != null) {
            list.clear();
        } else {
            this.f56656r0 = new ArrayList();
        }
        List listG = b4.c.f().g();
        if (listG != null) {
            this.f56656r0.addAll(listG);
        }
        LayerPhoneContactAdapter layerPhoneContactAdapter = this.f56653o0;
        if (layerPhoneContactAdapter != null) {
            layerPhoneContactAdapter.notifyDataSetChanged();
        }
    }

    private void uAction() {
        if (this.f56643b == 0) {
            return;
        }
        long jCurrentTimeMillis = (System.currentTimeMillis() - this.f56643b) / 1000;
        this.f56643b = 0L;
        HashMap map = new HashMap();
        map.put("time", String.valueOf(jCurrentTimeMillis));
        i1.onAction(NewMotion.PHONE_TIME.value, map);
    }

    @Override // c4.e
    public void C(List list) {
        L.i(TAG(), "-----loadContactsSuccess------");
        this.f56660v0.setVisibility(8);
        if (list != null && list.size() > 0) {
            List list2 = this.f56655q0;
            if (list2 != null) {
                list2.clear();
            }
            List list3 = this.f56655q0;
            if (list3 != null) {
                list3.addAll(list);
            }
        }
        LayerPhoneContactAdapter layerPhoneContactAdapter = this.f56652n0;
        if (layerPhoneContactAdapter != null) {
            layerPhoneContactAdapter.notifyDataSetChanged();
        }
        g0(R.id.layer_phone_rb_contact);
    }

    @Override // c4.d
    public void F() {
        L.i(TAG(), "-----loadCallLogFail------");
        this.f56660v0.setVisibility(8);
        c0(null);
        g0(R.id.layer_phone_rb_history);
    }

    public void R(String str, String str2) {
        e4.c.a(getContext(), "手动输号");
        String string = this.f56661w0.getText().toString();
        if (!TextUtils.isEmpty(string)) {
            e4.g.i(getContext(), T(string), string);
        } else {
            if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
                return;
            }
            e4.g.i(getContext(), str, str2);
        }
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    public String TAG() {
        return "MirrorPhoneLayer";
    }

    public void V(View view) {
        this.f56661w0 = (EditText) view.findViewById(R.id.et_input);
        this.f56662x0 = (ImageView) view.findViewById(R.id.iv_delete);
        this.f56644f0 = (ListView) view.findViewById(R.id.layer_lv_call_log);
        this.f56657s0 = (ViewAnimator) view.findViewById(R.id.view_animator_phone);
        this.f56645g0 = (ListView) view.findViewById(R.id.layer_lv_call_contact);
        this.f56648j0 = (RadioGroup) view.findViewById(R.id.layer_phone_rg);
        this.f56649k0 = (RadioButton) view.findViewById(R.id.layer_phone_rb_history);
        this.f56650l0 = (RadioButton) view.findViewById(R.id.layer_phone_rb_dial);
        this.f56651m0 = (RadioButton) view.findViewById(R.id.layer_phone_rb_contact);
        this.f56659u0 = (MirrorCommonEmptyView) view.findViewById(R.id.ll_empty);
        this.f56660v0 = (MirrorLoadingView) view.findViewById(R.id.loading_view);
        this.f56646h0 = (ListView) view.findViewById(R.id.layer_lv_search_contact);
        this.f56658t0 = (DialView) view.findViewById(R.id.layer_rl_dail_layout);
        this.f56654p0 = new ArrayList();
        LayerPhoneCallLogAdapter layerPhoneCallLogAdapter = new LayerPhoneCallLogAdapter(getContext(), this.f56654p0);
        this.f56647i0 = layerPhoneCallLogAdapter;
        this.f56644f0.setAdapter((ListAdapter) layerPhoneCallLogAdapter);
        this.f56655q0 = new ArrayList();
        LayerPhoneContactAdapter layerPhoneContactAdapter = new LayerPhoneContactAdapter(getContext(), this.f56655q0, false);
        this.f56652n0 = layerPhoneContactAdapter;
        this.f56645g0.setAdapter((ListAdapter) layerPhoneContactAdapter);
        this.f56656r0 = new ArrayList();
        LayerPhoneContactAdapter layerPhoneContactAdapter2 = new LayerPhoneContactAdapter(getContext(), this.f56656r0, true);
        this.f56653o0 = layerPhoneContactAdapter2;
        this.f56646h0.setAdapter((ListAdapter) layerPhoneContactAdapter2);
        Bundle arguments = getArguments();
        int iO = O(arguments != null ? arguments.getInt("KEY_PAGE_TYPE", 106) : 106);
        this.A0 = iO;
        this.f56648j0.check(iO);
        view.postDelayed(new Runnable() { // from class: net.easyconn.carman.phone.layer.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f56640b.Y();
            }
        }, 350L);
        this.f56648j0.setOnCheckedChangeListener(this.D0);
        U(this.f56661w0);
        this.f56661w0.setTextDirection(3);
    }

    public void b0(boolean z6) {
    }

    public void c0(List list) {
        L.i(TAG(), "-----setAdapter------");
        this.f56654p0.clear();
        if (list != null && !list.isEmpty()) {
            this.f56654p0.addAll(list);
        }
        if (this.f56648j0.getCheckedRadioButtonId() == R.id.layer_phone_rb_history) {
            if (this.f56654p0.size() == 0) {
                this.f56657s0.setDisplayedChild(3);
                f0();
            } else {
                this.f56659u0.setVisible(8);
                this.f56657s0.setDisplayedChild(0);
            }
        }
        LayerPhoneCallLogAdapter layerPhoneCallLogAdapter = this.f56647i0;
        if (layerPhoneCallLogAdapter != null) {
            layerPhoneCallLogAdapter.notifyDataSetChanged();
        }
    }

    public void g0(int i7) {
        if (R.id.layer_phone_rb_history == i7) {
            if (this.f56654p0.size() == 0) {
                this.f56657s0.setDisplayedChild(3);
                f0();
                return;
            } else {
                this.f56659u0.setVisible(8);
                this.f56657s0.setDisplayedChild(0);
                return;
            }
        }
        if (R.id.layer_phone_rb_dial == i7) {
            this.f56657s0.setDisplayedChild(1);
            this.f56658t0.setVisibility(0);
            this.f56661w0.setVisibility(0);
            this.f56662x0.setVisibility(TextUtils.isEmpty(this.f56661w0.getText()) ? 8 : 0);
            this.f56645g0.setVisibility(8);
            this.f56646h0.setVisibility(TextUtils.isEmpty(this.f56661w0.getText()) ? 8 : 0);
            return;
        }
        if (R.id.layer_phone_rb_contact == i7) {
            if (this.f56655q0.size() == 0) {
                this.f56657s0.setDisplayedChild(3);
            } else {
                this.f56657s0.setDisplayedChild(2);
            }
            this.f56658t0.setVisibility(8);
            this.f56661w0.setVisibility(8);
            this.f56662x0.setVisibility(8);
            this.f56645g0.setVisibility(0);
            this.f56646h0.setVisibility(8);
        }
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    public int getLayoutId() {
        return OrientationManager.get().isLand(getContext()) ? R.layout.layer_phone_main_land : R.layout.layer_phone_main_port;
    }

    @Override // c4.d
    public void j(CallLogUnit callLogUnit) {
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    public boolean onBackPressed() {
        Editable text = this.f56661w0.getText();
        if (text == null || text.length() <= 0) {
            return super.onBackPressed();
        }
        this.f56661w0.setText("");
        return true;
    }

    @Override // net.easyconn.carman.common.base.mirror.b
    public void onCreate(View view) {
        super.onCreate(view);
        this.f56643b = System.currentTimeMillis();
        b4.a.l().q(this);
        b4.c.f().n(this);
        V(view);
        d0();
    }

    @Override // net.easyconn.carman.common.base.mirror.b
    public void onDestroy() {
        uAction();
        super.onDestroy();
        ContentResolver contentResolver = this.B0;
        if (contentResolver != null) {
            contentResolver.unregisterContentObserver(this.C0);
        }
    }

    @Override // net.easyconn.carman.common.base.mirror.b, net.easyconn.carman.common.base.mirror.f
    public void onPause() {
        this.f56664z0 = false;
        super.onPause();
    }

    @Override // net.easyconn.carman.common.base.mirror.b, net.easyconn.carman.common.base.mirror.f
    public void onPostCreate() {
        super.onPostCreate();
        if (OrientationManager.get().isPort(getContext())) {
            if (getContainerSize().isEmpty()) {
                L.ps(TAG(), "onPostCreate() containerSize empty");
                return;
            }
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setColor(0);
            gradientDrawable.setSize(0, 0);
            this.f56648j0.setDividerDrawable(gradientDrawable);
        }
    }

    @Override // net.easyconn.carman.common.base.mirror.b
    public void onResume() {
        this.f56664z0 = true;
        super.onResume();
        L.e(TAG(), "onResume");
        this.f56664z0 = true;
    }

    @Override // c4.e
    public void u() {
        L.i(TAG(), "-----loadContactsFail------");
        this.f56660v0.setVisibility(8);
        e0();
        g0(R.id.layer_phone_rb_contact);
    }

    @Override // c4.d
    public void x(List list) {
        this.f56660v0.setVisibility(8);
        L.i(TAG(), "size=========" + list.size());
        c0(list);
        g0(R.id.layer_phone_rb_history);
    }
}
