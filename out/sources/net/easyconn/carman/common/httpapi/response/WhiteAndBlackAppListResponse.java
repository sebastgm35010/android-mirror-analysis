package net.easyconn.carman.common.httpapi.response;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class WhiteAndBlackAppListResponse implements Serializable {

    @SerializedName("app_list")
    private List<AppListBean> appList;

    @SerializedName("app_config_open")
    private String app_config_open;

    @SerializedName("app_black_list")
    private List<AppListBean> blackAppList;

    public static class AppListBean implements Serializable {

        @SerializedName("app_download_path")
        private String appDownloadPath;

        @SerializedName("app_name")
        private String appName;

        @SerializedName("app_type")
        private String appType;

        @SerializedName("category")
        private String category;

        @SerializedName("display_dpi")
        private String display_dpi;

        @SerializedName("display_scale")
        private String display_scale;

        @SerializedName("icon_path")
        private String iconPath;

        @SerializedName("import_from")
        private String importFrom;

        @SerializedName("official_web")
        private String officialWeb;

        @SerializedName("package_name")
        private String packageName;

        @SerializedName("software_category")
        private String softwareCategory;

        @SerializedName("sort_index")
        private String sortIndex;

        public boolean equals(@Nullable Object obj) {
            if (obj == null) {
                return false;
            }
            if (this == obj) {
                return true;
            }
            if (obj instanceof AppListBean) {
                return TextUtils.equals(getPackageName(), ((AppListBean) obj).getPackageName());
            }
            return false;
        }

        public String getAppDownloadPath() {
            return this.appDownloadPath;
        }

        public String getAppName() {
            return this.appName;
        }

        public String getCategory() {
            return this.category;
        }

        public String getDisplay_dpi() {
            return this.display_dpi;
        }

        public String getDisplay_scale() {
            return this.display_scale;
        }

        public String getIconPath() {
            return this.iconPath;
        }

        public String getImportFrom() {
            return this.importFrom;
        }

        public String getOfficialWeb() {
            return this.officialWeb;
        }

        public String getPackageName() {
            return this.packageName;
        }

        public String getSoftwareCategory() {
            return this.softwareCategory;
        }

        public String getSortIndex() {
            return this.sortIndex;
        }

        public boolean isBeta() {
            return TextUtils.equals(this.appType, "2");
        }

        public void setAppDownloadPath(String str) {
            this.appDownloadPath = str;
        }

        public void setAppName(String str) {
            this.appName = str;
        }

        public void setCategory(String str) {
            this.category = str;
        }

        public void setDisplay_dpi(String str) {
            this.display_dpi = str;
        }

        public void setDisplay_scale(String str) {
            this.display_scale = str;
        }

        public void setIconPath(String str) {
            this.iconPath = str;
        }

        public void setImportFrom(String str) {
            this.importFrom = str;
        }

        public void setOfficialWeb(String str) {
            this.officialWeb = str;
        }

        public void setPackageName(String str) {
            this.packageName = str;
        }

        public void setSoftwareCategory(String str) {
            this.softwareCategory = str;
        }

        public void setSortIndex(String str) {
            this.sortIndex = str;
        }

        public String toString() {
            return "AppListBean{appName='" + this.appName + "', packageName='" + this.packageName + "', category='" + this.category + "', officialWeb='" + this.officialWeb + "', iconPath='" + this.iconPath + "', appDownloadPath='" + this.appDownloadPath + "', softwareCategory='" + this.softwareCategory + "', sortIndex='" + this.sortIndex + "', importFrom='" + this.importFrom + "', appType='" + this.appType + "', display_scale='" + this.display_scale + "', display_dpi='" + this.display_dpi + "'}";
        }
    }

    public List<AppListBean> getAppList() {
        return this.appList;
    }

    public String getApp_config_open() {
        return this.app_config_open;
    }

    public List<AppListBean> getBlackAppList() {
        return this.blackAppList;
    }

    public void setAppList(List<AppListBean> list) {
        this.appList = list;
    }

    public void setApp_config_open(String str) {
        this.app_config_open = str;
    }

    public void setBlackAppList(List<AppListBean> list) {
        this.blackAppList = list;
    }
}
