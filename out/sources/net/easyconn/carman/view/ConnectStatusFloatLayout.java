package net.easyconn.carman.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import com.umeng.analytics.pro.bc;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.theme.dark.R;
import net.easyconn.carman.utils.DimenUtil;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.OutlineProvider;
import net.easyconn.carman.utils.SPConstant;
import net.easyconn.carman.utils.ScreenUtils;
import net.easyconn.carman.utils.SpUtil;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 92\u00020\u00012\u00020\u0002:\u0001\u001bB'\b\u0007\u0012\u0006\u00103\u001a\u000202\u0012\n\b\u0002\u00105\u001a\u0004\u0018\u000104\u0012\b\b\u0002\u00106\u001a\u00020\u0007¢\u0006\u0004\b7\u00108J\u000f\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0006\u0010\u0005J\u0017\u0010\t\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\u0003¢\u0006\u0004\b\u000f\u0010\u0005J\r\u0010\u0010\u001a\u00020\u0003¢\u0006\u0004\b\u0010\u0010\u0005J\u0017\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0012\u0010\nJ\r\u0010\u0013\u001a\u00020\u0003¢\u0006\u0004\b\u0013\u0010\u0005J\r\u0010\u0014\u001a\u00020\u000b¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0003¢\u0006\u0004\b\u0018\u0010\u0005J\u0017\u0010\u0019\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0019\u0010\nJ\r\u0010\u001a\u001a\u00020\u0003¢\u0006\u0004\b\u001a\u0010\u0005R\u0016\u0010\u001d\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001f\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001cR\u0016\u0010#\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010'\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010+\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010-\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010\"R\u0018\u00101\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100¨\u0006:"}, d2 = {"Lnet/easyconn/carman/view/ConnectStatusFloatLayout;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lnet/easyconn/carman/view/u;", "", "C", "()V", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "", "status", "D", "(I)V", "", "connected", bc.aJ, "(Z)V", "y", "B", "visibility", "setVisibility", bc.aN, "w", "()Z", "x", "(II)Z", "onThemeChanged", "onStatusChanged", bc.aK, "b", "I", "buttonStatus", "f0", "connectStatus", "Landroid/view/View;", "g0", "Landroid/view/View;", "vStatusClick", "Landroid/widget/ImageView;", "h0", "Landroid/widget/ImageView;", "vStatusIcon", "Landroid/widget/TextView;", "i0", "Landroid/widget/TextView;", "vStatusText", "j0", "vCollapseLine", "Lnet/easyconn/carman/view/home/c;", "k0", "Lnet/easyconn/carman/view/home/c;", "mPresenter", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "l0", "module_ec_release"}, k = 1, mv = {1, 9, 0})
public final class ConnectStatusFloatLayout extends ConstraintLayout implements u {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private int buttonStatus;

    /* JADX INFO: renamed from: f0, reason: collision with root package name and from kotlin metadata */
    private int connectStatus;

    /* JADX INFO: renamed from: g0, reason: collision with root package name and from kotlin metadata */
    private View vStatusClick;

    /* JADX INFO: renamed from: h0, reason: collision with root package name and from kotlin metadata */
    private ImageView vStatusIcon;

    /* JADX INFO: renamed from: i0, reason: collision with root package name and from kotlin metadata */
    private TextView vStatusText;

    /* JADX INFO: renamed from: j0, reason: collision with root package name and from kotlin metadata */
    private View vCollapseLine;

    /* JADX INFO: renamed from: k0, reason: collision with root package name and from kotlin metadata */
    private net.easyconn.carman.view.home.c mPresenter;

