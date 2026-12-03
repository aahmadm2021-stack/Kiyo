package com.onesignal;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

// Source file: SourceFile
public class OSNotification {
    private java.util.List actionButtons;
    private org.json.JSONObject additionalData;
    private int androidNotificationId;
    private com.onesignal.OSNotification$BackgroundImageLayout backgroundImageLayout;
    private String bigPicture;
    private String body;
    private String collapseId;
    private String fromProjectNumber;
    private String groupKey;
    private String groupMessage;
    private java.util.List groupedNotifications;
    private String largeIcon;
    private String launchURL;
    private String ledColor;
    private int lockScreenVisibility;
    private androidx.core.app.n$f notificationExtender;
    private String notificationId;
    private int priority;
    private String rawPayload;
    private long sentTime;
    private String smallIcon;
    private String smallIconAccentColor;
    private String sound;
    private String templateId;
    private String templateName;
    private String title;
    private int ttl;

    protected OSNotification() {
        super();
        this.lockScreenVisibility = 1;
    }

    protected OSNotification(com.onesignal.OSNotification p0) {
        super();
        this.lockScreenVisibility = 1;
        p0.getClass();
        this.groupedNotifications = p0.groupedNotifications;
        this.androidNotificationId = p0.androidNotificationId;
        this.notificationId = p0.notificationId;
        this.templateName = p0.templateName;
        this.templateId = p0.templateId;
        this.title = p0.title;
        this.body = p0.body;
        this.additionalData = p0.additionalData;
        this.smallIcon = p0.smallIcon;
        this.largeIcon = p0.largeIcon;
        this.bigPicture = p0.bigPicture;
        this.smallIconAccentColor = p0.smallIconAccentColor;
        this.launchURL = p0.launchURL;
        this.sound = p0.sound;
        this.ledColor = p0.ledColor;
        this.lockScreenVisibility = p0.lockScreenVisibility;
        this.groupKey = p0.groupKey;
        this.groupMessage = p0.groupMessage;
        this.actionButtons = p0.actionButtons;
        this.fromProjectNumber = p0.fromProjectNumber;
        this.backgroundImageLayout = p0.backgroundImageLayout;
        this.collapseId = p0.collapseId;
        this.priority = p0.priority;
        this.rawPayload = p0.rawPayload;
        this.sentTime = p0.sentTime;
        this.ttl = p0.ttl;
    }

    // Signature: (Ljava/util/List<Lcom/onesignal/OSNotification;>;Lorg/json/JSONObject;I)V
    OSNotification(java.util.List p0, org.json.JSONObject p1, int p2) {
        super();
        this.lockScreenVisibility = 1;
        this.initPayloadData(p1);
        this.groupedNotifications = p0;
        this.androidNotificationId = p2;
    }

    OSNotification(org.json.JSONObject p0) {
        super(0, p0, 0);
    }

    static void access$600(com.onesignal.OSNotification p0, long p1) {
        p0.setSentTime(p1, p2);
    }

    static void access$700(com.onesignal.OSNotification p0, int p1) {
        p0.setTtl(p1);
    }

