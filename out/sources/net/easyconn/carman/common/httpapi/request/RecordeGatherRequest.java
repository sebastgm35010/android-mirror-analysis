package net.easyconn.carman.common.httpapi.request;

import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class RecordeGatherRequest extends BaseRequest {
    List<Action> actions;

    public static class Action {
        private String field_name;
        private int val;

        public Action() {
        }

        public String getField_name() {
            return this.field_name;
        }

        public int getVal() {
            return this.val;
        }

        public void setField_name(String str) {
            this.field_name = str;
        }

        public void setVal(int i7) {
            this.val = i7;
        }

        public Action(String str, int i7) {
            this.field_name = str;
            this.val = i7;
        }
    }

    public List<Action> getActions() {
        return this.actions;
    }

    public void setActions(List<Action> list) {
        this.actions = list;
    }
}
