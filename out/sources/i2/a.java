package i2;

import android.text.InputFilter;
import android.widget.EditText;
import net.easyconn.carman.utils.BacKMirrorTools;

/* JADX INFO: loaded from: classes7.dex */
public interface a {
    String getBtnText();

    BacKMirrorTools.EditFinishCallBack getCallBack();

    InputFilter[] getFilters();

    String getHint();

    int getInputType();

    int getMinLen();

    String getText();

    int getViewId();

    void onEditContentChange(String str, int i7, int i8);

    void setFocus(boolean z6);

    default void syncView(EditText editText) {
    }
}