    private void initPayloadData(org.json.JSONObject p0) {
        try {
            JSONObject v0 = NotificationBundleProcessor.getCustomJSONObject(p0);
        }
        OSTime v1 = OneSignal.getTime();
        long v1 = v1.getCurrentTimeMillis();
        boolean v4 = p0.has("google.ttl");
        if (v4 != 0) {
            long v1 = p0.optLong("google.sent_time", v1, v2);
            this.sentTime = (v1 / 1000);
            int v1 = p0.optInt("google.ttl", 259200);
            this.ttl = v1;
        } else {
            boolean v4 = p0.has("hms.ttl");
            if (v4 != 0) {
                long v1 = p0.optLong("hms.sent_time", v1, v2);
                this.sentTime = (v1 / 1000);
                int v1 = p0.optInt("hms.ttl", 259200);
                this.ttl = v1;
            } else {
                this.sentTime = (v1 / 1000);
                this.ttl = 259200;
            }
        }
        String v1 = v0.optString("i");
        this.notificationId = v1;
        String v1 = v0.optString("ti");
        this.templateId = v1;
        String v1 = v0.optString("tn");
        this.templateName = v1;
        String v1 = p0.toString();
        this.rawPayload = v1;
        JSONObject v1 = v0.optJSONObject("a");
        this.additionalData = v1;
        String v0 = v0.optString("u", 0);
        this.launchURL = v0;
        String v0 = p0.optString("alert", 0);
        this.body = v0;
        String v0 = p0.optString("title", 0);
        this.title = v0;
        String v0 = p0.optString("sicon", 0);
        this.smallIcon = v0;
        String v0 = p0.optString("bicon", 0);
        this.bigPicture = v0;
        String v0 = p0.optString("licon", 0);
        this.largeIcon = v0;
        String v0 = p0.optString("sound", 0);
        this.sound = v0;
        String v0 = p0.optString("grp", 0);
        this.groupKey = v0;
        String v0 = p0.optString("grp_msg", 0);
        this.groupMessage = v0;
        String v0 = p0.optString("bgac", 0);
        this.smallIconAccentColor = v0;
        String v0 = p0.optString("ledc", 0);
        this.ledColor = v0;
        String v0 = p0.optString("vis", 0);
        if (v0 != 0) {
            int v0 = Integer.parseInt(v0);
            this.lockScreenVisibility = v0;
        }
        String v0 = p0.optString("from", 0);
        this.fromProjectNumber = v0;
        int v0 = p0.optInt("pri", 0);
        this.priority = v0;
        String v0 = p0.optString("collapse_key", 0);
        boolean v1 = "do_not_collapse".equals(v0);
        if (v1 == 0) {
            this.collapseId = v0;
        }
        try {
            this.setActionButtons();
        }
        catch (Throwable e) {
            OneSignal.Log(OneSignal$LOG_LEVEL.ERROR, "Error assigning OSNotificationReceivedEvent.actionButtons values!", e);
            try {
                this.setBackgroundImageLayout(p0);
            }
            catch (Throwable e) {
                OneSignal.Log(OneSignal$LOG_LEVEL.ERROR, "Error assigning OSNotificationReceivedEvent.backgroundImageLayout values!", e);
                return;
                catch (Throwable e) {
                    OneSignal.Log(OneSignal$LOG_LEVEL.ERROR, "Error assigning OSNotificationReceivedEvent payload values!", e);
                }
            }
        }
    }

    private void setActionButtons() {
        if (this.additionalData != 0) {
            boolean v0 = this.additionalData.has("actionButtons");
            if (v0 != 0) {
                JSONArray v0 = this.additionalData.getJSONArray("actionButtons");
                ArrayList v2 = new ArrayList();
                this.actionButtons = v2;
                int v3 = v0.length();
                if (0 < v3) {
                    JSONObject v3 = v0.getJSONObject(0);
                    OSNotification$ActionButton v4 = new OSNotification$ActionButton();
                    String v5 = v3.optString("id", 0);
                    OSNotification$ActionButton.access$002(v4, v5);
                    String v5 = v3.optString("text", 0);
                    OSNotification$ActionButton.access$102(v4, v5);
                    String v3 = v3.optString("icon", 0);
                    OSNotification$ActionButton.access$202(v4, v3);
                    this.actionButtons.add(v4);
                    // loop back -> :goto_1a
                }
                this.additionalData.remove("actionId");
                this.additionalData.remove("actionButtons");
            }
        }
    }

    private void setBackgroundImageLayout(org.json.JSONObject p0) {
        String p0 = p0.optString("bg_img", 0);
        if (p0 != 0) {
            JSONObject v0 = new JSONObject(p0);
            OSNotification$BackgroundImageLayout p0 = new OSNotification$BackgroundImageLayout();
            this.backgroundImageLayout = p0;
            String v1 = v0.optString("img");
            OSNotification$BackgroundImageLayout.access$302(p0, v1);
            String v1 = v0.optString("tc");
            OSNotification$BackgroundImageLayout.access$402(this.backgroundImageLayout, v1);
            String v0 = v0.optString("bc");
            OSNotification$BackgroundImageLayout.access$502(this.backgroundImageLayout, v0);
        }
    }

    private void setSentTime(long p0) {
        this.sentTime = p0;
    }

    private void setTtl(int p0) {
        this.ttl = p0;
    }

