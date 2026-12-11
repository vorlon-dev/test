package p008j$.time.chrono;

import p008j$.time.temporal.EnumC2307a;

/* JADX INFO: renamed from: j$.time.chrono.n */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class AbstractC2253n {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f7854a;

    static {
        int[] iArr = new int[EnumC2307a.values().length];
        f7854a = iArr;
        try {
            iArr[EnumC2307a.DAY_OF_MONTH.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f7854a[EnumC2307a.DAY_OF_YEAR.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f7854a[EnumC2307a.ALIGNED_WEEK_OF_MONTH.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f7854a[EnumC2307a.YEAR.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f7854a[EnumC2307a.YEAR_OF_ERA.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            f7854a[EnumC2307a.ERA.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
    }
}
