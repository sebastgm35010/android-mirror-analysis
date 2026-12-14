package c5;

import android.content.Context;
import android.content.res.Configuration;
import android.text.TextUtils;
import com.mapbox.api.geocoding.v6.models.V6Worldview;
import net.easyconn.carman.utils.Config;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.LanguageUtils;

/* JADX INFO: loaded from: classes8.dex */
public abstract class c {
    public static String a(Context context) {
        if (Config.isMoto()) {
            return LanguageUtils.isSimpleChinese() ? "file:///android_asset/moto_disclaimer_zh.html" : "file:///android_asset/moto_disclaimer_en.html";
        }
        Configuration configuration = context.getResources().getConfiguration();
        String lowerCase = configuration.locale.toString().toLowerCase();
        String language = configuration.locale.getLanguage();
        L.d("StatementPresenter", "getStatementUrl language:" + language);
        if (!TextUtils.isEmpty(language)) {
            if (language.contains("zh")) {
                if (lowerCase.contains("zh_cn") || lowerCase.contains("zh_hans") || lowerCase.contains("zh_hant")) {
                    return "file:///android_asset/disclaimer_zh_rch.html";
                }
                if (lowerCase.contains("zh_tw") || lowerCase.contains("zh_hk") || lowerCase.contains("zh_mo")) {
                    return "file:///android_asset/disclaimer_zh_rtw.html";
                }
            } else {
                if (language.contains(V6Worldview.ARGENTINA)) {
                    return "file:///android_asset/disclaimer_ar.html";
                }
                if (language.contains("de")) {
                    return "file:///android_asset/disclaimer_de.html";
                }
                if (!language.contains("en")) {
                    if (language.contains("es")) {
                        return "file:///android_asset/disclaimer_es.html";
                    }
                    if (language.contains("fa")) {
                        return "file:///android_asset/disclaimer_fa.html";
                    }
                    if (language.contains("fr")) {
                        return "file:///android_asset/disclaimer_fr.html";
                    }
                    if (language.contains("he") || language.contains("iw")) {
                        return "file:///android_asset/disclaimer_he.html";
                    }
                    if (language.contains(V6Worldview.INDIA) || language.contains("id")) {
                        return "file:///android_asset/disclaimer_in.html";
                    }
                    if (language.contains("it")) {
                        return "file:///android_asset/disclaimer_it.html";
                    }
                    if (language.contains("ko")) {
                        return "file:///android_asset/disclaimer_ko.html";
                    }
                    if (language.contains("nb")) {
                        return "file:///android_asset/disclaimer_nb.html";
                    }
                    if (language.contains("pt")) {
                        return "file:///android_asset/disclaimer_pt.html";
                    }
                    if (language.contains(V6Worldview.RUSSIA)) {
                        return "file:///android_asset/disclaimer_ru.html";
                    }
                    if (language.contains("th")) {
                        return "file:///android_asset/disclaimer_th.html";
                    }
                    if (language.contains(V6Worldview.TURKEY)) {
                        return "file:///android_asset/disclaimer_tr.html";
                    }
                    if (language.contains("uk")) {
                        return "file:///android_asset/disclaimer_uk.html";
                    }
                    if (language.contains("vi")) {
                        return "file:///android_asset/disclaimer_vi.html";
                    }
                    if (language.contains("nl")) {
                        return "file:///android_asset/disclaimer_nl.html";
                    }
                    if (language.contains("ja")) {
                        return "file:///android_asset/disclaimer_ja.html";
                    }
                    if (language.contains("sv")) {
                        return "file:///android_asset/disclaimer_sv.html";
                    }
                }
            }
        }
        return "file:///android_asset/disclaimer_en.html";
    }
}
