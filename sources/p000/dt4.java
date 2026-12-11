package p000;

import android.os.Build;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class dt4 {

    /* JADX INFO: renamed from: a */
    public static boolean f3901a;

    /* JADX INFO: renamed from: b */
    public static Method f3902b;

    /* JADX INFO: renamed from: c */
    public static final boolean f3903c;

    static {
        f3903c = Build.VERSION.SDK_INT >= 27;
    }
}
