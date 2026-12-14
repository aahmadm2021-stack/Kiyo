package com.hl.cocos.bean;

import androidx.annotation.Keep;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;

@Keep
public final class GameConf {
    private final String containerUrl;
    private final Integer gameType;
    private final String goldUrl;
    private final Boolean isProd;

    public GameConf() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ GameConf copy$default(GameConf gameConf, Integer num, String str, String str2, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            num = gameConf.gameType;
        }
        if ((i & 2) != 0) {
            str = gameConf.containerUrl;
        }
        if ((i & 4) != 0) {
            str2 = gameConf.goldUrl;
        }
        if ((i & 8) != 0) {
            bool = gameConf.isProd;
        }
        return gameConf.copy(num, str, str2, bool);
    }

    public final Integer component1() {
        return this.gameType;
    }

    public final String component2() {
        return this.containerUrl;
    }

    public final String component3() {
        return this.goldUrl;
    }

    public final Boolean component4() {
        return this.isProd;
    }

    public final GameConf copy(Integer num, String str, String str2, Boolean bool) {
        return new GameConf(num, str, str2, bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GameConf)) {
            return false;
        }
        GameConf gameConf = (GameConf) obj;
        return r.c(this.gameType, gameConf.gameType) && r.c(this.containerUrl, gameConf.containerUrl) && r.c(this.goldUrl, gameConf.goldUrl) && r.c(this.isProd, gameConf.isProd);
    }

    public final String getContainerUrl() {
        return this.containerUrl;
    }

    public final Integer getGameType() {
        return this.gameType;
    }

    public final String getGoldUrl() {
        return this.goldUrl;
    }

    public int hashCode() {
        Integer num = this.gameType;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.containerUrl;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.goldUrl;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.isProd;
        return iHashCode3 + (bool != null ? bool.hashCode() : 0);
    }

    public final Boolean isProd() {
        return this.isProd;
    }

    public String toString() {
        return "GameConf(gameType=" + this.gameType + ", containerUrl=" + this.containerUrl + ", goldUrl=" + this.goldUrl + ", isProd=" + this.isProd + ")";
    }

    public GameConf(Integer num, String str, String str2, Boolean bool) {
        this.gameType = num;
        this.containerUrl = str;
        this.goldUrl = str2;
        this.isProd = bool;
    }

    public /* synthetic */ GameConf(Integer num, String str, String str2, Boolean bool, int i, k kVar) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : bool);
    }
}