    com.onesignal.OSNotification copy() {
        OSNotification$OSNotificationBuilder v0 = new OSNotification$OSNotificationBuilder();
        OSNotification$OSNotificationBuilder v0 = v0.setNotificationExtender(0);
        OSNotification$OSNotificationBuilder v0 = v0.setGroupedNotifications(this.groupedNotifications);
        OSNotification$OSNotificationBuilder v0 = v0.setAndroidNotificationId(this.androidNotificationId);
        OSNotification$OSNotificationBuilder v0 = v0.setNotificationId(this.notificationId);
        OSNotification$OSNotificationBuilder v0 = v0.setTemplateName(this.templateName);
        OSNotification$OSNotificationBuilder v0 = v0.setTemplateId(this.templateId);
        OSNotification$OSNotificationBuilder v0 = v0.setTitle(this.title);
        OSNotification$OSNotificationBuilder v0 = v0.setBody(this.body);
        OSNotification$OSNotificationBuilder v0 = v0.setAdditionalData(this.additionalData);
        OSNotification$OSNotificationBuilder v0 = v0.setSmallIcon(this.smallIcon);
        OSNotification$OSNotificationBuilder v0 = v0.setLargeIcon(this.largeIcon);
        OSNotification$OSNotificationBuilder v0 = v0.setBigPicture(this.bigPicture);
        OSNotification$OSNotificationBuilder v0 = v0.setSmallIconAccentColor(this.smallIconAccentColor);
        OSNotification$OSNotificationBuilder v0 = v0.setLaunchURL(this.launchURL);
        OSNotification$OSNotificationBuilder v0 = v0.setSound(this.sound);
        OSNotification$OSNotificationBuilder v0 = v0.setLedColor(this.ledColor);
        OSNotification$OSNotificationBuilder v0 = v0.setLockScreenVisibility(this.lockScreenVisibility);
        OSNotification$OSNotificationBuilder v0 = v0.setGroupKey(this.groupKey);
        OSNotification$OSNotificationBuilder v0 = v0.setGroupMessage(this.groupMessage);
        OSNotification$OSNotificationBuilder v0 = v0.setActionButtons(this.actionButtons);
        OSNotification$OSNotificationBuilder v0 = v0.setFromProjectNumber(this.fromProjectNumber);
        OSNotification$OSNotificationBuilder v0 = v0.setBackgroundImageLayout(this.backgroundImageLayout);
        OSNotification$OSNotificationBuilder v0 = v0.setCollapseId(this.collapseId);
        OSNotification$OSNotificationBuilder v0 = v0.setPriority(this.priority);
        OSNotification$OSNotificationBuilder v0 = v0.setRawPayload(this.rawPayload);
        OSNotification$OSNotificationBuilder v0 = v0.setSenttime(this.sentTime, v2);
        OSNotification$OSNotificationBuilder v0 = v0.setTTL(this.ttl);
        OSNotification v0 = v0.build();
        return v0;
    }

    // Signature: ()Ljava/util/List<Lcom/onesignal/OSNotification$ActionButton;>;
    public java.util.List getActionButtons() {
        return this.actionButtons;
    }

    public org.json.JSONObject getAdditionalData() {
        return this.additionalData;
    }

    public int getAndroidNotificationId() {
        return this.androidNotificationId;
    }

    public com.onesignal.OSNotification$BackgroundImageLayout getBackgroundImageLayout() {
        return this.backgroundImageLayout;
    }

    public String getBigPicture() {
        return this.bigPicture;
    }

    public String getBody() {
        return this.body;
    }

    public String getCollapseId() {
        return this.collapseId;
    }

    public String getFromProjectNumber() {
        return this.fromProjectNumber;
    }

    public String getGroupKey() {
        return this.groupKey;
    }

    public String getGroupMessage() {
        return this.groupMessage;
    }

    // Signature: ()Ljava/util/List<Lcom/onesignal/OSNotification;>;
    public java.util.List getGroupedNotifications() {
        return this.groupedNotifications;
    }

    public String getLargeIcon() {
        return this.largeIcon;
    }

    public String getLaunchURL() {
        return this.launchURL;
    }

    public String getLedColor() {
        return this.ledColor;
    }

    public int getLockScreenVisibility() {
        return this.lockScreenVisibility;
    }

    public androidx.core.app.n$f getNotificationExtender() {
        return 0;
    }

    public String getNotificationId() {
        return this.notificationId;
    }

    public int getPriority() {
        return this.priority;
    }

    public String getRawPayload() {
        return this.rawPayload;
    }

