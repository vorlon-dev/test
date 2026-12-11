package p000;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.ServiceConfigurationError;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class ka0 {

    /* JADX INFO: renamed from: a */
    public static final List f9042a;

    static {
        try {
            Iterator it = Arrays.asList(new C2782s8()).iterator();
            it.getClass();
            f9042a = tw3.m10162U(new e70(new m32(it, 1)));
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }
}
