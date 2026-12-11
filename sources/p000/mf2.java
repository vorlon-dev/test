package p000;

import android.os.Looper;
import java.util.Arrays;
import java.util.Iterator;
import java.util.ServiceConfigurationError;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class mf2 {

    /* JADX INFO: renamed from: a */
    public static final pf1 f10544a;

    static {
        String property;
        int i = rb4.f14688a;
        Object next = null;
        try {
            property = System.getProperty("kotlinx.coroutines.fast.service.loader");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property != null) {
            Boolean.parseBoolean(property);
        }
        try {
            Iterator it = Arrays.asList(new C2733r8()).iterator();
            it.getClass();
            Iterator it2 = tw3.m10162U(new e70(new m32(it, 1))).iterator();
            if (it2.hasNext()) {
                next = it2.next();
                if (it2.hasNext()) {
                    ((C2733r8) next).getClass();
                    do {
                        ((C2733r8) it2.next()).getClass();
                    } while (it2.hasNext());
                }
            }
            if (((C2733r8) next) == null) {
                C0522cg.m1953m("Module with the Main dispatcher is missing. Add dependency providing the Main dispatcher, e.g. 'kotlinx-coroutines-android' and ensure it has the same version as 'kotlinx-coroutines-core'");
                return;
            }
            Looper mainLooper = Looper.getMainLooper();
            if (mainLooper != null) {
                f10544a = new pf1(qf1.m9193a(mainLooper), false);
            } else {
                C0522cg.m1953m("The main looper is not available");
            }
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }
}