    public long getSentTime() {
        return this.sentTime;
    }

    public String getSmallIcon() {
        return this.smallIcon;
    }

    public String getSmallIconAccentColor() {
        return this.smallIconAccentColor;
    }

    public String getSound() {
        return this.sound;
    }

    public String getTemplateId() {
        return this.templateId;
    }

    public String getTemplateName() {
        return this.templateName;
    }

    public String getTitle() {
        return this.title;
    }

    public int getTtl() {
        return this.ttl;
    }

    boolean hasNotificationId() {
        if (this.androidNotificationId != 0) {
        } else {
        }
        return 0;
    }

    public com.onesignal.OSMutableNotification mutableCopy() {
        OSMutableNotification v0 = new OSMutableNotification(this);
        return v0;
    }

    // Signature: (Ljava/util/List<Lcom/onesignal/OSNotification$ActionButton;>;)V
    void setActionButtons(java.util.List p0) {
        this.actionButtons = p0;
    }

    void setAdditionalData(org.json.JSONObject p0) {
        this.additionalData = p0;
    }

    protected void setAndroidNotificationId(int p0) {
        this.androidNotificationId = p0;
    }

    void setBackgroundImageLayout(com.onesignal.OSNotification$BackgroundImageLayout p0) {
        this.backgroundImageLayout = p0;
    }

    void setBigPicture(String p0) {
        this.bigPicture = p0;
    }

    void setBody(String p0) {
        this.body = p0;
    }

    void setCollapseId(String p0) {
        this.collapseId = p0;
    }

    void setFromProjectNumber(String p0) {
        this.fromProjectNumber = p0;
    }

    void setGroupKey(String p0) {
        this.groupKey = p0;
    }

    void setGroupMessage(String p0) {
        this.groupMessage = p0;
    }

    // Signature: (Ljava/util/List<Lcom/onesignal/OSNotification;>;)V
    void setGroupedNotifications(java.util.List p0) {
        this.groupedNotifications = p0;
    }

    void setLargeIcon(String p0) {
        this.largeIcon = p0;
    }

    void setLaunchURL(String p0) {
        this.launchURL = p0;
    }

    void setLedColor(String p0) {
        this.ledColor = p0;
    }

    void setLockScreenVisibility(int p0) {
        this.lockScreenVisibility = p0;
    }

    protected void setNotificationExtender(androidx.core.app.n$f p0) {
        return;
    }

    void setNotificationId(String p0) {
        this.notificationId = p0;
    }

    void setPriority(int p0) {
        this.priority = p0;
    }

    void setRawPayload(String p0) {
        this.rawPayload = p0;
    }

    void setSmallIcon(String p0) {
        this.smallIcon = p0;
    }

    void setSmallIconAccentColor(String p0) {
        this.smallIconAccentColor = p0;
    }

    void setSound(String p0) {
        this.sound = p0;
    }

    void setTemplateId(String p0) {
        this.templateId = p0;
    }

    void setTemplateName(String p0) {
        this.templateName = p0;
    }

    void setTitle(String p0) {
        this.title = p0;
    }

    public org.json.JSONObject toJSONObject() {
        JSONObject v0 = new JSONObject();
        try {
            v0.put("androidNotificationId", this.androidNotificationId);
            JSONArray v1 = new JSONArray();
            if (this.groupedNotifications != 0) {
                Iterator v2 = this.groupedNotifications.iterator();
                boolean v3 = v2.hasNext();
                if (v3 != 0) {
                    Object v3 = v2.next();
                    JSONObject v3 = ((OSNotification) v3).toJSONObject();
                    v1.put(v3);
                    // loop back -> :goto_19
                }
            }
            v0.put("groupedNotifications", v1);
            v0.put("notificationId", this.notificationId);
            v0.put("templateName", this.templateName);
            v0.put("templateId", this.templateId);
            v0.put("title", this.title);
            v0.put("body", this.body);
            v0.put("smallIcon", this.smallIcon);
            v0.put("largeIcon", this.largeIcon);
            v0.put("bigPicture", this.bigPicture);
            v0.put("smallIconAccentColor", this.smallIconAccentColor);
            v0.put("launchURL", this.launchURL);
            v0.put("sound", this.sound);
            v0.put("ledColor", this.ledColor);
            v0.put("lockScreenVisibility", this.lockScreenVisibility);
            v0.put("groupKey", this.groupKey);
            v0.put("groupMessage", this.groupMessage);
            v0.put("fromProjectNumber", this.fromProjectNumber);
            v0.put("collapseId", this.collapseId);
            v0.put("priority", this.priority);
            if (this.additionalData != 0) {
                v0.put("additionalData", this.additionalData);
            }
            if (this.actionButtons != 0) {
                JSONArray v1 = new JSONArray();
                Iterator v2 = this.actionButtons.iterator();
                boolean v3 = v2.hasNext();
                if (v3 != 0) {
                    Object v3 = v2.next();
                    JSONObject v3 = ((OSNotification$ActionButton) v3).toJSONObject();
                    v1.put(v3);
                    // loop back -> :goto_c8
                }
                v0.put("actionButtons", v1);
            }
            v0.put("rawPayload", this.rawPayload);
        }
        catch (JSONException e) {
            e.printStackTrace();
            return v0;
        }
    }

