package com.onesignal.common;

/* JADX INFO: renamed from: com.onesignal.common.a */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class AbstractC1089a {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f3033a;

    static {
        int[] iArr = new int[AndroidUtils.EnumC1088a.values().length];
        try {
            iArr[AndroidUtils.EnumC1088a.DATA.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[AndroidUtils.EnumC1088a.HTTPS.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[AndroidUtils.EnumC1088a.HTTP.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f3033a = iArr;
    }
}
