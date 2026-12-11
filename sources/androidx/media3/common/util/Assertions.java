package androidx.media3.common.util;

import android.os.Looper;
import android.text.TextUtils;
import p000.jd1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class Assertions {
    private Assertions() {
    }

    @Deprecated
    public static void checkArgument(boolean z) {
        jd1.m6441n(z);
    }

    @Deprecated
    public static int checkIndex(int i, int i2, int i3) {
        if (i < i2 || i >= i3) {
            throw new IndexOutOfBoundsException();
        }
        return i;
    }

    @Deprecated
    public static void checkMainThread() {
        jd1.m6401A(Looper.myLooper() == Looper.getMainLooper(), "Not in application's main thread");
    }

    @Deprecated
    public static String checkNotEmpty(String str) {
        jd1.m6441n(!TextUtils.isEmpty(str));
        return str;
    }

    @Deprecated
    public static <T> T checkNotNull(T t, Object obj) {
        jd1.m6448t(t, obj);
        return t;
    }

    @Deprecated
    public static void checkState(boolean z) {
        jd1.m6454z(z);
    }

    @Deprecated
    public static <T> T checkStateNotNull(T t, Object obj) {
        jd1.m6448t(t, obj);
        return t;
    }

    @Deprecated
    public static void checkArgument(boolean z, Object obj) {
        jd1.m6443o(z, obj);
    }

    @Deprecated
    public static <T> T checkNotNull(T t) {
        t.getClass();
        return t;
    }

    @Deprecated
    public static void checkState(boolean z, Object obj) {
        jd1.m6401A(z, obj);
    }

    @Deprecated
    public static <T> T checkStateNotNull(T t) {
        t.getClass();
        return t;
    }

    @Deprecated
    public static String checkNotEmpty(String str, Object obj) {
        jd1.m6443o(!TextUtils.isEmpty(str), obj);
        return str;
    }
}