    public String toString() {
        StringBuilder v0 = new StringBuilder();
        v0.append("OSNotification{notificationExtender=");
        v0.append(0);
        v0.append(", groupedNotifications=");
        v0.append(this.groupedNotifications);
        v0.append(", androidNotificationId=");
        v0.append(this.androidNotificationId);
        v0.append(", notificationId='");
        v0.append(this.notificationId);
        v0.append(39);
        v0.append(", templateName='");
        v0.append(this.templateName);
        v0.append(39);
        v0.append(", templateId='");
        v0.append(this.templateId);
        v0.append(39);
        v0.append(", title='");
        v0.append(this.title);
        v0.append(39);
        v0.append(", body='");
        v0.append(this.body);
        v0.append(39);
        v0.append(", additionalData=");
        v0.append(this.additionalData);
        v0.append(", smallIcon='");
        v0.append(this.smallIcon);
        v0.append(39);
        v0.append(", largeIcon='");
        v0.append(this.largeIcon);
        v0.append(39);
        v0.append(", bigPicture='");
        v0.append(this.bigPicture);
        v0.append(39);
        v0.append(", smallIconAccentColor='");
        v0.append(this.smallIconAccentColor);
        v0.append(39);
        v0.append(", launchURL='");
        v0.append(this.launchURL);
        v0.append(39);
        v0.append(", sound='");
        v0.append(this.sound);
        v0.append(39);
        v0.append(", ledColor='");
        v0.append(this.ledColor);
        v0.append(39);
        v0.append(", lockScreenVisibility=");
        v0.append(this.lockScreenVisibility);
        v0.append(", groupKey='");
        v0.append(this.groupKey);
        v0.append(39);
        v0.append(", groupMessage='");
        v0.append(this.groupMessage);
        v0.append(39);
        v0.append(", actionButtons=");
        v0.append(this.actionButtons);
        v0.append(", fromProjectNumber='");
        v0.append(this.fromProjectNumber);
        v0.append(39);
        v0.append(", backgroundImageLayout=");
        v0.append(this.backgroundImageLayout);
        v0.append(", collapseId='");
        v0.append(this.collapseId);
        v0.append(39);
        v0.append(", priority=");
        v0.append(this.priority);
        v0.append(", rawPayload='");
        v0.append(this.rawPayload);
        v0.append(39);
        v0.append(125);
        String v0 = v0.toString();
        return v0;
    }

    // === Inner / Anonymous Class: OSNotification$ActionButton ===
    // Source file: SourceFile
    public class OSNotification$ActionButton {
        private String icon;
        private String id;
        private String text;

        public OSNotification$ActionButton() {
            super();
        }

        public OSNotification$ActionButton(String p0, String p1, String p2) {
            super();
            this.id = p0;
            this.text = p1;
            this.icon = p2;
        }

        public OSNotification$ActionButton(org.json.JSONObject p0) {
            super();
            String v0 = p0.optString("id");
            this.id = v0;
            String v0 = p0.optString("text");
            this.text = v0;
            String p0 = p0.optString("icon");
            this.icon = p0;
        }

        static String access$002(com.onesignal.OSNotification$ActionButton p0, String p1) {
            p0.id = p1;
            return p1;
        }

        static String access$102(com.onesignal.OSNotification$ActionButton p0, String p1) {
            p0.text = p1;
            return p1;
        }

