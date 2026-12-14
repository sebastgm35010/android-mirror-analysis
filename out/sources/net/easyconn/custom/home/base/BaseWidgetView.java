package net.easyconn.custom.home.base;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010.\u001a\u00020-\u0012\n\b\u0002\u00100\u001a\u0004\u0018\u00010/\u0012\b\b\u0002\u00101\u001a\u00020\u0002¢\u0006\u0004\b2\u00103J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\bR\u0017\u0010\u0013\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\"\u0010\u0018\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0010\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u0017R\"\u0010\u001c\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0010\u001a\u0004\b\u001a\u0010\u0012\"\u0004\b\u001b\u0010\u0017R(\u0010$\u001a\b\u0012\u0004\u0012\u00020\t0\u001d8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010,\u001a\u00020%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+¨\u00064"}, d2 = {"Lnet/easyconn/custom/home/base/BaseWidgetView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "layoutRes", "Landroid/view/View;", "o", "(I)Landroid/view/View;", "getLayoutRes", "()I", "", "initView", "()V", "p", "getSnapshotRes", "", "b", "Ljava/lang/String;", "getTAG", "()Ljava/lang/String;", "TAG", "f0", "getMWidgetKey", "setMWidgetKey", "(Ljava/lang/String;)V", "mWidgetKey", "g0", "getMContainerKey", "setMContainerKey", "mContainerKey", "Lkotlin/Function0;", "h0", "Lkotlin/jvm/functions/Function0;", "getEditModeListener", "()Lkotlin/jvm/functions/Function0;", "setEditModeListener", "(Lkotlin/jvm/functions/Function0;)V", "editModeListener", "", "i0", "Z", "getEditMode", "()Z", "setEditMode", "(Z)V", "editMode", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "module_custom_home_release"}, k = 1, mv = {1, 5, 1})
public abstract class BaseWidgetView extends ConstraintLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String TAG;

    /* JADX INFO: renamed from: f0, reason: collision with root package name and from kotlin metadata */
    private String mWidgetKey;

    /* JADX INFO: renamed from: g0, reason: collision with root package name and from kotlin metadata */
    private String mContainerKey;

    /* JADX INFO: renamed from: h0, reason: collision with root package name and from kotlin metadata */
    public Function0 editModeListener;

    /* JADX INFO: renamed from: i0, reason: collision with root package name and from kotlin metadata */
    private boolean editMode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BaseWidgetView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.j(context, "context");
    }

    private final View o(int layoutRes) {
        View viewInflate = LayoutInflater.from(getContext()).inflate(layoutRes, (ViewGroup) this, true);
        Intrinsics.i(viewInflate, "from(context).inflate(layoutRes, this, true)");
        return viewInflate;
    }

    public final boolean getEditMode() {
        return this.editMode;
    }

    @NotNull
    public final Function0<Unit> getEditModeListener() {
        Function0<Unit> function0 = this.editModeListener;
        if (function0 != null) {
            return function0;
        }
        Intrinsics.B("editModeListener");
        throw null;
    }

    public int getLayoutRes() {
        return 0;
    }

    @NotNull
    public final String getMContainerKey() {
        return this.mContainerKey;
    }

    @NotNull
    public final String getMWidgetKey() {
        return this.mWidgetKey;
    }

    public int getSnapshotRes() {
        return 0;
    }

    @NotNull
    public final String getTAG() {
        return this.TAG;
    }

    public void initView() {
        net.easyconn.custom.home.b.f58460a.a(this.TAG, "生命周期 initView");
    }

    public void p() {
        net.easyconn.custom.home.b.f58460a.a(this.TAG, "生命周期 onResume");
    }

    public final void setEditMode(boolean z6) {
        this.editMode = z6;
    }

    public final void setEditModeListener(@NotNull Function0<Unit> function0) {
        Intrinsics.j(function0, "<set-?>");
        this.editModeListener = function0;
    }

    public final void setMContainerKey(@NotNull String str) {
        Intrinsics.j(str, "<set-?>");
        this.mContainerKey = str;
    }

    public final void setMWidgetKey(@NotNull String str) {
        Intrinsics.j(str, "<set-?>");
        this.mWidgetKey = str;
    }

    public /* synthetic */ BaseWidgetView(Context context, AttributeSet attributeSet, int i7, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i8 & 2) != 0 ? null : attributeSet, (i8 & 4) != 0 ? 0 : i7);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BaseWidgetView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet);
        Intrinsics.j(context, "context");
        String name = getClass().getName();
        Intrinsics.i(name, "javaClass.name");
        this.TAG = name;
        this.mWidgetKey = "";
        this.mContainerKey = "";
        o(getLayoutRes());
        initView();
    }
}
