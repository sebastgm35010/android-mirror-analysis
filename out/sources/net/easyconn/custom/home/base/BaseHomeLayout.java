package net.easyconn.custom.home.base;

import android.content.Context;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.blankj.utilcode.util.GsonUtils;
import com.blankj.utilcode.util.SPUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.umeng.analytics.pro.bc;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import net.easyconn.carman.common.stats.EasyDriveProp;
import net.easyconn.custom.home.annotation.HomeContainer;
import net.easyconn.custom.home.annotation.HomeContainerList;
import net.easyconn.custom.home.annotation.HomeLayout;
import net.easyconn.custom.home.annotation.WidgetView;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u0000 u2\u00020\u0001:\u0001vB'\b\u0007\u0012\u0006\u0010o\u001a\u00020n\u0012\n\b\u0002\u0010q\u001a\u0004\u0018\u00010p\u0012\b\b\u0002\u0010r\u001a\u00020\u0006¢\u0006\u0004\bs\u0010tJ\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0004¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\r\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002H\u0004¢\u0006\u0004\b\u0016\u0010\u000eJ!\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002H\u0004¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0006¢\u0006\u0004\b\u001a\u0010\bJ\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001f\u0010\u000bJ'\u0010#\u001a\u00020\t2\u0006\u0010 \u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\tH\u0002¢\u0006\u0004\b%\u0010\u000bJ\u000f\u0010&\u001a\u00020\u0006H\u0002¢\u0006\u0004\b&\u0010\bR:\u0010/\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020!0(0'8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R2\u00104\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u001700j\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0017`18\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R>\u0010:\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000200j\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002`18\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b5\u00103\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u001c\u0010?\u001a\n <*\u0004\u0018\u00010;0;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\"\u0010C\u001a\u00020@8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\u001b\u0010J\u001a\u00020\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010\bR\"\u0010P\u001a\u00020\u00028\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010\u0015R*\u0010U\u001a\u00020@2\u0006\u0010Q\u001a\u00020@8\u0004@DX\u0084\u000e¢\u0006\u0012\n\u0004\bR\u0010B\u001a\u0004\bS\u0010D\"\u0004\bT\u0010FR?\u0010_\u001a\u001f\u0012\u0013\u0012\u00110@¢\u0006\f\bW\u0012\b\bX\u0012\u0004\b\b(U\u0012\u0004\u0012\u00020\t\u0018\u00010V8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R\u001b\u0010b\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b`\u0010H\u001a\u0004\ba\u0010\bR$\u0010i\u001a\u0004\u0018\u00010\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bc\u0010d\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR.\u0010m\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\t0V8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bj\u0010Z\u001a\u0004\bk\u0010\\\"\u0004\bl\u0010^¨\u0006w"}, d2 = {"Lnet/easyconn/custom/home/base/BaseHomeLayout;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "containerKey", bc.aN, "(Ljava/lang/String;)Ljava/lang/String;", "", "getLayoutRes", "()I", "", "initView", "()V", "widgetKey", "y", "(Ljava/lang/String;Ljava/lang/String;)V", "Landroid/view/ViewGroup;", TtmlNode.RUBY_CONTAINER, "x", "(Landroid/view/ViewGroup;Ljava/lang/String;Ljava/lang/String;)V", "containerViewName", bc.aJ, "(Ljava/lang/String;)V", bc.aH, "Lnet/easyconn/custom/home/base/BaseWidgetView;", "r", "(Ljava/lang/String;Ljava/lang/String;)Lnet/easyconn/custom/home/base/BaseWidgetView;", "getScreenWidth", "layoutRes", "Landroid/view/View;", bc.aK, "(I)Landroid/view/View;", "getContainers", "key", "Lp5/a;", "containerProp", "q", "(Ljava/lang/String;Landroid/view/ViewGroup;Lp5/a;)V", "w", "getSDkElementWidth", "", "Lkotlin/Triple;", "b", "Ljava/util/List;", "getContainerTriples", "()Ljava/util/List;", "setContainerTriples", "(Ljava/util/List;)V", "containerTriples", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "f0", "Ljava/util/HashMap;", "widgetMap", "g0", "getWidgetConfig", "()Ljava/util/HashMap;", "setWidgetConfig", "(Ljava/util/HashMap;)V", "widgetConfig", "Lnet/easyconn/custom/home/annotation/HomeLayout;", "kotlin.jvm.PlatformType", "h0", "Lnet/easyconn/custom/home/annotation/HomeLayout;", "annotation", "", "i0", "Z", "isLand", "()Z", "setLand", "(Z)V", "j0", "Lkotlin/Lazy;", "getElementWidth", "elementWidth", "k0", "Ljava/lang/String;", "getKEY_HOME_LAYOUT", "()Ljava/lang/String;", "setKEY_HOME_LAYOUT", "KEY_HOME_LAYOUT", EasyDriveProp.VALUE, "l0", "getEditMode", "setEditMode", "editMode", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "m0", "Lkotlin/jvm/functions/Function1;", "getEditModeChangeListener", "()Lkotlin/jvm/functions/Function1;", "setEditModeChangeListener", "(Lkotlin/jvm/functions/Function1;)V", "editModeChangeListener", "n0", "getWidgetMargin", "widgetMargin", "o0", "Landroid/view/View;", "getSelectView", "()Landroid/view/View;", "setSelectView", "(Landroid/view/View;)V", "selectView", "p0", "getOnClickDelete", "setOnClickDelete", "onClickDelete", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "q0", bc.aB, "module_custom_home_release"}, k = 1, mv = {1, 5, 1})
public abstract class BaseHomeLayout extends ConstraintLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private List containerTriples;

    /* JADX INFO: renamed from: f0, reason: collision with root package name and from kotlin metadata */
    private HashMap widgetMap;

    /* JADX INFO: renamed from: g0, reason: collision with root package name and from kotlin metadata */
    private HashMap widgetConfig;

    /* JADX INFO: renamed from: h0, reason: collision with root package name and from kotlin metadata */
    private final HomeLayout annotation;

    /* JADX INFO: renamed from: i0, reason: collision with root package name and from kotlin metadata */
    private boolean isLand;

    /* JADX INFO: renamed from: j0, reason: collision with root package name and from kotlin metadata */
    private final Lazy elementWidth;

    /* JADX INFO: renamed from: k0, reason: collision with root package name and from kotlin metadata */
    private String KEY_HOME_LAYOUT;

    /* JADX INFO: renamed from: l0, reason: collision with root package name and from kotlin metadata */
    private boolean editMode;

    /* JADX INFO: renamed from: m0, reason: collision with root package name and from kotlin metadata */
    private Function1 editModeChangeListener;

    /* JADX INFO: renamed from: n0, reason: collision with root package name and from kotlin metadata */
    private final Lazy widgetMargin;

    /* JADX INFO: renamed from: o0, reason: collision with root package name and from kotlin metadata */
    private View selectView;

    /* JADX INFO: renamed from: p0, reason: collision with root package name and from kotlin metadata */
    public Function1 onClickDelete;

    static final class b extends Lambda implements Function1 {
        b() {
            super(1);
        }

        public final void a(InterceptFrameLayout it) {
            Intrinsics.j(it, "it");
            Log.i(" zmin ", "basehomelayout 长按事件触发");
            BaseHomeLayout.this.z(it.getContainerKey());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((InterceptFrameLayout) obj);
            return Unit.f48771a;
        }
    }

    static final class c extends Lambda implements Function1 {
        c() {
            super(1);
        }

        public final void a(InterceptFrameLayout it) {
            Intrinsics.j(it, "it");
            BaseHomeLayout.this.y(it.getContainerKey(), BaseHomeLayout.this.u(it.getContainerKey()));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((InterceptFrameLayout) obj);
            return Unit.f48771a;
        }
    }

    static final class d extends Lambda implements Function1 {
        d() {
            super(1);
        }

        public final void a(InterceptFrameLayout it) {
            Intrinsics.j(it, "it");
            BaseHomeLayout.this.x(it, it.getContainerKey(), BaseHomeLayout.this.u(it.getContainerKey()));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((InterceptFrameLayout) obj);
            return Unit.f48771a;
        }
    }

    static final class e extends Lambda implements Function0 {
        e() {
            super(0);
        }

        public final int f() {
            return BaseHomeLayout.this.getSDkElementWidth();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            return Integer.valueOf(f());
        }
    }

    static final class f extends Lambda implements Function0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f58478b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(Context context) {
            super(0);
            this.f58478b = context;
        }

        public final int f() {
            return net.easyconn.custom.home.base.b.a(this.f58478b, 6);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            return Integer.valueOf(f());
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BaseHomeLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.j(context, "context");
    }

    private final void getContainers() throws IllegalAccessException {
        Class<?> superclass = getClass();
        Field[] declaredFields = superclass.getDeclaredFields();
        Intrinsics.i(declaredFields, "javaClass.declaredFields");
        net.easyconn.custom.home.b bVar = net.easyconn.custom.home.b.f58460a;
        String name = superclass.getSuperclass().getName();
        Intrinsics.i(name, "javaClass.superclass.name");
        bVar.d("BaseHomeLayout", name);
        while (superclass.getSuperclass() != null && !Intrinsics.e(superclass.getSuperclass().getName(), "net.easyconn.custom.home.base.BaseHomeLayout")) {
            superclass = superclass.getSuperclass();
            Intrinsics.g(superclass);
            Field[] declaredFields2 = getClass().getSuperclass().getDeclaredFields();
            Intrinsics.i(declaredFields2, "this.javaClass.superclass.declaredFields");
            declaredFields = (Field[]) ArraysKt___ArraysJvmKt.t(declaredFields, declaredFields2);
        }
        int length = declaredFields.length;
        int i7 = 0;
        while (i7 < length) {
            Field field = declaredFields[i7];
            i7++;
            if (field.isAnnotationPresent(HomeContainer.class)) {
                HomeContainer homeContainer = (HomeContainer) field.getAnnotation(HomeContainer.class);
                if (homeContainer == null) {
                    continue;
                } else {
                    final String viewName = field.getName();
                    o5.a aVarSizeType = homeContainer.sizeType();
                    net.easyconn.custom.home.b bVar2 = net.easyconn.custom.home.b.f58460a;
                    bVar2.d("BaseHomeLayout", "key:" + ((Object) viewName) + " type:" + aVarSizeType.name());
                    if (!(field.get(this) instanceof ViewGroup)) {
                        throw new RuntimeException("容器类型有误，需为ViewGroup的子类型");
                    }
                    bVar2.d("BaseHomeLayout", "is ViewGroup");
                    Object obj = field.get(this);
                    if (obj == null) {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup");
                    }
                    ViewGroup viewGroup = (ViewGroup) obj;
                    Intrinsics.i(viewName, "viewName");
                    q(viewName, viewGroup, new p5.a(homeContainer));
                    final String str = getWidgetConfig().get(viewName);
                    bVar2.d("BaseHomeLayout zminfdfdf ", Intrinsics.s("widgetKey:  ", str));
                    if (str == null && homeContainer.defaultWidget().length() > 0) {
                        r(viewName, homeContainer.defaultWidget());
                        s(viewName, homeContainer.defaultWidget());
                    } else if (str != null && str.length() != 0) {
                        r(viewName, str);
                    } else if (homeContainer.canEdit()) {
                        viewGroup.setOnClickListener(new View.OnClickListener() { // from class: net.easyconn.custom.home.base.a
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                BaseHomeLayout.t(this.f58489b, viewName, str, view);
                            }
                        });
                    }
                }
            } else if (field.isAnnotationPresent(HomeContainerList.class)) {
                field.setAccessible(true);
                HomeContainerList homeContainerList = (HomeContainerList) field.getAnnotation(HomeContainerList.class);
                if (homeContainerList != null) {
                    String name2 = field.getName();
                    o5.a aVarSizeType2 = homeContainerList.sizeType();
                    net.easyconn.custom.home.b.f58460a.d("BaseHomeLayout", "key:" + ((Object) name2) + " type:" + aVarSizeType2.name());
                    field.get(this);
                    throw new RuntimeException("容器列表类型有误，需为ContainerList类型");
                }
            } else {
                continue;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getSDkElementWidth() {
        int screenWidth = getScreenWidth();
        int i7 = this.isLand ? 100 : 24;
        int iA = (screenWidth - net.easyconn.custom.home.base.b.a(getContext(), i7)) / 2;
        int iA2 = net.easyconn.custom.home.base.b.a(getContext(), 268);
        net.easyconn.custom.home.b bVar = net.easyconn.custom.home.b.f58460a;
        bVar.d("BaseHomeLayout", "screenWidth " + screenWidth + "px   10dp=" + net.easyconn.custom.home.base.b.a(getContext(), 10) + "px  span:" + i7 + " isLand:" + this.isLand);
        if (iA >= iA2 || iA <= 0) {
            bVar.d("BaseHomeLayout", "elementWidth1 " + iA + "    elementWidth2 " + iA2 + "   选择2");
            return iA2;
        }
        bVar.d("BaseHomeLayout", "elementWidth1 " + iA + "    elementWidth2 " + iA2 + "    选择1");
        return iA;
    }

    private final int getWidgetMargin() {
        return ((Number) this.widgetMargin.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String()).intValue();
    }

    private final void q(String key, ViewGroup container, p5.a containerProp) {
        List list = this.containerTriples;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (Intrinsics.e(((Triple) it.next()).i(), key)) {
                    return;
                }
            }
        }
        this.containerTriples.add(new Triple(key, container, containerProp));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(BaseHomeLayout this$0, String viewName, String str, View view) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.i(viewName, "viewName");
        if (str == null) {
            str = "";
        }
        this$0.y(viewName, str);
    }

    private final View v(int layoutRes) {
        net.easyconn.custom.home.b.f58460a.d("BaseHomeLayout", "inflate");
        View viewInflate = LayoutInflater.from(getContext()).inflate(layoutRes, (ViewGroup) this, true);
        Intrinsics.i(viewInflate, "from(context).inflate(layoutRes, this, true)");
        return viewInflate;
    }

    private final void w() {
        String json = SPUtils.getInstance("CustomHomeSdk").getString(this.KEY_HOME_LAYOUT);
        net.easyconn.custom.home.b bVar = net.easyconn.custom.home.b.f58460a;
        Intrinsics.i(json, "json");
        bVar.d("TAG", Intrinsics.s("loadWidgetConfig.....", json));
        if (json.length() > 0) {
            Object objFromJson = GsonUtils.fromJson(json, (Class<Object>) HashMap.class);
            if (objFromJson == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.util.HashMap<kotlin.String, kotlin.String>{ kotlin.collections.TypeAliasesKt.HashMap<kotlin.String, kotlin.String> }");
            }
            this.widgetConfig = (HashMap) objFromJson;
        }
    }

    @NotNull
    protected final List<Triple<String, ViewGroup, p5.a>> getContainerTriples() {
        return this.containerTriples;
    }

    protected final boolean getEditMode() {
        return this.editMode;
    }

    @Nullable
    public final Function1<Boolean, Unit> getEditModeChangeListener() {
        return this.editModeChangeListener;
    }

    public final int getElementWidth() {
        return ((Number) this.elementWidth.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String()).intValue();
    }

    @NotNull
    protected final String getKEY_HOME_LAYOUT() {
        return this.KEY_HOME_LAYOUT;
    }

    public int getLayoutRes() {
        return 0;
    }

    @NotNull
    public final Function1<ViewGroup, Unit> getOnClickDelete() {
        Function1<ViewGroup, Unit> function1 = this.onClickDelete;
        if (function1 != null) {
            return function1;
        }
        Intrinsics.B("onClickDelete");
        throw null;
    }

    public final int getScreenWidth() {
        Object systemService = getContext().getSystemService("window");
        if (systemService == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.WindowManager");
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) systemService).getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.widthPixels;
    }

    @Nullable
    public final View getSelectView() {
        return this.selectView;
    }

    @NotNull
    protected final HashMap<String, String> getWidgetConfig() {
        return this.widgetConfig;
    }

    public void initView() {
    }

    protected final BaseWidgetView r(String containerKey, String widgetKey) {
        o5.a[] aVarArrSizeTypes;
        Intrinsics.j(containerKey, "containerKey");
        Intrinsics.j(widgetKey, "widgetKey");
        for (Triple triple : this.containerTriples) {
            if (Intrinsics.e(triple.i(), containerKey)) {
                ViewGroup viewGroup = (ViewGroup) triple.j();
                o5.a aVarA = ((p5.a) triple.k()).a();
                InterceptFrameLayout interceptFrameLayout = (InterceptFrameLayout) viewGroup;
                interceptFrameLayout.setAddList(false);
                interceptFrameLayout.setContainerKey(containerKey);
                interceptFrameLayout.setOnLongClickListener(new b());
                interceptFrameLayout.setOnClickListener(new c());
                interceptFrameLayout.setOnClickAddListListener(new d());
                viewGroup.removeAllViews();
                net.easyconn.custom.home.a aVar = net.easyconn.custom.home.a.f58459a;
                Context context = getContext();
                Intrinsics.i(context, "context");
                BaseWidgetView baseWidgetViewA = aVar.a(context, widgetKey);
                Boolean boolValueOf = null;
                if (baseWidgetViewA == null) {
                    return null;
                }
                baseWidgetViewA.setMWidgetKey(widgetKey);
                baseWidgetViewA.setMContainerKey(containerKey);
                this.widgetMap.put(containerKey, baseWidgetViewA);
                WidgetView widgetView = (WidgetView) baseWidgetViewA.getClass().getAnnotation(WidgetView.class);
                if (widgetView != null && (aVarArrSizeTypes = widgetView.sizeTypes()) != null) {
                    boolValueOf = Boolean.valueOf(ArraysKt___ArraysKt.D(aVarArrSizeTypes, aVarA));
                }
                if (Intrinsics.e(boolValueOf, Boolean.TRUE)) {
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                    layoutParams.setMargins(getWidgetMargin(), 0, getWidgetMargin(), getWidgetMargin() * 2);
                    viewGroup.addView(baseWidgetViewA, layoutParams);
                    baseWidgetViewA.p();
                } else {
                    ToastUtils.showShort("容器尺寸不对", new Object[0]);
                }
                return baseWidgetViewA;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    protected final void s(String containerKey, String widgetKey) {
        Intrinsics.j(containerKey, "containerKey");
        Intrinsics.j(widgetKey, "widgetKey");
        this.widgetConfig.put(containerKey, widgetKey);
        SPUtils.getInstance("CustomHomeSdk").put(this.KEY_HOME_LAYOUT, GsonUtils.toJson(this.widgetConfig));
    }

    protected final void setContainerTriples(@NotNull List<Triple<String, ViewGroup, p5.a>> list) {
        Intrinsics.j(list, "<set-?>");
        this.containerTriples = list;
    }

    protected final void setEditMode(boolean z6) {
        Iterator it = this.widgetMap.entrySet().iterator();
        while (it.hasNext()) {
            ((BaseWidgetView) ((Map.Entry) it.next()).getValue()).setEditMode(z6);
        }
        Function1 function1 = this.editModeChangeListener;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(z6));
        }
        this.editMode = z6;
    }

    public final void setEditModeChangeListener(@Nullable Function1<? super Boolean, Unit> function1) {
        this.editModeChangeListener = function1;
    }

    protected final void setKEY_HOME_LAYOUT(@NotNull String str) {
        Intrinsics.j(str, "<set-?>");
        this.KEY_HOME_LAYOUT = str;
    }

    protected final void setLand(boolean z6) {
        this.isLand = z6;
    }

    public final void setOnClickDelete(@NotNull Function1<? super ViewGroup, Unit> function1) {
        Intrinsics.j(function1, "<set-?>");
        this.onClickDelete = function1;
    }

    public final void setSelectView(@Nullable View view) {
        this.selectView = view;
    }

    protected final void setWidgetConfig(@NotNull HashMap<String, String> map) {
        Intrinsics.j(map, "<set-?>");
        this.widgetConfig = map;
    }

    protected final String u(String containerKey) {
        Intrinsics.j(containerKey, "containerKey");
        String mWidgetKey = "";
        for (Map.Entry entry : this.widgetMap.entrySet()) {
            String str = (String) entry.getKey();
            BaseWidgetView baseWidgetView = (BaseWidgetView) entry.getValue();
            if (Intrinsics.e(str, containerKey)) {
                mWidgetKey = baseWidgetView.getMWidgetKey();
            }
        }
        return mWidgetKey;
    }

    public void x(ViewGroup container, String containerKey, String widgetKey) {
        Intrinsics.j(container, "container");
        Intrinsics.j(containerKey, "containerKey");
        Intrinsics.j(widgetKey, "widgetKey");
    }

    public void y(String containerKey, String widgetKey) {
        Intrinsics.j(containerKey, "containerKey");
        Intrinsics.j(widgetKey, "widgetKey");
    }

    public void z(String containerViewName) {
        Intrinsics.j(containerViewName, "containerViewName");
    }

    public /* synthetic */ BaseHomeLayout(Context context, AttributeSet attributeSet, int i7, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i8 & 2) != 0 ? null : attributeSet, (i8 & 4) != 0 ? 0 : i7);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BaseHomeLayout(@NotNull Context context, @Nullable AttributeSet attributeSet, int i7) throws IllegalAccessException {
        super(context, attributeSet);
        Intrinsics.j(context, "context");
        this.containerTriples = new ArrayList();
        this.widgetMap = new HashMap();
        this.widgetConfig = new HashMap();
        this.annotation = (HomeLayout) getClass().getAnnotation(HomeLayout.class);
        this.isLand = true;
        this.elementWidth = LazyKt__LazyJVMKt.b(new e());
        this.KEY_HOME_LAYOUT = "";
        this.widgetMargin = LazyKt__LazyJVMKt.b(new f(context));
        net.easyconn.custom.home.b.f58460a.d("BaseHomeLayout", "base init");
        int layoutRes = getLayoutRes();
        if (layoutRes != 0) {
            v(layoutRes);
        }
        w();
        initView();
        getContainers();
    }
}
