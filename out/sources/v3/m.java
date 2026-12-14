package v3;

import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.Button;
import android.widget.TextView;
import net.easyconn.carman.ec.R;
import net.easyconn.carman.utils.DialogTips;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.OrientationManager;
import net.easyconn.carman.utils.PermissionCheck;
import net.easyconn.carman.utils.ScreenUtils;

/* JADX INFO: loaded from: classes7.dex */
public class m extends net.easyconn.carman.common.base.mirror.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private View f60467b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private TextView f60468f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private Button f60469g0;

    class a extends net.easyconn.carman.common.view.f {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(boolean z6) {
            L.d(m.this.TAG(), "checkEasyConnPermissions: " + z6);
            if (z6) {
                net.easyconn.carman.common.base.o0.z().C0(true);
            }
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            m.this.z();
            if (net.easyconn.carman.common.base.o0.z().T()) {
                return;
            }
            DialogTips dialogTips = new DialogTips();
            dialogTips.setShowLandScape(true);
            dialogTips.setShowSafeDrive(false);
            dialogTips.setShowToMirror(true);
            dialogTips.setShowPostNotificationBar(true);
            dialogTips.setShowOperateOnPhone(12);
            dialogTips.setSwitchFront(false);
            PermissionCheck.checkEasyConnPermissions(dialogTips, new PermissionCheck.RequestResultListener() { // from class: v3.l
                @Override // net.easyconn.carman.utils.PermissionCheck.RequestResultListener
                public final void onResult(boolean z6) {
                    this.f60465b.b(z6);
                }
            });
        }
    }

    class b implements ViewTreeObserver.OnGlobalLayoutListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f60471b;

        b(View view) {
            this.f60471b = view;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            this.f60471b.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            m.this.f60469g0.setMinWidth(ScreenUtils.dp2px(m.this.getContext(), 160));
            m.this.f60469g0.setMaxWidth((int) (((double) this.f60471b.getWidth()) * 0.8d));
        }
    }

    private void A(View view) {
        this.f60467b = view.findViewById(R.id.root_dialog_view);
        this.f60468f0 = (TextView) view.findViewById(R.id.tv_title);
        this.f60469g0 = (Button) view.findViewById(R.id.btn_confirm);
        this.f60467b.setBackgroundColor(getContext().getResources().getColor(net.easyconn.carman.theme.dark.R.color.c_bg));
        this.f60468f0.setTextColor(getContext().getResources().getColor(net.easyconn.carman.theme.dark.R.color.c_t1));
        this.f60469g0.setTextColor(getContext().getResources().getColor(net.easyconn.carman.theme.dark.R.color.c_t3));
        this.f60469g0.setBackgroundResource(net.easyconn.carman.common.R.drawable.theme_bg_radius_3_button);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z() {
        L.d(TAG(), "dismiss:");
        finish();
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    public String TAG() {
        return "OnlyTrueMirrorDialogLayer";
    }

    @Override // net.easyconn.carman.common.base.mirror.b, net.easyconn.carman.common.base.mirror.f
    public int containerId() {
        return R.id.mirror_full_container;
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    public int getLayoutId() {
        return OrientationManager.get().isMirrorLand() ? R.layout.only_true_mirror_dialog : R.layout.only_true_mirror_dialog_port;
    }

    @Override // net.easyconn.carman.common.base.mirror.b, net.easyconn.carman.common.base.mirror.f
    public boolean goneTop() {
        return true;
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    public boolean onBackPressed() {
        L.d(TAG(), "onBackPressed");
        return true;
    }

    @Override // net.easyconn.carman.common.base.mirror.b
    public void onCreate(View view) {
        super.onCreate(view);
        A(view);
        this.f60469g0.setOnClickListener(new a());
        view.getViewTreeObserver().addOnGlobalLayoutListener(new b(view));
    }
}
