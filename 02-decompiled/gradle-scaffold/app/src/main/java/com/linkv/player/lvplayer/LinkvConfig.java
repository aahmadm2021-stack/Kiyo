package com.linkv.player.lvplayer;

// Source file: SourceFile
public class LinkvConfig {
    public int maxCacheDuration;
    public int probeSize;
    public String serverIP;
    public int startCacheDuration;
    public String uid;
    public boolean useSCDN;

    public LinkvConfig() {
        super();
        this.useSCDN = 1;
        this.uid = 0;
        this.serverIP = 0;
        this.startCacheDuration = 1000;
        this.maxCacheDuration = 0;
        this.probeSize = 0;
    }

}