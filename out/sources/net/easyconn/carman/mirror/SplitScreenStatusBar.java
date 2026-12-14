package net.easyconn.carman.mirror;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.umeng.analytics.pro.bc;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.view.BatteryView;
import net.easyconn.carman.common.view.TimeView;
import net.easyconn.carman.ec.R;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u0000 \u00122\u00020\u0001:\u0001\u0013B'\b\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\u0014"}, d2 = {"Lnet/easyconn/carman/mirror/SplitScreenStatusBar;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lnet/easyconn/carman/common/view/TimeView;", "b", "Lnet/easyconn/carman/common/view/TimeView;", "vTimeView", "Lnet/easyconn/carman/common/view/BatteryView;", "f0", "Lnet/easyconn/carman/common/view/BatteryView;", "vBattery", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "g0", bc.aB, "module_ec_release"}, k = 1, mv = {1, 9, 0})
public final class SplitScreenStatusBar extends ConstraintLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final TimeView vTimeView;

    /* JADX INFO: renamed from: f0, reason: collision with root package name and from kotlin metadata */
    private final BatteryView vBattery;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SplitScreenStatusBar(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.j(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SplitScreenStatusBar(@NotNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        Intrinsics.j(context, "context");
        View.inflate(context, R.layout.view_split_screen_status_bar, this);
        View viewFindViewById = findViewById(R.id.time_view);
        Intrinsics.i(viewFindViewById, "findViewById(...)");
        this.vTimeView = (TimeView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.battery_view);
        Intrinsics.i(viewFindViewById2, "findViewById(...)");
        this.vBattery = (BatteryView) viewFindViewById2;
    }

    public /* synthetic */ SplitScreenStatusBar(Context context, AttributeSet attributeSet, int i7, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i8 & 2) != 0 ? null : attributeSet, (i8 & 4) != 0 ? 0 : i7);
    }
}
