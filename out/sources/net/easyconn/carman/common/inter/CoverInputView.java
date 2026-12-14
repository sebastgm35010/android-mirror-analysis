package net.easyconn.carman.common.inter;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Pair;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import net.easyconn.carman.common.view.CoverStateView;

/* JADX INFO: loaded from: classes7.dex */
public abstract class CoverInputView extends CoverStateView {
    public CoverInputView(@NonNull Context context) {
        super(context);
    }

    public abstract void clearInputContent();

    public abstract String getInputContent();

    @IdRes
    public abstract int getInputId();

    public abstract void sendDatas(ArrayList<Pair<String, String>> arrayList);

    public abstract void setShadeState(boolean z6);

    public abstract void showSoftInput();

    public CoverInputView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public CoverInputView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
    }
}
