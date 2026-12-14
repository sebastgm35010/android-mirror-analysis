package net.easyconn.carman;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;

/* JADX INFO: loaded from: classes7.dex */
public class VmDebugActivity extends Activity {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f53781b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private TextView f53782f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private CheckBox f53783g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private CheckBox f53784h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private CheckBox f53785i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private CheckBox f53786j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private CheckBox f53787k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private CheckBox f53788l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private CheckBox f53789m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private CheckBox f53790n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private CheckBox f53791o0;

    private String k() {
        return null;
    }

    private void l() {
        this.f53781b.setOnClickListener(new View.OnClickListener() { // from class: net.easyconn.carman.j2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f55533b.n(view);
            }
        });
        this.f53783g0.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: net.easyconn.carman.k2
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z6) {
                VmDebugActivity.o(compoundButton, z6);
            }
        });
        this.f53784h0.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: net.easyconn.carman.l2
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z6) {
                VmDebugActivity.p(compoundButton, z6);
            }
        });
        this.f53785i0.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: net.easyconn.carman.m2
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z6) {
                VmDebugActivity.q(compoundButton, z6);
            }
        });
        this.f53786j0.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: net.easyconn.carman.n2
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z6) {
                VmDebugActivity.r(compoundButton, z6);
            }
        });
        this.f53787k0.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: net.easyconn.carman.o2
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z6) {
                VmDebugActivity.s(compoundButton, z6);
            }
        });
        this.f53788l0.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: net.easyconn.carman.p2
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z6) {
                VmDebugActivity.t(compoundButton, z6);
            }
        });
        this.f53789m0.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: net.easyconn.carman.q2
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z6) {
                VmDebugActivity.u(compoundButton, z6);
            }
        });
        this.f53790n0.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: net.easyconn.carman.r2
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z6) {
                VmDebugActivity.v(compoundButton, z6);
            }
        });
        this.f53791o0.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: net.easyconn.carman.s2
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z6) {
                VmDebugActivity.w(compoundButton, z6);
            }
        });
    }

    private void m() {
        this.f53781b = (TextView) findViewById(net.easyconn.carman.vm2.R.id.tv_back);
        this.f53782f0 = (TextView) findViewById(net.easyconn.carman.vm2.R.id.tv_rom_info);
        this.f53783g0 = (CheckBox) findViewById(net.easyconn.carman.vm2.R.id.cb_log_print_pxsj_fps);
        this.f53784h0 = (CheckBox) findViewById(net.easyconn.carman.vm2.R.id.cb_write_pxsj_audio_file);
        this.f53785i0 = (CheckBox) findViewById(net.easyconn.carman.vm2.R.id.cb_allow_phone_into_pxsj);
        this.f53786j0 = (CheckBox) findViewById(net.easyconn.carman.vm2.R.id.cb_ignore_device_level);
        this.f53787k0 = (CheckBox) findViewById(net.easyconn.carman.vm2.R.id.cb_ignore_twinspace_switch);
        this.f53788l0 = (CheckBox) findViewById(net.easyconn.carman.vm2.R.id.cb_support_vm_multiple);
        this.f53789m0 = (CheckBox) findViewById(net.easyconn.carman.vm2.R.id.cb_write_pxsj_install_log);
        this.f53790n0 = (CheckBox) findViewById(net.easyconn.carman.vm2.R.id.cb_write_pxsj_uninstall_log);
        this.f53791o0 = (CheckBox) findViewById(net.easyconn.carman.vm2.R.id.cb_write_pxsj_start_log);
        this.f53782f0.setText(k());
        this.f53783g0.setChecked(f2.b.e().v());
        this.f53784h0.setChecked(f2.b.e().D());
        this.f53785i0.setChecked(f2.b.e().o());
        this.f53786j0.setChecked(f2.b.e().m());
        this.f53787k0.setChecked(f2.b.e().n());
        this.f53788l0.setChecked(f2.b.e().f0());
        this.f53789m0.setChecked(f2.b.e().E());
        this.f53790n0.setChecked(f2.b.e().H());
        this.f53791o0.setChecked(f2.b.e().G());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n(View view) {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void o(CompoundButton compoundButton, boolean z6) {
        f2.b.e().Q(z6);
        if (z6) {
            f2.b.e().a0(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void p(CompoundButton compoundButton, boolean z6) {
        f2.b.e().Y(z6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void q(CompoundButton compoundButton, boolean z6) {
        f2.b.e().J(z6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void r(CompoundButton compoundButton, boolean z6) {
        f2.b.e().N(z6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void s(CompoundButton compoundButton, boolean z6) {
        f2.b.e().O(z6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void t(CompoundButton compoundButton, boolean z6) {
        f2.b.e().U(z6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void u(CompoundButton compoundButton, boolean z6) {
        f2.b.e().Z(z6);
        if (z6) {
            f2.b.e().a0(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void v(CompoundButton compoundButton, boolean z6) {
        f2.b.e().c0(z6);
        if (z6) {
            f2.b.e().a0(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void w(CompoundButton compoundButton, boolean z6) {
        f2.b.e().b0(z6);
        if (z6) {
            f2.b.e().a0(true);
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(net.easyconn.carman.vm2.R.layout.activity_vm_debug);
        m();
        l();
    }
}