        static String access$202(com.onesignal.OSNotification$ActionButton p0, String p1) {
            p0.icon = p1;
            return p1;
        }

        public String getIcon() {
            return this.icon;
        }

        public String getId() {
            return this.id;
        }

        public String getText() {
            return this.text;
        }

        public org.json.JSONObject toJSONObject() {
            JSONObject v0 = new JSONObject();
            try {
                v0.put("id", this.id);
                v0.put("text", this.text);
                v0.put("icon", this.icon);
            }
            catch (Throwable e) {
                e.printStackTrace();
                return v0;
            }
        }

    }

    // === Inner / Anonymous Class: OSNotification$BackgroundImageLayout ===
    // Source file: SourceFile
    public class OSNotification$BackgroundImageLayout {
        private String bodyTextColor;
        private String image;
        private String titleTextColor;

        public OSNotification$BackgroundImageLayout() {
            super();
        }

        static String access$302(com.onesignal.OSNotification$BackgroundImageLayout p0, String p1) {
            p0.image = p1;
            return p1;
        }

        static String access$402(com.onesignal.OSNotification$BackgroundImageLayout p0, String p1) {
            p0.titleTextColor = p1;
            return p1;
        }

        static String access$502(com.onesignal.OSNotification$BackgroundImageLayout p0, String p1) {
            p0.bodyTextColor = p1;
            return p1;
        }

        public String getBodyTextColor() {
            return this.bodyTextColor;
        }

        public String getImage() {
            return this.image;
        }

        public String getTitleTextColor() {
            return this.titleTextColor;
        }

    }

    // === Inner / Anonymous Class: OSNotification$OSNotificationBuilder ===
    // Source file: SourceFile
    public class OSNotification$OSNotificationBuilder {
        private java.util.List actionButtons;
        private org.json.JSONObject additionalData;
        private int androidNotificationId;
        private com.onesignal.OSNotification$BackgroundImageLayout backgroundImageLayout;
        private String bigPicture;
        private String body;
        private String collapseId;
        private String fromProjectNumber;
        private String groupKey;
        private String groupMessage;
        private java.util.List groupedNotifications;
        private String largeIcon;
        private String launchURL;
        private String ledColor;
        private int lockScreenVisibility;
        private androidx.core.app.n$f notificationExtender;
        private String notificationId;
        private int priority;
        private String rawPayload;
        private long sentTime;
        private String smallIcon;
        private String smallIconAccentColor;
        private String sound;
        private String templateId;
        private String templateName;
        private String title;
        private int ttl;

        public OSNotification$OSNotificationBuilder() {
            super();
            this.lockScreenVisibility = 1;
        }

        public com.onesignal.OSNotification build() {
            OSNotification v0 = new OSNotification();
            v0.setNotificationExtender(0);
            v0.setGroupedNotifications(this.groupedNotifications);
            v0.setAndroidNotificationId(this.androidNotificationId);
            v0.setNotificationId(this.notificationId);
            v0.setTemplateName(this.templateName);
            v0.setTemplateId(this.templateId);
            v0.setTitle(this.title);
            v0.setBody(this.body);
            v0.setAdditionalData(this.additionalData);
            v0.setSmallIcon(this.smallIcon);
            v0.setLargeIcon(this.largeIcon);
            v0.setBigPicture(this.bigPicture);
            v0.setSmallIconAccentColor(this.smallIconAccentColor);
            v0.setLaunchURL(this.launchURL);
            v0.setSound(this.sound);
            v0.setLedColor(this.ledColor);
            v0.setLockScreenVisibility(this.lockScreenVisibility);
            v0.setGroupKey(this.groupKey);
            v0.setGroupMessage(this.groupMessage);
            v0.setActionButtons(this.actionButtons);
            v0.setFromProjectNumber(this.fromProjectNumber);
            v0.setBackgroundImageLayout(this.backgroundImageLayout);
            v0.setCollapseId(this.collapseId);
            v0.setPriority(this.priority);
            v0.setRawPayload(this.rawPayload);
            OSNotification.access$600(v0, this.sentTime, v2);
            OSNotification.access$700(v0, this.ttl);
            return v0;
        }

