package p000;

/* JADX INFO: renamed from: g9 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class AbstractC1471g9 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f5698a;

    static {
        int[] iArr = new int[EnumC2842tp.values().length];
        try {
            iArr[EnumC2842tp.FROZEN_PROCESS.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[EnumC2842tp.RESPONSIVE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[EnumC2842tp.FOREGROUND_ANR.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[EnumC2842tp.BACKGROUND_WARNING.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f5698a = iArr;
    }
}
