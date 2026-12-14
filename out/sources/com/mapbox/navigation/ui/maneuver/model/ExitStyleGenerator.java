package com.mapbox.navigation.ui.maneuver.model;

import android.content.res.Resources;
import android.text.SpannableStringBuilder;
import android.text.style.ImageSpan;
import android.widget.TextView;
import com.mapbox.navigation.ui.utils.internal.extensions.BitmapEx;
import com.mapbox.navigation.ui.utils.internal.extensions.TextViewEx;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J&\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f¨\u0006\r"}, d2 = {"Lcom/mapbox/navigation/ui/maneuver/model/ExitStyleGenerator;", "", "()V", "styleAndGetExit", "Landroid/text/SpannableStringBuilder;", "exitText", "", "textView", "Landroid/widget/TextView;", "desiredHeight", "", "resources", "Landroid/content/res/Resources;", "libnavui-maneuver_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ExitStyleGenerator {

    @NotNull
    public static final ExitStyleGenerator INSTANCE = new ExitStyleGenerator();

    private ExitStyleGenerator() {
    }

    @NotNull
    public final SpannableStringBuilder styleAndGetExit(@NotNull String exitText, @NotNull TextView textView, int desiredHeight, @NotNull Resources resources) {
        Intrinsics.j(exitText, "exitText");
        Intrinsics.j(textView, "textView");
        Intrinsics.j(resources, "resources");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(exitText);
        spannableStringBuilder.setSpan(new ImageSpan(BitmapEx.drawableWithHeight(TextViewEx.getAsBitmap(textView), desiredHeight, resources)), 0, exitText.length(), 33);
        return spannableStringBuilder;
    }
}
