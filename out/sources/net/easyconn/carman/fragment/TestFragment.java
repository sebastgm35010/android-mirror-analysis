package net.easyconn.carman.fragment;

import android.os.Build;
import android.os.Bundle;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import l2.g;
import net.easyconn.carman.accessibility.AccessibilityResultService;
import net.easyconn.carman.common.base.BaseActivity;
import net.easyconn.carman.common.base.BaseFragment;
import net.easyconn.carman.common.view.f;
import net.easyconn.carman.ec.R;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.WeakReferenceHandler;

/* JADX INFO: loaded from: classes7.dex */
public class TestFragment extends BaseFragment {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private Button f55307f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private Button f55308g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private Button f55309h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private Button f55310i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private TextView f55311j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    f f55312k0 = new a();

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private StringBuilder f55313l0 = new StringBuilder();

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private b f55314m0 = new b(this);

    class a extends f {
        a() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            int id = view.getId();
            if (id == R.id.bt_switch_back) {
                if (TestFragment.this.getActivity() instanceof BaseActivity) {
                    BaseActivity baseActivity = (BaseActivity) TestFragment.this.getActivity();
                    if (Build.VERSION.SDK_INT > 28) {
                        if (!h1.a.d(baseActivity)) {
                            h1.a.e(baseActivity);
                            return;
                        }
                    } else if (!g.j(baseActivity)) {
                        baseActivity.U(false);
                        return;
                    }
                }
                TestFragment.this.Q();
                return;
            }
            if (id == R.id.bt_open_third) {
                return;
            }
            if (id == R.id.bt_close) {
                if (TestFragment.this.getActivity() == null || !(TestFragment.this.getActivity() instanceof BaseActivity)) {
                    return;
                }
                TestFragment.this.getActivity().onBackPressed();
                return;
            }
            if (id == R.id.bt_open_adbd_log) {
                f2.b.e().W(!f2.b.e().A());
                TestFragment.this.f55310i0.setText("AOA Log(" + f2.b.e().A() + ")");
            }
        }
    }

    private static class b extends WeakReferenceHandler {
        b(TestFragment testFragment) {
            super(testFragment);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            TestFragment testFragment = (TestFragment) this.mWeakReferenceInstance.get();
            if (testFragment == null || testFragment.getContext() == null) {
                return;
            }
            int i7 = message.arg1;
            int i8 = message.what;
            if (i8 == 1) {
                if (testFragment.getActivity() instanceof BaseActivity) {
                    if (((BaseActivity) testFragment.getActivity()).x()) {
                        int i9 = i7 - 1;
                        if (i7 > 0) {
                            testFragment.f55313l0.append("Move task to back fail ,check after 1s!\n");
                            sendMessageDelayed(obtainMessage(1, i9, 0), 1000L);
                        } else {
                            testFragment.f55313l0.append("Move task to back fail !!!!\n");
                        }
                    } else {
                        testFragment.f55313l0.append("Move task to back succeed!\n");
                        sendMessageDelayed(obtainMessage(4, 10, 0), 1000L);
                    }
                    testFragment.R();
                    return;
                }
                return;
            }
            if (i8 == 2) {
                testFragment.f55313l0.append("Test move to foreground\n");
                if (testFragment.getActivity() instanceof BaseActivity) {
                    ((BaseActivity) testFragment.getActivity()).K();
                    sendEmptyMessageDelayed(3, 1000L);
                } else {
                    testFragment.f55313l0.append("Activity not instance of BaseActivity\n");
                }
                testFragment.R();
                return;
            }
            if (i8 == 3) {
                if (testFragment.getActivity() instanceof BaseActivity) {
                    if (((BaseActivity) testFragment.getActivity()).x()) {
                        removeCallbacksAndMessages(null);
                        testFragment.f55313l0.append("Move task to forground succeed!\n");
                    } else {
                        testFragment.f55313l0.append("Move task to forground fail!\n");
                    }
                }
                testFragment.R();
                return;
            }
            if (i8 != 4) {
                return;
            }
            if (Build.VERSION.SDK_INT > 28) {
                if (h1.a.d(testFragment.getContext())) {
                    String strB = AccessibilityResultService.b();
                    StringBuilder sb = testFragment.f55313l0;
                    sb.append("Get Running package:");
                    sb.append(strB);
                    sb.append("\n");
                    sendEmptyMessage(2);
                }
            } else {
                if (!g.j(testFragment.getContext())) {
                    testFragment.f55313l0.append("NO Usage Permission!\n");
                    sendEmptyMessage(2);
                    return;
                }
                String strE = g.e(testFragment.getContext());
                if (strE != null && strE.length() > 0) {
                    StringBuilder sb2 = testFragment.f55313l0;
                    sb2.append("Get Running package:");
                    sb2.append(strE);
                    sb2.append("\n");
                    sendEmptyMessage(2);
                }
            }
            int i10 = i7 - 1;
            if (i7 > 0) {
                testFragment.f55313l0.append("Get Running package fail ,check after 1s!\n");
                sendMessageDelayed(obtainMessage(4, i10, 0), 1000L);
            } else {
                testFragment.f55313l0.append("Get Running package fail ,check after 1s!\n");
                sendEmptyMessage(2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Q() {
        this.f55313l0.setLength(0);
        if (getActivity() == null || !(getActivity() instanceof BaseActivity)) {
            this.f55313l0.append("Activity not instance of BaseActivity\n");
            return;
        }
        ((BaseActivity) getActivity()).moveTaskToBack(true);
        this.f55313l0.append("Move task to back.....\n");
        b bVar = this.f55314m0;
        bVar.sendMessageDelayed(bVar.obtainMessage(1, 10, 0), 1000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R() {
        this.f55311j0.setText(this.f55313l0.toString());
        L.e("TestFragment", this.f55313l0.toString());
    }

    @Override // net.easyconn.carman.common.base.BaseFragment
    public String getSelfTag() {
        return "TestFragment";
    }

    @Override // net.easyconn.carman.common.base.BaseFragment
    public boolean onBackPressed() {
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_test, (ViewGroup) null);
        this.f55307f0 = (Button) viewInflate.findViewById(R.id.bt_switch_back);
        this.f55308g0 = (Button) viewInflate.findViewById(R.id.bt_open_third);
        this.f55309h0 = (Button) viewInflate.findViewById(R.id.bt_close);
        this.f55311j0 = (TextView) viewInflate.findViewById(R.id.txt_log);
        this.f55307f0.setOnClickListener(this.f55312k0);
        this.f55308g0.setOnClickListener(this.f55312k0);
        this.f55309h0.setOnClickListener(this.f55312k0);
        Button button = (Button) viewInflate.findViewById(R.id.bt_open_adbd_log);
        this.f55310i0 = button;
        button.setOnClickListener(this.f55312k0);
        this.f55310i0.setText("AOA Log(" + f2.b.e().A() + ")");
        return viewInflate;
    }
}
