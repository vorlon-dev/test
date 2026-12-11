package p008j$.time.chrono;

import p008j$.time.temporal.EnumC2307a;

/* JADX INFO: renamed from: j$.time.chrono.i */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class AbstractC2246i {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f7846a;

    static {
        int[] iArr = new int[EnumC2307a.values().length];
        f7846a = iArr;
        try {
            iArr[EnumC2307a.INSTANT_SECONDS.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f7846a[EnumC2307a.OFFSET_SECONDS.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}
