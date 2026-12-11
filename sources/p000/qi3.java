package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class qi3 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f14178a;

    static {
        int[] iArr = new int[uv0.values().length];
        try {
            iArr[uv0.NO_DEFAULT_FIREBASE_APP.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[uv0.REGISTER_API_UNAVAILABLE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[uv0.PLAY_SERVICES_OUTDATED.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[uv0.REGISTRATION_FAILED.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f14178a = iArr;
    }
}
