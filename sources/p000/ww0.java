package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class ww0 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f18576a;

    static {
        int[] iArr = new int[jn3.values().length];
        try {
            iArr[jn3.INVALID_APP_ID.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[jn3.INVALID_SDK_VERSION.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[jn3.NON_SUCCESS_HTTP.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[jn3.EMPTY_BODY.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[jn3.INVALID_JSON.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        f18576a = iArr;
    }
}