        // Signature: (Ljava/util/List<Lcom/onesignal/OSNotification$ActionButton;>;)Lcom/onesignal/OSNotification$OSNotificationBuilder;
        public com.onesignal.OSNotification$OSNotificationBuilder setActionButtons(java.util.List p0) {
            this.actionButtons = p0;
            return this;
        }

        public com.onesignal.OSNotification$OSNotificationBuilder setAdditionalData(org.json.JSONObject p0) {
            this.additionalData = p0;
            return this;
        }

        public com.onesignal.OSNotification$OSNotificationBuilder setAndroidNotificationId(int p0) {
            this.androidNotificationId = p0;
            return this;
        }

        public com.onesignal.OSNotification$OSNotificationBuilder setBackgroundImageLayout(com.onesignal.OSNotification$BackgroundImageLayout p0) {
            this.backgroundImageLayout = p0;
            return this;
        }

        public com.onesignal.OSNotification$OSNotificationBuilder setBigPicture(String p0) {
            this.bigPicture = p0;
            return this;
        }

        public com.onesignal.OSNotification$OSNotificationBuilder setBody(String p0) {
            this.body = p0;
            return this;
        }

        public com.onesignal.OSNotification$OSNotificationBuilder setCollapseId(String p0) {
            this.collapseId = p0;
            return this;
        }

        public com.onesignal.OSNotification$OSNotificationBuilder setFromProjectNumber(String p0) {
            this.fromProjectNumber = p0;
            return this;
        }

        public com.onesignal.OSNotification$OSNotificationBuilder setGroupKey(String p0) {
            this.groupKey = p0;
            return this;
        }

        public com.onesignal.OSNotification$OSNotificationBuilder setGroupMessage(String p0) {
            this.groupMessage = p0;
            return this;
        }

        // Signature: (Ljava/util/List<Lcom/onesignal/OSNotification;>;)Lcom/onesignal/OSNotification$OSNotificationBuilder;
        public com.onesignal.OSNotification$OSNotificationBuilder setGroupedNotifications(java.util.List p0) {
            this.groupedNotifications = p0;
            return this;
        }

        public com.onesignal.OSNotification$OSNotificationBuilder setLargeIcon(String p0) {
            this.largeIcon = p0;
            return this;
        }

        public com.onesignal.OSNotification$OSNotificationBuilder setLaunchURL(String p0) {
            this.launchURL = p0;
            return this;
        }

        public com.onesignal.OSNotification$OSNotificationBuilder setLedColor(String p0) {
            this.ledColor = p0;
            return this;
        }

        public com.onesignal.OSNotification$OSNotificationBuilder setLockScreenVisibility(int p0) {
            this.lockScreenVisibility = p0;
            return this;
        }

        public com.onesignal.OSNotification$OSNotificationBuilder setNotificationExtender(androidx.core.app.n$f p0) {
            return this;
        }

        public com.onesignal.OSNotification$OSNotificationBuilder setNotificationId(String p0) {
            this.notificationId = p0;
            return this;
        }

        public com.onesignal.OSNotification$OSNotificationBuilder setPriority(int p0) {
            this.priority = p0;
            return this;
        }

        public com.onesignal.OSNotification$OSNotificationBuilder setRawPayload(String p0) {
            this.rawPayload = p0;
            return this;
        }

        public com.onesignal.OSNotification$OSNotificationBuilder setSenttime(long p0) {
            this.sentTime = p0;
            return this;
        }

        public com.onesignal.OSNotification$OSNotificationBuilder setSmallIcon(String p0) {
            this.smallIcon = p0;
            return this;
        }

        public com.onesignal.OSNotification$OSNotificationBuilder setSmallIconAccentColor(String p0) {
            this.smallIconAccentColor = p0;
            return this;
        }

        public com.onesignal.OSNotification$OSNotificationBuilder setSound(String p0) {
            this.sound = p0;
            return this;
        }

        public com.onesignal.OSNotification$OSNotificationBuilder setTTL(int p0) {
            this.ttl = p0;
            return this;
        }

        public com.onesignal.OSNotification$OSNotificationBuilder setTemplateId(String p0) {
            this.templateId = p0;
            return this;
        }

        public com.onesignal.OSNotification$OSNotificationBuilder setTemplateName(String p0) {
            this.templateName = p0;
            return this;
        }

        public com.onesignal.OSNotification$OSNotificationBuilder setTitle(String p0) {
            this.title = p0;
            return this;
        }

    }
}
