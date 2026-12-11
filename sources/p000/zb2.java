package p000;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class zb2 {

    /* JADX INFO: renamed from: a */
    public static final Set f20415a = i15.m4789u(429, 502, 503, 504);

    /* JADX INFO: renamed from: a */
    public static final vu0 m11911a(int i, boolean z) {
        if (z) {
            return vu0.SUCCESS;
        }
        if (i == -1) {
            return vu0.RETRYABLE;
        }
        return f20415a.contains(Integer.valueOf(i)) ? vu0.RETRYABLE : vu0.PERMANENT;
    }
}
