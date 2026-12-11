package p008j$.time.chrono;

import p008j$.time.temporal.EnumC2307a;

/* JADX INFO: renamed from: j$.time.chrono.f0 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class AbstractC2241f0 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f7836a;

    static {
        int[] iArr = new int[EnumC2307a.values().length];
        f7836a = iArr;
        try {
            iArr[EnumC2307a.PROLEPTIC_MONTH.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f7836a[EnumC2307a.YEAR_OF_ERA.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f7836a[EnumC2307a.YEAR.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}
