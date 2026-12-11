package p000;

import androidx.media3.exoplayer.upstream.CmcdData;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: r0 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2725r0 extends lh0 {

    /* JADX INFO: renamed from: k */
    public static final Unsafe f14488k;

    /* JADX INFO: renamed from: l */
    public static final long f14489l;

    /* JADX INFO: renamed from: m */
    public static final long f14490m;

    /* JADX INFO: renamed from: n */
    public static final long f14491n;

    /* JADX INFO: renamed from: o */
    public static final long f14492o;

    /* JADX INFO: renamed from: p */
    public static final long f14493p;

    static {
        Unsafe unsafe;
        try {
            try {
                unsafe = Unsafe.getUnsafe();
            } catch (SecurityException unused) {
                unsafe = (Unsafe) AccessController.doPrivileged(new C2680q0());
            }
            try {
                f14490m = unsafe.objectFieldOffset(AbstractC2856u0.class.getDeclaredField("c"));
                f14489l = unsafe.objectFieldOffset(AbstractC2856u0.class.getDeclaredField("b"));
                f14491n = unsafe.objectFieldOffset(AbstractC2856u0.class.getDeclaredField(CmcdData.OBJECT_TYPE_AUDIO_ONLY));
                f14492o = unsafe.objectFieldOffset(C2772s0.class.getDeclaredField(CmcdData.OBJECT_TYPE_AUDIO_ONLY));
                f14493p = unsafe.objectFieldOffset(C2772s0.class.getDeclaredField("b"));
                f14488k = unsafe;
            } catch (NoSuchFieldException e) {
                qg1.m9205m(e);
            }
        } catch (PrivilegedActionException e2) {
            xh2.m11308n("Could not initialize intrinsics", e2.getCause());
        }
    }

    @Override // p000.lh0
    /* JADX INFO: renamed from: J */
    public final void mo3495J(C2772s0 c2772s0, C2772s0 c2772s1) {
        f14488k.putObject(c2772s0, f14493p, c2772s1);
    }

    @Override // p000.lh0
    /* JADX INFO: renamed from: K */
    public final void mo3496K(C2772s0 c2772s0, Thread thread) {
        f14488k.putObject(c2772s0, f14492o, thread);
    }

    @Override // p000.lh0
    /* JADX INFO: renamed from: b */
    public final boolean mo3497b(AbstractC2856u0 abstractC2856u0, C1293d0 c1293d0, C1293d0 c1293d1) {
        return AbstractC2585o0.m7936a(f14488k, abstractC2856u0, f14489l, c1293d0, c1293d1);
    }

    @Override // p000.lh0
    /* JADX INFO: renamed from: c */
    public final boolean mo3498c(AbstractC2856u0 abstractC2856u0, Object obj, Object obj2) {
        return AbstractC2636p0.m8714a(f14488k, abstractC2856u0, f14491n, obj, obj2);
    }

    @Override // p000.lh0
    /* JADX INFO: renamed from: d */
    public final boolean mo3499d(AbstractC2856u0 abstractC2856u0, C2772s0 c2772s0, C2772s0 c2772s1) {
        return AbstractC2545n0.m7606a(f14488k, abstractC2856u0, f14490m, c2772s0, c2772s1);
    }

    @Override // p000.lh0
    /* JADX INFO: renamed from: w */
    public final C1293d0 mo3500w(AbstractC2856u0 abstractC2856u0) {
        C1293d0 c1293d0;
        C1293d0 c1293d1 = C1293d0.f3340d;
        do {
            c1293d0 = abstractC2856u0.f16648b;
            if (c1293d1 == c1293d0) {
                break;
            }
        } while (!mo3497b(abstractC2856u0, c1293d0, c1293d1));
        return c1293d0;
    }

    @Override // p000.lh0
    /* JADX INFO: renamed from: x */
    public final C2772s0 mo3501x(AbstractC2856u0 abstractC2856u0) {
        C2772s0 c2772s0;
        C2772s0 c2772s1 = C2772s0.f15099c;
        do {
            c2772s0 = abstractC2856u0.f16649c;
            if (c2772s1 == c2772s0) {
                break;
            }
        } while (!mo3499d(abstractC2856u0, c2772s0, c2772s1));
        return c2772s0;
    }
}
