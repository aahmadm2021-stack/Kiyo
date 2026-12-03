package com.onesignal;

// Source file: SourceFile
class OneSignalRestClientWrapper implements com.onesignal.OneSignalAPIClient {
    OneSignalRestClientWrapper() {
        super();
    }

    public void get(String p0, com.onesignal.OneSignalApiResponseHandler p1, String p2) {
        OneSignalRestClientWrapper$3 v0 = new OneSignalRestClientWrapper$3(this, p1);
        OneSignalRestClient.get(p0, v0, p2);
    }

    public void getSync(String p0, com.onesignal.OneSignalApiResponseHandler p1, String p2) {
        OneSignalRestClientWrapper$4 v0 = new OneSignalRestClientWrapper$4(this, p1);
        OneSignalRestClient.getSync(p0, v0, p2);
    }

    public void post(String p0, org.json.JSONObject p1, com.onesignal.OneSignalApiResponseHandler p2) {
        OneSignalRestClientWrapper$2 v0 = new OneSignalRestClientWrapper$2(this, p2);
        OneSignalRestClient.post(p0, p1, v0);
    }

    public void postSync(String p0, org.json.JSONObject p1, com.onesignal.OneSignalApiResponseHandler p2) {
        OneSignalRestClientWrapper$6 v0 = new OneSignalRestClientWrapper$6(this, p2);
        OneSignalRestClient.postSync(p0, p1, v0);
    }

    public void put(String p0, org.json.JSONObject p1, com.onesignal.OneSignalApiResponseHandler p2) {
        OneSignalRestClientWrapper$1 v0 = new OneSignalRestClientWrapper$1(this, p2);
        OneSignalRestClient.put(p0, p1, v0);
    }

    public void putSync(String p0, org.json.JSONObject p1, com.onesignal.OneSignalApiResponseHandler p2) {
        OneSignalRestClientWrapper$5 v0 = new OneSignalRestClientWrapper$5(this, p2);
        OneSignalRestClient.putSync(p0, p1, v0);
    }

    // === Inner / Anonymous Class: OneSignalRestClientWrapper$1 ===
    // Source file: SourceFile
    class OneSignalRestClientWrapper$1 extends com.onesignal.OneSignalRestClient$ResponseHandler {
        final com.onesignal.OneSignalRestClientWrapper this$0;
        final com.onesignal.OneSignalApiResponseHandler val$responseHandler;

        OneSignalRestClientWrapper$1(com.onesignal.OneSignalRestClientWrapper p0, com.onesignal.OneSignalApiResponseHandler p1) {
            this.this$0 = p0;
            this.val$responseHandler = p1;
            super();
        }

        public void onFailure(int p0, String p1, Throwable p2) {
            this.val$responseHandler.onFailure(p0, p1, p2);
        }

        public void onSuccess(String p0) {
            this.val$responseHandler.onSuccess(p0);
        }

    }

    // === Inner / Anonymous Class: OneSignalRestClientWrapper$2 ===
    // Source file: SourceFile
    class OneSignalRestClientWrapper$2 extends com.onesignal.OneSignalRestClient$ResponseHandler {
        final com.onesignal.OneSignalRestClientWrapper this$0;
        final com.onesignal.OneSignalApiResponseHandler val$responseHandler;

        OneSignalRestClientWrapper$2(com.onesignal.OneSignalRestClientWrapper p0, com.onesignal.OneSignalApiResponseHandler p1) {
            this.this$0 = p0;
            this.val$responseHandler = p1;
            super();
        }

        public void onFailure(int p0, String p1, Throwable p2) {
            this.val$responseHandler.onFailure(p0, p1, p2);
        }

        public void onSuccess(String p0) {
            this.val$responseHandler.onSuccess(p0);
        }

    }

    // === Inner / Anonymous Class: OneSignalRestClientWrapper$3 ===
    // Source file: SourceFile
    class OneSignalRestClientWrapper$3 extends com.onesignal.OneSignalRestClient$ResponseHandler {
        final com.onesignal.OneSignalRestClientWrapper this$0;
        final com.onesignal.OneSignalApiResponseHandler val$responseHandler;

        OneSignalRestClientWrapper$3(com.onesignal.OneSignalRestClientWrapper p0, com.onesignal.OneSignalApiResponseHandler p1) {
            this.this$0 = p0;
            this.val$responseHandler = p1;
            super();
        }

        public void onFailure(int p0, String p1, Throwable p2) {
            this.val$responseHandler.onFailure(p0, p1, p2);
        }

        public void onSuccess(String p0) {
            this.val$responseHandler.onSuccess(p0);
        }

    }

    // === Inner / Anonymous Class: OneSignalRestClientWrapper$4 ===
    // Source file: SourceFile
    class OneSignalRestClientWrapper$4 extends com.onesignal.OneSignalRestClient$ResponseHandler {
        final com.onesignal.OneSignalRestClientWrapper this$0;
        final com.onesignal.OneSignalApiResponseHandler val$responseHandler;

        OneSignalRestClientWrapper$4(com.onesignal.OneSignalRestClientWrapper p0, com.onesignal.OneSignalApiResponseHandler p1) {
            this.this$0 = p0;
            this.val$responseHandler = p1;
            super();
        }

        public void onFailure(int p0, String p1, Throwable p2) {
            this.val$responseHandler.onFailure(p0, p1, p2);
        }

        public void onSuccess(String p0) {
            this.val$responseHandler.onSuccess(p0);
        }

    }

    // === Inner / Anonymous Class: OneSignalRestClientWrapper$5 ===
    // Source file: SourceFile
    class OneSignalRestClientWrapper$5 extends com.onesignal.OneSignalRestClient$ResponseHandler {
        final com.onesignal.OneSignalRestClientWrapper this$0;
        final com.onesignal.OneSignalApiResponseHandler val$responseHandler;

        OneSignalRestClientWrapper$5(com.onesignal.OneSignalRestClientWrapper p0, com.onesignal.OneSignalApiResponseHandler p1) {
            this.this$0 = p0;
            this.val$responseHandler = p1;
            super();
        }

        public void onFailure(int p0, String p1, Throwable p2) {
            this.val$responseHandler.onFailure(p0, p1, p2);
        }

        public void onSuccess(String p0) {
            this.val$responseHandler.onSuccess(p0);
        }

    }

    // === Inner / Anonymous Class: OneSignalRestClientWrapper$6 ===
    // Source file: SourceFile
    class OneSignalRestClientWrapper$6 extends com.onesignal.OneSignalRestClient$ResponseHandler {
        final com.onesignal.OneSignalRestClientWrapper this$0;
        final com.onesignal.OneSignalApiResponseHandler val$responseHandler;

        OneSignalRestClientWrapper$6(com.onesignal.OneSignalRestClientWrapper p0, com.onesignal.OneSignalApiResponseHandler p1) {
            this.this$0 = p0;
            this.val$responseHandler = p1;
            super();
        }

        public void onFailure(int p0, String p1, Throwable p2) {
            this.val$responseHandler.onFailure(p0, p1, p2);
        }

        public void onSuccess(String p0) {
            this.val$responseHandler.onSuccess(p0);
        }

    }
}
