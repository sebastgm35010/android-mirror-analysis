package net.easyconn.carman.utils;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.text.InputFilter;
import android.util.Pair;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.EditText;
import android.widget.TextView;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import j4.r;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import l2.l;
import net.easyconn.carman.common.base.BaseActivity;
import net.easyconn.carman.common.base.BaseProjectableActivity;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\u0018\u0000 \u00032\u00020\u0001:\u0003\u0003\u0004\u0005B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0006"}, d2 = {"Lnet/easyconn/carman/utils/BacKMirrorTools;", "", "()V", "Companion", "EditFinishCallBack", "MyOnScrollListener", "module_common_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class BacKMirrorTools {
    private static final int RECEIVE_SELECTION_TIME = 200;
    private static int endTmp;

    @Nullable
    private static EditFinishCallBack sCallBack;

    @Nullable
    private static TextView sEditText;

    @Nullable
    private static l sInputObject;
    private static long startCarKeyboardTime;
    private static int startTmp;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String TAG = "BacKMirrorTools";

    @Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\t\n\u0002\b\u0012\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\bl\u0010/J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0007\u0010\u0006J'\u0010\r\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ3\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0012\u001a\u00020\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J+\u0010\u001b\u001a\u00020\n2\u0012\b\u0001\u0010\u0019\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0018\u00010\u00172\u0006\u0010\u001a\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u001d\u0010\u0006J\u001f\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u001e2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u001f\u0010 J'\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u001e2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b\u001f\u0010#J9\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u001e2\b\u0010\u0011\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0012\u001a\u00020\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b\u001f\u0010$J1\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u001e2\b\u0010\u0011\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0012\u001a\u00020\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u001f\u0010%J\u001f\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u001f\u0010&J9\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0012\u001a\u00020\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b\u001f\u0010'J\u0015\u0010*\u001a\u00020!2\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b*\u0010+J\u0015\u0010*\u001a\u00020!2\u0006\u0010,\u001a\u00020\u001e¢\u0006\u0004\b*\u0010-J\r\u0010.\u001a\u00020\u0004¢\u0006\u0004\b.\u0010/J\r\u00100\u001a\u00020\u0004¢\u0006\u0004\b0\u0010/J'\u00104\u001a\u00020\u00042\u0018\u00103\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0201¢\u0006\u0004\b4\u00105J\r\u00106\u001a\u00020\u0004¢\u0006\u0004\b6\u0010/J\u001d\u00109\u001a\u00020\u00042\u0006\u00107\u001a\u00020\n2\u0006\u00108\u001a\u00020\n¢\u0006\u0004\b9\u0010:J\u0015\u0010<\u001a\u00020\u00042\u0006\u0010;\u001a\u00020\b¢\u0006\u0004\b<\u0010=J\u001d\u0010@\u001a\u00020\u00042\u0006\u0010>\u001a\u00020\n2\u0006\u0010?\u001a\u00020\n¢\u0006\u0004\b@\u0010:J\u0015\u0010C\u001a\u00020\u00042\u0006\u0010B\u001a\u00020A¢\u0006\u0004\bC\u0010DR\u001a\u0010E\u001a\u00020\b8\u0006X\u0086D¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR$\u0010I\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR$\u0010O\u001a\u0004\u0018\u00010\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR$\u0010U\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR\"\u0010\\\u001a\u00020[8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR\"\u0010b\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bb\u0010c\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR\"\u0010h\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bh\u0010c\u001a\u0004\bi\u0010e\"\u0004\bj\u0010gR\u0014\u0010k\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\bk\u0010c¨\u0006m"}, d2 = {"Lnet/easyconn/carman/utils/BacKMirrorTools$Companion;", "", "Landroid/widget/EditText;", "mEditText", "", "disableCopyAndPaste", "(Landroid/widget/EditText;)V", "disableCustomSelect", "", "content", "", TtmlNode.START, "stop", "inputSyncForPXC", "(Ljava/lang/String;II)V", "Ll2/l;", "inputObject", "btnText", "minLen", "Lnet/easyconn/carman/utils/BacKMirrorTools$EditFinishCallBack;", "callBack", "softInputSwitcher", "(Ll2/l;Ljava/lang/String;ILnet/easyconn/carman/utils/BacKMirrorTools$EditFinishCallBack;)V", "", "Landroid/text/InputFilter;", "filters", "defaultLen", "getMaxInput", "([Landroid/text/InputFilter;I)I", "hidePopSelect", "Landroid/widget/TextView;", "registSoftInput", "(Landroid/widget/TextView;Lnet/easyconn/carman/utils/BacKMirrorTools$EditFinishCallBack;)V", "", TypedValues.Custom.S_BOOLEAN, "(Landroid/widget/TextView;Lnet/easyconn/carman/utils/BacKMirrorTools$EditFinishCallBack;Z)V", "(Landroid/widget/TextView;Ljava/lang/String;ILnet/easyconn/carman/utils/BacKMirrorTools$EditFinishCallBack;Z)V", "(Landroid/widget/TextView;Ljava/lang/String;ILnet/easyconn/carman/utils/BacKMirrorTools$EditFinishCallBack;)V", "(Ll2/l;Lnet/easyconn/carman/utils/BacKMirrorTools$EditFinishCallBack;)V", "(Ll2/l;Ljava/lang/String;ILnet/easyconn/carman/utils/BacKMirrorTools$EditFinishCallBack;Z)V", "Landroid/content/Context;", "context", "isFromPhoneLayer", "(Landroid/content/Context;)Z", "view", "(Landroid/widget/TextView;)Z", "unRegitSoftInput", "()V", "stopSafeDriveOverlay", "Ljava/util/ArrayList;", "Landroid/util/Pair;", "datas", "sendListToCover", "(Ljava/util/ArrayList;)V", "sendNoResultToCover", "startOld", "stopOld", "onReceiveInputSelection", "(II)V", "text", "onReceiveInputTextChange", "(Ljava/lang/String;)V", "actionId", "keyCode", "onReceiveInputTextAction", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "addOnCloseInputWhenScrolled", "(Landroidx/recyclerview/widget/RecyclerView;)V", "TAG", "Ljava/lang/String;", "getTAG", "()Ljava/lang/String;", "sInputObject", "Ll2/l;", "getSInputObject", "()Ll2/l;", "setSInputObject", "(Ll2/l;)V", "sEditText", "Landroid/widget/TextView;", "getSEditText", "()Landroid/widget/TextView;", "setSEditText", "(Landroid/widget/TextView;)V", "sCallBack", "Lnet/easyconn/carman/utils/BacKMirrorTools$EditFinishCallBack;", "getSCallBack", "()Lnet/easyconn/carman/utils/BacKMirrorTools$EditFinishCallBack;", "setSCallBack", "(Lnet/easyconn/carman/utils/BacKMirrorTools$EditFinishCallBack;)V", "", "startCarKeyboardTime", "J", "getStartCarKeyboardTime", "()J", "setStartCarKeyboardTime", "(J)V", "startTmp", "I", "getStartTmp", "()I", "setStartTmp", "(I)V", "endTmp", "getEndTmp", "setEndTmp", "RECEIVE_SELECTION_TIME", "<init>", "module_common_release"}, k = 1, mv = {1, 9, 0})
    @SourceDebugExtension({"SMAP\nBacKMirrorTools.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BacKMirrorTools.kt\nnet/easyconn/carman/utils/BacKMirrorTools$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,462:1\n1#2:463\n1855#3,2:464\n*S KotlinDebug\n*F\n+ 1 BacKMirrorTools.kt\nnet/easyconn/carman/utils/BacKMirrorTools$Companion\n*L\n362#1:464,2\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @SuppressLint({"PrivateApi"})
        private final void disableCopyAndPaste(EditText mEditText) {
            try {
                Field declaredField = TextView.class.getDeclaredField("mEditor");
                Intrinsics.i(declaredField, "getDeclaredField(...)");
                declaredField.setAccessible(true);
                Object obj = declaredField.get(mEditText);
                Class<?> cls = Class.forName("android.widget.Editor");
                Field declaredField2 = cls.getDeclaredField("mInsertionControllerEnabled");
                Intrinsics.i(declaredField2, "getDeclaredField(...)");
                declaredField2.setAccessible(true);
                Boolean bool = Boolean.FALSE;
                declaredField2.set(obj, bool);
                Field declaredField3 = cls.getDeclaredField("mSelectionControllerEnabled");
                Intrinsics.i(declaredField3, "getDeclaredField(...)");
                declaredField3.setAccessible(true);
                declaredField3.set(obj, bool);
            } catch (Exception e7) {
                L.e(getTAG(), "e = " + e7);
            }
        }

        private final void disableCustomSelect(EditText mEditText) {
            ActionMode.Callback callback = new ActionMode.Callback() { // from class: net.easyconn.carman.utils.BacKMirrorTools$Companion$disableCustomSelect$callBack$1
                @Override // android.view.ActionMode.Callback
                public boolean onActionItemClicked(@Nullable ActionMode mode, @Nullable MenuItem item) {
                    return false;
                }

                @Override // android.view.ActionMode.Callback
                public boolean onCreateActionMode(@Nullable ActionMode mode, @Nullable Menu menu) {
                    L.d(BacKMirrorTools.INSTANCE.getTAG(), "onCreateActionMode");
                    return false;
                }

                @Override // android.view.ActionMode.Callback
                public void onDestroyActionMode(@Nullable ActionMode mode) {
                }

                @Override // android.view.ActionMode.Callback
                public boolean onPrepareActionMode(@Nullable ActionMode mode, @Nullable Menu menu) {
                    L.d(BacKMirrorTools.INSTANCE.getTAG(), "onCreateActionMode");
                    return false;
                }
            };
            mEditText.setCustomSelectionActionModeCallback(callback);
            mEditText.setCustomInsertionActionModeCallback(callback);
        }

        private final int getMaxInput(@Nullable InputFilter[] filters, int defaultLen) {
            List<InputFilter> listH;
            if (filters != null && (listH = ArraysKt___ArraysKt.H(filters)) != null) {
                for (InputFilter inputFilter : listH) {
                    if (inputFilter instanceof InputFilter.LengthFilter) {
                        return ((InputFilter.LengthFilter) inputFilter).getMax();
                    }
                }
            }
            return defaultLen;
        }

        private final void inputSyncForPXC(String content, int start, int stop) {
            net.easyconn.carman.sdk_communication.b0 b0VarM = net.easyconn.carman.sdk_communication.h0.k(net.easyconn.carman.common.base.x.a()).m();
            Intrinsics.i(b0VarM, "getPXCForCar(...)");
            if (b0VarM.S0()) {
                j4.u uVar = new j4.u(net.easyconn.carman.common.base.x.a());
                uVar.a(content);
                L.d(getTAG(), "send editText = " + content);
                b0VarM.e(uVar);
                j4.s sVar = new j4.s(net.easyconn.carman.common.base.x.a());
                sVar.a(start);
                sVar.b(stop);
                L.d(getTAG(), "send start = " + start + ",stop = " + stop);
                b0VarM.e(sVar);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onReceiveInputSelection$lambda$3$lambda$2(TextView it, Ref.IntRef start, Ref.IntRef stop) {
            int length;
            Intrinsics.j(it, "$it");
            Intrinsics.j(start, "$start");
            Intrinsics.j(stop, "$stop");
            EditText editText = (EditText) it;
            editText.setCursorVisible(true);
            Companion companion = BacKMirrorTools.INSTANCE;
            int maxInput = companion.getMaxInput(editText.getFilters(), editText.getText().length());
            int i7 = start.f49117b;
            if (i7 >= maxInput) {
                length = maxInput;
            } else {
                length = i7 >= editText.getText().length() ? editText.getText().length() : start.f49117b;
            }
            int i8 = stop.f49117b;
            if (i8 < maxInput) {
                maxInput = i8 >= editText.getText().length() ? editText.getText().length() : stop.f49117b;
            }
            if (!editText.isAttachedToWindow()) {
                L.d(companion.getTAG(), "not attach window");
                return;
            }
            editText.setSelection(length, maxInput);
            EditFinishCallBack sCallBack = companion.getSCallBack();
            if (sCallBack != null) {
                sCallBack.onSelectionChange(length, maxInput);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onReceiveInputTextAction$lambda$8$lambda$7(int i7, TextView it) {
            Intrinsics.j(it, "$it");
            if (i7 == 4) {
                Companion companion = BacKMirrorTools.INSTANCE;
                L.d(companion.getTAG(), "receive event hide softInput");
                EditFinishCallBack sCallBack = companion.getSCallBack();
                if (sCallBack != null) {
                    sCallBack.onHideSoftInput();
                    return;
                }
                return;
            }
            if (it.isAttachedToWindow()) {
                it.onEditorAction(2);
                EditFinishCallBack sCallBack2 = BacKMirrorTools.INSTANCE.getSCallBack();
                if (sCallBack2 != null) {
                    sCallBack2.onEditDown();
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onReceiveInputTextChange$lambda$6$lambda$5(TextView it, String text) {
            Intrinsics.j(it, "$it");
            Intrinsics.j(text, "$text");
            Companion companion = BacKMirrorTools.INSTANCE;
            int maxInput = companion.getMaxInput(it.getFilters(), text.length());
            if (maxInput >= text.length()) {
                maxInput = text.length();
            }
            if (it.isAttachedToWindow()) {
                it.setText(text.subSequence(0, maxInput));
            } else {
                L.d(companion.getTAG(), "not attach window");
            }
            if (it.getText() != null) {
                CharSequence text2 = it.getText();
                Intrinsics.i(text2, "getText(...)");
                if (text2.length() > 0) {
                    it.setCursorVisible(false);
                }
            }
        }

        private final void softInputSwitcher(l inputObject, String btnText, int minLen, EditFinishCallBack callBack) {
            if (inputObject.a()) {
                EventBus.getDefault().post(new g2.a(1010, new EditTextBackMirror(inputObject, btnText, minLen, callBack)));
            } else {
                EventBus.getDefault().post(new g2.a(1010, new TextViewBackMirror(inputObject, btnText, callBack)));
            }
        }

        public final void addOnCloseInputWhenScrolled(@NotNull RecyclerView recyclerView) {
            Intrinsics.j(recyclerView, "recyclerView");
            recyclerView.addOnScrollListener(new MyOnScrollListener());
        }

        public final int getEndTmp() {
            return BacKMirrorTools.endTmp;
        }

        @Nullable
        public final EditFinishCallBack getSCallBack() {
            return BacKMirrorTools.sCallBack;
        }

        @Nullable
        public final TextView getSEditText() {
            return BacKMirrorTools.sEditText;
        }

        @Nullable
        public final l getSInputObject() {
            return BacKMirrorTools.sInputObject;
        }

        public final long getStartCarKeyboardTime() {
            return BacKMirrorTools.startCarKeyboardTime;
        }

        public final int getStartTmp() {
            return BacKMirrorTools.startTmp;
        }

        @NotNull
        public final String getTAG() {
            return BacKMirrorTools.TAG;
        }

        public final void hidePopSelect(@NotNull EditText mEditText) {
            Intrinsics.j(mEditText, "mEditText");
            mEditText.setLongClickable(false);
            disableCopyAndPaste(mEditText);
            disableCustomSelect(mEditText);
        }

        public final boolean isFromPhoneLayer(@NotNull Context context) {
            Intrinsics.j(context, "context");
            return context instanceof Activity;
        }

        public final void onReceiveInputSelection(int startOld, int stopOld) {
            final Ref.IntRef intRef = new Ref.IntRef();
            intRef.f49117b = startOld;
            final Ref.IntRef intRef2 = new Ref.IntRef();
            intRef2.f49117b = stopOld;
            if (System.currentTimeMillis() - getStartCarKeyboardTime() < 200) {
                if (getSEditText() instanceof EditText) {
                    TextView sEditText = getSEditText();
                    Intrinsics.h(sEditText, "null cannot be cast to non-null type android.widget.EditText");
                    if (((EditText) sEditText).isAttachedToWindow()) {
                        intRef.f49117b = getStartTmp();
                        intRef2.f49117b = getEndTmp();
                    }
                }
                L.e(getTAG(), "skip onReceiveInputSelection start:" + intRef.f49117b + ",stop:" + intRef2.f49117b);
            }
            L.d(getTAG(), "onReceiveInputSelection start:" + intRef.f49117b + ",stop:" + intRef2.f49117b);
            final TextView sEditText2 = getSEditText();
            if (sEditText2 != null && (sEditText2 instanceof EditText) && ((EditText) sEditText2).isAttachedToWindow()) {
                sEditText2.post(new Runnable() { // from class: net.easyconn.carman.utils.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        BacKMirrorTools.Companion.onReceiveInputSelection$lambda$3$lambda$2(sEditText2, intRef, intRef2);
                    }
                });
            }
        }

        public final void onReceiveInputTextAction(int actionId, final int keyCode) {
            L.d(getTAG(), "onReceiveInputTextAction actionId:" + actionId + ",keyCode:" + keyCode);
            final TextView sEditText = getSEditText();
            if (sEditText != null) {
                sEditText.post(new Runnable() { // from class: net.easyconn.carman.utils.g
                    @Override // java.lang.Runnable
                    public final void run() {
                        BacKMirrorTools.Companion.onReceiveInputTextAction$lambda$8$lambda$7(keyCode, sEditText);
                    }
                });
            }
        }

        public final void onReceiveInputTextChange(@NotNull final String text) {
            Intrinsics.j(text, "text");
            L.d(getTAG(), "onReceiveInputTextChange text:" + text);
            final TextView sEditText = getSEditText();
            if (sEditText != null) {
                sEditText.post(new Runnable() { // from class: net.easyconn.carman.utils.h
                    @Override // java.lang.Runnable
                    public final void run() {
                        BacKMirrorTools.Companion.onReceiveInputTextChange$lambda$6$lambda$5(sEditText, text);
                    }
                });
            }
            EditFinishCallBack sCallBack = getSCallBack();
            if (sCallBack != null) {
                sCallBack.onTextChanged(text);
            }
        }

        public final void registSoftInput(@NotNull l inputObject, @Nullable String btnText, int minLen, @Nullable EditFinishCallBack callBack, boolean z6) {
            String strA;
            Intrinsics.j(inputObject, "inputObject");
            setSInputObject(inputObject);
            setSCallBack(callBack);
            if (inputObject.a()) {
                inputObject.f(true);
                inputObject.requestFocus();
            }
            net.easyconn.carman.sdk_communication.b0 b0VarM = net.easyconn.carman.sdk_communication.h0.k(net.easyconn.carman.common.base.x.a()).m();
            Intrinsics.i(b0VarM, "getPXCForCar(...)");
            if (!isFromPhoneLayer(inputObject.getContext())) {
                if (b0VarM.S0()) {
                    if (!net.easyconn.carman.common.bluetoothpair.p.N().T()) {
                        j4.t tVar = new j4.t(net.easyconn.carman.common.base.x.a());
                        tVar.c(inputObject.getInputType());
                        tVar.b(3);
                        tVar.e(inputObject.getText().toString());
                        b0VarM.e(tVar);
                        L.d(getTAG(), "");
                        setStartTmp(inputObject.d());
                        setEndTmp(inputObject.c());
                        if (inputObject.a() && (strA = tVar.a()) != null && !StringsKt__StringsKt.c0(strA) && inputObject.g()) {
                            if (inputObject.d() == -1 || inputObject.c() == -1) {
                                inputObject.e(tVar.a().length());
                            } else {
                                inputObject.setSelection(getStartTmp(), getEndTmp());
                            }
                        }
                        String strA2 = tVar.a();
                        Intrinsics.i(strA2, "getRawText(...)");
                        inputSyncForPXC(strA2, getStartTmp(), getEndTmp());
                    }
                    if (callBack != null) {
                        callBack.setShadeState(false);
                    }
                    setStartCarKeyboardTime(System.currentTimeMillis());
                } else if (BaseProjectableActivity.v()) {
                    softInputSwitcher(inputObject, btnText, minLen, callBack);
                }
            }
            if (z6 && inputObject.a() && !b0VarM.S0()) {
                softInputSwitcher(inputObject, btnText, minLen, callBack);
            }
        }

        public final void sendListToCover(@NotNull ArrayList<Pair<String, String>> datas) {
            Intrinsics.j(datas, "datas");
            EventBus.getDefault().post(new g2.a(1013, datas));
        }

        public final void sendNoResultToCover() {
            EventBus.getDefault().post(new g2.a(1014, null));
        }

        public final void setEndTmp(int i7) {
            BacKMirrorTools.endTmp = i7;
        }

        public final void setSCallBack(@Nullable EditFinishCallBack editFinishCallBack) {
            BacKMirrorTools.sCallBack = editFinishCallBack;
        }

        public final void setSEditText(@Nullable TextView textView) {
            BacKMirrorTools.sEditText = textView;
        }

        public final void setSInputObject(@Nullable l lVar) {
            BacKMirrorTools.sInputObject = lVar;
        }

        public final void setStartCarKeyboardTime(long j7) {
            BacKMirrorTools.startCarKeyboardTime = j7;
        }

        public final void setStartTmp(int i7) {
            BacKMirrorTools.startTmp = i7;
        }

        public final void stopSafeDriveOverlay() {
            EventBus.getDefault().post(new g2.a(1012));
            net.easyconn.carman.sdk_communication.b0 b0VarM = net.easyconn.carman.sdk_communication.h0.k(net.easyconn.carman.common.base.x.a()).m();
            Intrinsics.i(b0VarM, "getPXCForCar(...)");
            if (b0VarM.S0()) {
                b0VarM.e(new r(net.easyconn.carman.common.base.x.a()));
            }
        }

        public final void unRegitSoftInput() {
            setSInputObject(null);
            setSEditText(null);
            setSCallBack(null);
            stopSafeDriveOverlay();
        }

        private Companion() {
        }

        public final boolean isFromPhoneLayer(@NotNull TextView view) {
            Intrinsics.j(view, "view");
            return view.getContext() instanceof BaseActivity;
        }

        public final void registSoftInput(@NotNull l inputObject, @Nullable EditFinishCallBack callBack) {
            Intrinsics.j(inputObject, "inputObject");
            registSoftInput(inputObject, "", 0, callBack, false);
        }

        public final void registSoftInput(@NotNull TextView mEditText, @Nullable EditFinishCallBack callBack) {
            Intrinsics.j(mEditText, "mEditText");
            registSoftInput(mEditText, "", 0, callBack);
        }

        public final void registSoftInput(@NotNull TextView mEditText, @Nullable EditFinishCallBack callBack, boolean z6) {
            Intrinsics.j(mEditText, "mEditText");
            registSoftInput(mEditText, "", 0, callBack, z6);
        }

        public final void registSoftInput(@NotNull TextView mEditText, @Nullable String btnText, int minLen, @Nullable EditFinishCallBack callBack, boolean z6) {
            String strA;
            Intrinsics.j(mEditText, "mEditText");
            setSEditText(mEditText);
            setSCallBack(callBack);
            boolean z7 = mEditText instanceof EditText;
            if (z7) {
                ((EditText) mEditText).setCursorVisible(true);
                mEditText.requestFocus();
            }
            net.easyconn.carman.sdk_communication.b0 b0VarM = net.easyconn.carman.sdk_communication.h0.k(net.easyconn.carman.common.base.x.a()).m();
            Intrinsics.i(b0VarM, "getPXCForCar(...)");
            if (!isFromPhoneLayer(mEditText)) {
                if (b0VarM.S0()) {
                    j4.t tVar = new j4.t(net.easyconn.carman.common.base.x.a());
                    tVar.c(mEditText.getInputType());
                    tVar.b(6);
                    CharSequence text = mEditText.getText();
                    tVar.e(text != null ? text.toString() : null);
                    tVar.d(getMaxInput(mEditText.getFilters(), 0));
                    b0VarM.e(tVar);
                    L.d(getTAG(), "");
                    setStartTmp(mEditText.getSelectionStart());
                    setEndTmp(mEditText.getSelectionEnd());
                    if ((mEditText instanceof EditText) && (strA = tVar.a()) != null && !StringsKt__StringsKt.c0(strA)) {
                        EditText editText = (EditText) mEditText;
                        if (editText.isAttachedToWindow()) {
                            if (editText.getSelectionStart() != -1 && editText.getSelectionEnd() != -1) {
                                editText.setSelection(getStartTmp(), getEndTmp());
                            } else {
                                editText.setSelection(tVar.a().length());
                            }
                        }
                    }
                    String strA2 = tVar.a();
                    Intrinsics.i(strA2, "getRawText(...)");
                    inputSyncForPXC(strA2, getStartTmp(), getEndTmp());
                    if (callBack != null) {
                        callBack.setShadeState(false);
                    }
                    setStartCarKeyboardTime(System.currentTimeMillis());
                } else if (BaseProjectableActivity.v()) {
                    softInputSwitcher(new l2.m(mEditText), btnText, minLen, callBack);
                }
            }
            if (z6 && z7 && !b0VarM.S0()) {
                softInputSwitcher(new l2.m(mEditText), btnText, minLen, callBack);
            }
        }

        public final void registSoftInput(@NotNull TextView mEditText, @Nullable String btnText, int minLen, @Nullable EditFinishCallBack callBack) {
            Intrinsics.j(mEditText, "mEditText");
            setSEditText(mEditText);
            registSoftInput((l) new l2.m(mEditText), "", 0, callBack, false);
        }
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH&J\b\u0010\u000b\u001a\u00020\bH&J\u0018\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\nH&J(\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\nH\u0016J\u0012\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0014H&J\u0010\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0003H&¨\u0006\u0017"}, d2 = {"Lnet/easyconn/carman/utils/BacKMirrorTools$EditFinishCallBack;", "", "getShadeState", "", "onEditDown", "", "onHideSoftInput", "onItemClick", "Ljava/lang/Void;", "position", "", "onLoadMore", "onSelectionChange", TtmlNode.START, TtmlNode.END, "onTextChanged", "text", "", TtmlNode.ANNOTATION_POSITION_BEFORE, "count", "", "setShadeState", "isShow", "module_common_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface EditFinishCallBack {

        @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
        public static final class DefaultImpls {
            public static void onHideSoftInput(@NotNull EditFinishCallBack editFinishCallBack) {
            }

            public static void onTextChanged(@NotNull EditFinishCallBack editFinishCallBack, @NotNull CharSequence text, int i7, int i8, int i9) {
                Intrinsics.j(text, "text");
            }
        }

        boolean getShadeState();

        void onEditDown();

        void onHideSoftInput();

        @NotNull
        Void onItemClick(int position);

        @NotNull
        Void onLoadMore();

        void onSelectionChange(int start, int end);

        void onTextChanged(@NotNull CharSequence text, int start, int before, int count);

        void onTextChanged(@Nullable String text);

        void setShadeState(boolean isShow);
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, d2 = {"Lnet/easyconn/carman/utils/BacKMirrorTools$MyOnScrollListener;", "Landroidx/recyclerview/widget/RecyclerView$OnScrollListener;", "()V", "onScrollStateChanged", "", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "newState", "", "module_common_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    private static final class MyOnScrollListener extends RecyclerView.OnScrollListener {
        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(@NotNull RecyclerView recyclerView, int newState) {
            Intrinsics.j(recyclerView, "recyclerView");
            super.onScrollStateChanged(recyclerView, newState);
            if (newState == 1) {
                Companion companion = BacKMirrorTools.INSTANCE;
                L.d(companion.getTAG(), "newState = " + newState);
                companion.stopSafeDriveOverlay();
            }
        }
    }
}
