package com.android.billingclient.api;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class zzcm {
    public static final BillingResult A;
    public static final BillingResult B;
    public static final BillingResult C;
    public static final BillingResult D;
    public static final BillingResult E;
    public static final BillingResult a;
    public static final BillingResult b;
    public static final BillingResult c;
    public static final BillingResult d;
    public static final BillingResult e;
    public static final BillingResult f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final BillingResult f652g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final BillingResult f653h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final BillingResult f654i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final BillingResult f655j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final BillingResult f656k;
    public static final BillingResult l;
    public static final BillingResult m;
    public static final BillingResult n;
    public static final BillingResult o;
    public static final BillingResult p;
    public static final BillingResult q;
    public static final BillingResult r;
    public static final BillingResult s;
    public static final BillingResult t;
    public static final BillingResult u;
    public static final BillingResult v;
    public static final BillingResult w;
    public static final BillingResult x;
    public static final BillingResult y;
    public static final BillingResult z;

    static {
        BillingResult.Builder builderNewBuilder = BillingResult.newBuilder();
        builderNewBuilder.setResponseCode(3);
        builderNewBuilder.setDebugMessage("Google Play In-app Billing API version is less than 3");
        builderNewBuilder.build();
        BillingResult.Builder builderNewBuilder2 = BillingResult.newBuilder();
        builderNewBuilder2.setResponseCode(3);
        builderNewBuilder2.setDebugMessage("Google Play In-app Billing API version is less than 9");
        a = builderNewBuilder2.build();
        BillingResult.Builder builderNewBuilder3 = BillingResult.newBuilder();
        builderNewBuilder3.setResponseCode(3);
        builderNewBuilder3.setDebugMessage("Billing service unavailable on device.");
        b = builderNewBuilder3.build();
        BillingResult.Builder builderNewBuilder4 = BillingResult.newBuilder();
        builderNewBuilder4.setResponseCode(2);
        builderNewBuilder4.setDebugMessage("Billing service unavailable on device.");
        c = builderNewBuilder4.build();
        BillingResult.Builder builderNewBuilder5 = BillingResult.newBuilder();
        builderNewBuilder5.setResponseCode(5);
        builderNewBuilder5.setDebugMessage("Client is already in the process of connecting to billing service.");
        d = builderNewBuilder5.build();
        BillingResult.Builder builderNewBuilder6 = BillingResult.newBuilder();
        builderNewBuilder6.setResponseCode(5);
        builderNewBuilder6.setDebugMessage("The list of SKUs can't be empty.");
        builderNewBuilder6.build();
        BillingResult.Builder builderNewBuilder7 = BillingResult.newBuilder();
        builderNewBuilder7.setResponseCode(5);
        builderNewBuilder7.setDebugMessage("SKU type can't be empty.");
        builderNewBuilder7.build();
        BillingResult.Builder builderNewBuilder8 = BillingResult.newBuilder();
        builderNewBuilder8.setResponseCode(5);
        builderNewBuilder8.setDebugMessage("Product type can't be empty.");
        e = builderNewBuilder8.build();
        BillingResult.Builder builderNewBuilder9 = BillingResult.newBuilder();
        builderNewBuilder9.setResponseCode(-2);
        builderNewBuilder9.setDebugMessage("Client does not support extra params.");
        f = builderNewBuilder9.build();
        BillingResult.Builder builderNewBuilder10 = BillingResult.newBuilder();
        builderNewBuilder10.setResponseCode(5);
        builderNewBuilder10.setDebugMessage("Invalid purchase token.");
        f652g = builderNewBuilder10.build();
        BillingResult.Builder builderNewBuilder11 = BillingResult.newBuilder();
        builderNewBuilder11.setResponseCode(6);
        builderNewBuilder11.setDebugMessage("An internal error occurred.");
        f653h = builderNewBuilder11.build();
        BillingResult.Builder builderNewBuilder12 = BillingResult.newBuilder();
        builderNewBuilder12.setResponseCode(5);
        builderNewBuilder12.setDebugMessage("SKU can't be null.");
        builderNewBuilder12.build();
        BillingResult.Builder builderNewBuilder13 = BillingResult.newBuilder();
        builderNewBuilder13.setResponseCode(0);
        f654i = builderNewBuilder13.build();
        BillingResult.Builder builderNewBuilder14 = BillingResult.newBuilder();
        builderNewBuilder14.setResponseCode(-1);
        builderNewBuilder14.setDebugMessage("Service connection is disconnected.");
        f655j = builderNewBuilder14.build();
        BillingResult.Builder builderNewBuilder15 = BillingResult.newBuilder();
        builderNewBuilder15.setResponseCode(2);
        builderNewBuilder15.setDebugMessage("Timeout communicating with service.");
        f656k = builderNewBuilder15.build();
        BillingResult.Builder builderNewBuilder16 = BillingResult.newBuilder();
        builderNewBuilder16.setResponseCode(-2);
        builderNewBuilder16.setDebugMessage("Client does not support subscriptions.");
        l = builderNewBuilder16.build();
        BillingResult.Builder builderNewBuilder17 = BillingResult.newBuilder();
        builderNewBuilder17.setResponseCode(-2);
        builderNewBuilder17.setDebugMessage("Client does not support subscriptions update.");
        m = builderNewBuilder17.build();
        BillingResult.Builder builderNewBuilder18 = BillingResult.newBuilder();
        builderNewBuilder18.setResponseCode(-2);
        builderNewBuilder18.setDebugMessage("Client does not support get purchase history.");
        builderNewBuilder18.build();
        BillingResult.Builder builderNewBuilder19 = BillingResult.newBuilder();
        builderNewBuilder19.setResponseCode(-2);
        builderNewBuilder19.setDebugMessage("Client does not support price change confirmation.");
        n = builderNewBuilder19.build();
        BillingResult.Builder builderNewBuilder20 = BillingResult.newBuilder();
        builderNewBuilder20.setResponseCode(-2);
        builderNewBuilder20.setDebugMessage("Play Store version installed does not support cross selling products.");
        o = builderNewBuilder20.build();
        BillingResult.Builder builderNewBuilder21 = BillingResult.newBuilder();
        builderNewBuilder21.setResponseCode(-2);
        builderNewBuilder21.setDebugMessage("Client does not support multi-item purchases.");
        p = builderNewBuilder21.build();
        BillingResult.Builder builderNewBuilder22 = BillingResult.newBuilder();
        builderNewBuilder22.setResponseCode(-2);
        builderNewBuilder22.setDebugMessage("Client does not support offer_id_token.");
        q = builderNewBuilder22.build();
        BillingResult.Builder builderNewBuilder23 = BillingResult.newBuilder();
        builderNewBuilder23.setResponseCode(-2);
        builderNewBuilder23.setDebugMessage("Client does not support ProductDetails.");
        r = builderNewBuilder23.build();
        BillingResult.Builder builderNewBuilder24 = BillingResult.newBuilder();
        builderNewBuilder24.setResponseCode(-2);
        builderNewBuilder24.setDebugMessage("Client does not support in-app messages.");
        s = builderNewBuilder24.build();
        BillingResult.Builder builderNewBuilder25 = BillingResult.newBuilder();
        builderNewBuilder25.setResponseCode(-2);
        builderNewBuilder25.setDebugMessage("Client does not support user choice billing.");
        builderNewBuilder25.build();
        BillingResult.Builder builderNewBuilder26 = BillingResult.newBuilder();
        builderNewBuilder26.setResponseCode(-2);
        builderNewBuilder26.setDebugMessage("Play Store version installed does not support external offer.");
        t = builderNewBuilder26.build();
        BillingResult.Builder builderNewBuilder27 = BillingResult.newBuilder();
        builderNewBuilder27.setResponseCode(-2);
        builderNewBuilder27.setDebugMessage("Play Store version installed does not support multi-item purchases with season pass in one cart.");
        u = builderNewBuilder27.build();
        BillingResult.Builder builderNewBuilder28 = BillingResult.newBuilder();
        builderNewBuilder28.setResponseCode(-2);
        builderNewBuilder28.setDebugMessage("Play Store version installed does not support querying AutoPay plan purchase.");
        v = builderNewBuilder28.build();
        BillingResult.Builder builderNewBuilder29 = BillingResult.newBuilder();
        builderNewBuilder29.setResponseCode(-2);
        builderNewBuilder29.setDebugMessage("Play Store version installed does not support including suspended subscriptions.");
        w = builderNewBuilder29.build();
        BillingResult.Builder builderNewBuilder30 = BillingResult.newBuilder();
        builderNewBuilder30.setResponseCode(5);
        builderNewBuilder30.setDebugMessage("Unknown feature");
        x = builderNewBuilder30.build();
        BillingResult.Builder builderNewBuilder31 = BillingResult.newBuilder();
        builderNewBuilder31.setResponseCode(-2);
        builderNewBuilder31.setDebugMessage("Play Store version installed does not support get billing config.");
        y = builderNewBuilder31.build();
        BillingResult.Builder builderNewBuilder32 = BillingResult.newBuilder();
        builderNewBuilder32.setResponseCode(-2);
        builderNewBuilder32.setDebugMessage("Query product details with serialized docid is not supported.");
        z = builderNewBuilder32.build();
        BillingResult.Builder builderNewBuilder33 = BillingResult.newBuilder();
        builderNewBuilder33.setResponseCode(-2);
        builderNewBuilder33.setDebugMessage("Play Store version installed does not support launching external offer flow.");
        builderNewBuilder33.build();
        BillingResult.Builder builderNewBuilder34 = BillingResult.newBuilder();
        builderNewBuilder34.setResponseCode(4);
        builderNewBuilder34.setDebugMessage("Item is unavailable for purchase.");
        A = builderNewBuilder34.build();
        BillingResult.Builder builderNewBuilder35 = BillingResult.newBuilder();
        builderNewBuilder35.setResponseCode(-2);
        builderNewBuilder35.setDebugMessage("Query product details with developer specified account is not supported.");
        B = builderNewBuilder35.build();
        BillingResult.Builder builderNewBuilder36 = BillingResult.newBuilder();
        builderNewBuilder36.setResponseCode(-2);
        builderNewBuilder36.setDebugMessage("Play Store version installed does not support alternative billing only.");
        C = builderNewBuilder36.build();
        BillingResult.Builder builderNewBuilder37 = BillingResult.newBuilder();
        builderNewBuilder37.setResponseCode(5);
        builderNewBuilder37.setDebugMessage("To use this API you must specify a PurchasesUpdateListener when initializing a BillingClient.");
        D = builderNewBuilder37.build();
        BillingResult.Builder builderNewBuilder38 = BillingResult.newBuilder();
        builderNewBuilder38.setResponseCode(6);
        builderNewBuilder38.setDebugMessage("An error occurred while retrieving billing override.");
        E = builderNewBuilder38.build();
        BillingResult.Builder builderNewBuilder39 = BillingResult.newBuilder();
        builderNewBuilder39.setResponseCode(-2);
        builderNewBuilder39.setDebugMessage("Play Store version installed does not support the provided billing program.");
        builderNewBuilder39.build();
        BillingResult.Builder builderNewBuilder40 = BillingResult.newBuilder();
        builderNewBuilder40.setResponseCode(-2);
        builderNewBuilder40.setDebugMessage("Play Store version installed does not support launching external links.");
        builderNewBuilder40.build();
    }

    public static BillingResult a(int i2, String str) {
        BillingResult.Builder builderNewBuilder = BillingResult.newBuilder();
        builderNewBuilder.setResponseCode(i2);
        builderNewBuilder.setDebugMessage(str);
        return builderNewBuilder.build();
    }
}
