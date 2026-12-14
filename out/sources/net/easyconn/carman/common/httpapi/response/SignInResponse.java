package net.easyconn.carman.common.httpapi.response;

import java.io.Serializable;

/* JADX INFO: loaded from: classes7.dex */
public class SignInResponse implements Serializable {
    public UserRewardInfoEntity user_reward_info;

    public UserRewardInfoEntity getUser_reward_info() {
        return this.user_reward_info;
    }

    public void setUser_reward_info(UserRewardInfoEntity userRewardInfoEntity) {
        this.user_reward_info = userRewardInfoEntity;
    }
}
