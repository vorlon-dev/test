package p000;

import kotlin.Result;

/* JADX INFO: renamed from: he */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1527he {

    /* JADX INFO: renamed from: a */
    public static final int f6544a;

    static {
        Object objM1370i;
        try {
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            objM1370i = Result.m12273constructorimpl(property != null ? v74.m10606T0(property) : null);
        } catch (Throwable th) {
            objM1370i = ba0.m1370i(th);
        }
        Integer num = (Integer) (Result.m12279isFailureimpl(objM1370i) ? null : objM1370i);
        f6544a = num != null ? num.intValue() : 2097152;
    }
}
