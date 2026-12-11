package p000;

/* JADX INFO: renamed from: l8 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2451l8 {

    /* JADX INFO: renamed from: a */
    public static final Class f9721a;

    /* JADX INFO: renamed from: b */
    public static final boolean f9722b;

    static {
        Class<?> cls;
        Class<?> cls2 = null;
        try {
            cls = Class.forName("libcore.io.Memory");
        } catch (Throwable unused) {
            cls = null;
        }
        f9721a = cls;
        try {
            cls2 = Class.forName("org.robolectric.Robolectric");
        } catch (Throwable unused2) {
        }
        f9722b = cls2 != null;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m7108a() {
        return (f9721a == null || f9722b) ? false : true;
    }
}