    public static final class a extends net.easyconn.carman.common.view.f {

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        final /* synthetic */ Context f57858f0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Context context) {
            super(200);
            this.f57858f0 = context;
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            net.easyconn.carman.view.home.c cVar;
            int i7 = ConnectStatusFloatLayout.this.buttonStatus;
            if (i7 != 1) {
                if (i7 != 2) {
                    return;
                }
                ConnectStatusFloatLayout.this.buttonStatus = 1;
                ConnectStatusFloatLayout.this.A();
                ConnectStatusFloatLayout.this.C();
                return;
            }
            ConnectStatusFloatLayout.this.buttonStatus = 2;
            ConnectStatusFloatLayout.this.A();
            ConnectStatusFloatLayout.this.C();
            net.easyconn.carman.sdk_communication.b0 b0VarM = net.easyconn.carman.sdk_communication.h0.k(this.f57858f0).m();
            Intrinsics.i(b0VarM, "getPXCForCar(...)");
            if (!b0VarM.n()) {
                net.easyconn.carman.view.home.c cVar2 = ConnectStatusFloatLayout.this.mPresenter;
                if (cVar2 != null) {
                    cVar2.k();
                    return;
                }
                return;
            }
            L.d("ConnectStatusFloatLayout", "STATUS_BUTTON_EXPAND is connecting status = " + ConnectStatusFloatLayout.this.buttonStatus);
            if (ConnectStatusFloatLayout.this.connectStatus != 60 || (cVar = ConnectStatusFloatLayout.this.mPresenter) == null) {
                return;
            }
            cVar.k();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ConnectStatusFloatLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.j(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void A() {
        int i7 = this.buttonStatus;
        if (i7 == 1) {
            this.vStatusIcon.setVisibility(0);
            this.vStatusText.setVisibility(0);
            this.vCollapseLine.setVisibility(8);
            ViewGroup.LayoutParams layoutParams = this.vStatusClick.getLayoutParams();
            layoutParams.width = -2;
            this.vStatusClick.setLayoutParams(layoutParams);
            return;
        }
        if (i7 != 2) {
            return;
        }
        this.vStatusIcon.setVisibility(8);
        this.vStatusText.setVisibility(8);
        this.vCollapseLine.setVisibility(0);
        ViewGroup.LayoutParams layoutParams2 = this.vStatusClick.getLayoutParams();
        layoutParams2.width = ScreenUtils.dp2px(getContext(), 30);
        this.vStatusClick.setLayoutParams(layoutParams2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void C() {
        SpUtil.put(getContext(), SPConstant.KEY_CONNECT_BUTTON_STATUS, Integer.valueOf(this.buttonStatus));
    }

    private final void D(int status) {
        if (status != this.connectStatus) {
            this.connectStatus = status;
            this.buttonStatus = 1;
            A();
        }
    }

    public final void B() {
        net.easyconn.carman.view.home.c cVar = this.mPresenter;
        if (cVar != null) {
            cVar.f("ConnectStatusFloatLayout - refreshConnectState()");
        }
    }

    @Override // net.easyconn.carman.view.u
    public void onStatusChanged(int status) {
        switch (status) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                D(20);
                this.vStatusIcon.setImageResource(R.drawable.theme_ivi_navhome_ic_notconnect);
                this.vStatusText.setText(net.easyconn.carman.common.R.string.start_connect);
                break;
            case 7:
                D(40);
                this.vStatusIcon.setImageResource(R.drawable.theme_ivi_navhome_ic_mirroring);
                if (!net.easyconn.carman.common.base.o0.z().T()) {
                    this.vStatusText.setText(net.easyconn.carman.common.R.string.disconnect);
                } else {
                    this.vStatusText.setText(net.easyconn.carman.common.R.string.wifi_direct_is_connected);
                }
                break;
            case 8:
                D(30);
                this.vStatusIcon.setImageResource(R.drawable.theme_ivi_navhome_ic_notconnect);
                this.vStatusText.setText(net.easyconn.carman.common.R.string.again_connect);
                break;
            case 10:
                D(60);
                this.vStatusIcon.setImageResource(R.drawable.theme_ivi_navhome_ic_notconnect);
                this.vStatusText.setText(net.easyconn.carman.common.R.string.disconnect);
                break;
        }
    }

    public final void onThemeChanged() {
        this.vStatusClick.setBackgroundResource(R.drawable.theme_ivi_connect_bt_bg);
        this.vStatusText.setTextColor(getResources().getColor(R.color.c_t14));
        this.vCollapseLine.setBackgroundColor(getResources().getColor(R.color.c_t16));
    }

    @Override // net.easyconn.carman.view.u
    public /* bridge */ /* synthetic */ void setActionText(@NonNull String str) {
        super.setActionText(str);
    }

    @Override // net.easyconn.carman.view.u
    public /* bridge */ /* synthetic */ void setConnectHintText(@NonNull String str) {
        super.setConnectHintText(str);
    }

    @Override // android.view.View
    public void setVisibility(int visibility) {
        super.setVisibility(visibility);
        L.d("ConnectStatusFloatLayout", "setVisibility() visibility = " + visibility + " supportTrueBle " + m2.e.h().R());
        if (m2.e.h().R() && !SpUtil.getBoolean(getContext(), "KEY_SUPPORT_SHOW_SCAN", true) && visibility == 0) {
            setVisibility(8);
            L.d("ConnectStatusFloatLayout", "supportTrueBle hide");
        }
    }

    public final void u() {
        this.buttonStatus = 2;
        A();
        C();
    }

    public final void v() {
        net.easyconn.carman.view.home.c cVar = this.mPresenter;
        if (cVar != null) {
            cVar.k();
        }
    }

    public final boolean w() {
        return this.buttonStatus == 1;
    }

    public final boolean x(int x6, int y6) {
        return DimenUtil.isTouchPointInView(this.vStatusClick, x6, y6);
    }

    public final void y() {
        net.easyconn.carman.view.home.c cVar = this.mPresenter;
        if (cVar != null) {
            cVar.l("ConnectStatusFloatLayout - onPXCConnectStateChange()");
        }
    }

    public final void z(boolean connected) {
        net.easyconn.carman.view.home.c cVar = this.mPresenter;
        if (cVar != null) {
            cVar.m("ConnectStatusFloatLayout - onProjectionStatusChanged()");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ConnectStatusFloatLayout(@NotNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        Intrinsics.j(context, "context");
        this.buttonStatus = 1;
        this.connectStatus = 20;
        View.inflate(context, net.easyconn.carman.ec.R.layout.layout_connect_status_float, this);
        setClickable(false);
        setFocusable(false);
        View viewFindViewById = findViewById(net.easyconn.carman.ec.R.id.cl_status_click);
        Intrinsics.i(viewFindViewById, "findViewById(...)");
        this.vStatusClick = viewFindViewById;
        View viewFindViewById2 = findViewById(net.easyconn.carman.ec.R.id.iv_status_icon);
        Intrinsics.i(viewFindViewById2, "findViewById(...)");
        this.vStatusIcon = (ImageView) viewFindViewById2;
        View viewFindViewById3 = findViewById(net.easyconn.carman.ec.R.id.tv_status);
        Intrinsics.i(viewFindViewById3, "findViewById(...)");
        this.vStatusText = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(net.easyconn.carman.ec.R.id.v_collapse_line);
        Intrinsics.i(viewFindViewById4, "findViewById(...)");
        this.vCollapseLine = viewFindViewById4;
        OutlineProvider.clipRoundRect(viewFindViewById4, DimenUtil.dp2Pixel(context, 2.0f));
        this.vStatusClick.setOnClickListener(new a(context));
        net.easyconn.carman.view.home.c cVar = new net.easyconn.carman.view.home.c(context, this);
        this.mPresenter = cVar;
        cVar.f("ConnectStatusFloatLayout - init");
        this.buttonStatus = SpUtil.getInt(context, SPConstant.KEY_CONNECT_BUTTON_STATUS, 1);
        onThemeChanged();
        A();
        if (m2.e.h().R()) {
            setVisibility(SpUtil.getBoolean(context, "KEY_SUPPORT_SHOW_SCAN", true) ? 0 : 8);
        }
    }

    public /* synthetic */ ConnectStatusFloatLayout(Context context, AttributeSet attributeSet, int i7, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i8 & 2) != 0 ? null : attributeSet, (i8 & 4) != 0 ? 0 : i7);
    }
}
