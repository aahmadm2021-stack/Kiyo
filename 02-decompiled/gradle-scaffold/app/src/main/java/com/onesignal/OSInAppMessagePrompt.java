package com.onesignal;

// Source file: SourceFile
public abstract class OSInAppMessagePrompt {
    private boolean prompted;

    OSInAppMessagePrompt() {
        super();
        this.prompted = 0;
    }

    abstract String getPromptKey();

    abstract void handlePrompt(com.onesignal.OneSignal$OSPromptActionCompletionCallback p0);

    boolean hasPrompted() {
        return this.prompted;
    }

    void setPrompted(boolean p0) {
        this.prompted = p0;
    }

    public String toString() {
        StringBuilder v0 = new StringBuilder();
        v0.append("OSInAppMessagePrompt{key=");
        String v1 = this.getPromptKey();
        v0.append(v1);
        v0.append(" prompted=");
        v0.append(this.prompted);
        v0.append(125);
        String v0 = v0.toString();
        return v0;
    }

}