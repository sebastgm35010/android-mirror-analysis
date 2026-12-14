package net.easyconn.carman.view;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.ec.R;
import net.easyconn.carman.utils.OutlineProvider;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tR\u0018\u0010\r\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u001b"}, d2 = {"Lnet/easyconn/carman/view/PermissionActivityView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "initView", "()V", "onThemeChanged", "Lnet/easyconn/carman/permission/e;", "checkingPermission", "p", "(Lnet/easyconn/carman/permission/e;)V", "Landroid/widget/ImageView;", "b", "Landroid/widget/ImageView;", "ivIcon", "Landroid/widget/TextView;", "f0", "Landroid/widget/TextView;", "tvTittle", "g0", "tvContent", "h0", "Landroidx/constraintlayout/widget/ConstraintLayout;", "permissionRoot", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "module_ec_release"}, k = 1, mv = {1, 9, 0})
public final class PermissionActivityView extends ConstraintLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private ImageView ivIcon;

    /* JADX INFO: renamed from: f0, reason: collision with root package name and from kotlin metadata */
    private TextView tvTittle;

    /* JADX INFO: renamed from: g0, reason: collision with root package name and from kotlin metadata */
    private TextView tvContent;

    /* JADX INFO: renamed from: h0, reason: collision with root package name and from kotlin metadata */
    private ConstraintLayout permissionRoot;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PermissionActivityView(Context context) {
        super(context);
        Intrinsics.j(context, "context");
        View.inflate(context, R.layout.activity_request_permission, this);
        initView();
    }

    private final void initView() {
        this.ivIcon = (ImageView) findViewById(R.id.iv_map);
        this.tvTittle = (TextView) findViewById(R.id.tv_tittle);
        this.tvContent = (TextView) findViewById(R.id.tv_desc);
        ConstraintLayout constraintLayout = (ConstraintLayout) findViewById(R.id.permission_root);
        this.permissionRoot = constraintLayout;
        if (constraintLayout != null) {
            OutlineProvider.clipRoundRect((View) constraintLayout, net.easyconn.carman.theme.dark.R.dimen.r_2);
        }
        onThemeChanged();
        setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q(net.easyconn.carman.permission.e eVar, PermissionActivityView this$0) {
        Intrinsics.j(this$0, "this$0");
        if (eVar != null) {
            ImageView imageView = this$0.ivIcon;
            if (imageView != null) {
                imageView.setImageResource(eVar.m());
            }
            TextView textView = this$0.tvTittle;
            if (textView != null) {
                textView.setText(eVar.h());
            }
            TextView textView2 = this$0.tvContent;
            if (textView2 == null) {
                return;
            }
            textView2.setText(eVar.j());
        }
    }

    public final void onThemeChanged() {
        ConstraintLayout constraintLayout = this.permissionRoot;
        if (constraintLayout != null) {
            constraintLayout.setBackgroundColor(getContext().getResources().getColor(net.easyconn.carman.theme.dark.R.color.c_popup_bg));
        }
        TextView textView = this.tvTittle;
        if (textView != null) {
            textView.setTextColor(getContext().getResources().getColor(net.easyconn.carman.theme.dark.R.color.c_t1));
        }
        TextView textView2 = this.tvContent;
        if (textView2 != null) {
            textView2.setTextColor(getContext().getResources().getColor(net.easyconn.carman.theme.dark.R.color.c_t2));
        }
    }

    public final void p(final net.easyconn.carman.permission.e checkingPermission) {
        net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.view.a1
            @Override // java.lang.Runnable
            public final void run() {
                PermissionActivityView.q(checkingPermission, this);
            }
        });
    }
}
