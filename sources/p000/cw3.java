package p000;

import androidx.media3.exoplayer.rtsp.SessionDescription;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class cw3 {

    /* JADX INFO: renamed from: a */
    public static final xv3 f3286a;

    /* JADX INFO: renamed from: b */
    public static final int f3287b;

    /* JADX INFO: renamed from: c */
    public static final int f3288c;

    /* JADX INFO: renamed from: d */
    public static final int f3289d;

    /* JADX INFO: renamed from: e */
    public static final int f3290e;

    /* JADX INFO: renamed from: f */
    public static final AtomicReferenceArray f3291f;

    /* JADX INFO: renamed from: g */
    public static final AtomicReferenceArray f3292g;

    static {
        int iIntValue;
        int i = 0;
        xv3.Companion.getClass();
        f3286a = new xv3(new byte[0], 0, 0, null);
        int iHighestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        f3287b = iHighestOneBit;
        int i2 = iHighestOneBit / 2;
        int i3 = i2 >= 1 ? i2 : 1;
        f3288c = i3;
        String property = System.getProperty("kotlinx.io.pool.size.bytes", nz1.m7903b(System.getProperty("java.vm.name"), "Dalvik") ? SessionDescription.SUPPORTED_SDP_VERSION : "4194304");
        property.getClass();
        Integer numM10606T0 = v74.m10606T0(property);
        if (numM10606T0 != null && (iIntValue = numM10606T0.intValue()) >= 0) {
            i = iIntValue;
        }
        f3289d = i;
        int i4 = i / i3;
        if (i4 < 8192) {
            i4 = 8192;
        }
        f3290e = i4;
        f3291f = new AtomicReferenceArray(iHighestOneBit);
        f3292g = new AtomicReferenceArray(i3);
    }

    /* JADX INFO: renamed from: a */
    public static final void m2802a(xv3 xv3Var) {
        xv3 xv3Var2 = f3286a;
        xv3Var.getClass();
        if (xv3Var.f19221f != null || xv3Var.f19222g != null) {
            C0522cg.m1952l("Failed requirement.");
            return;
        }
        dm3 dm3Var = xv3Var.f19219d;
        if (dm3Var != null && dm3Var.f3812a != 0) {
            int iDecrementAndGet = dm3.f3811b.decrementAndGet(dm3Var);
            if (iDecrementAndGet >= 0) {
                return;
            }
            if (iDecrementAndGet != -1) {
                a73.m200k(iDecrementAndGet + 1, "Shared copies count is negative: ");
                return;
            }
            dm3Var.f3812a = 0;
        }
        AtomicReferenceArray atomicReferenceArray = f3291f;
        int id = (int) ((((long) f3287b) - 1) & Thread.currentThread().getId());
        xv3Var.f19217b = 0;
        xv3Var.f19220e = true;
        while (true) {
            xv3 xv3Var3 = (xv3) atomicReferenceArray.get(id);
            if (xv3Var3 != xv3Var2) {
                int i = xv3Var3 != null ? xv3Var3.f19218c : 0;
                if (i < 65536) {
                    xv3Var.f19221f = xv3Var3;
                    xv3Var.f19218c = i + 8192;
                    while (!atomicReferenceArray.compareAndSet(id, xv3Var3, xv3Var)) {
                        if (atomicReferenceArray.get(id) != xv3Var3) {
                        }
                    }
                    return;
                }
                if (f3289d <= 0) {
                    return;
                }
                xv3Var.f19217b = 0;
                xv3Var.f19220e = true;
                int id2 = (int) ((((long) f3288c) - 1) & Thread.currentThread().getId());
                AtomicReferenceArray atomicReferenceArray2 = f3292g;
                int i2 = 0;
                while (true) {
                    xv3 xv3Var4 = (xv3) atomicReferenceArray2.get(id2);
                    if (xv3Var4 != xv3Var2) {
                        int i3 = (xv3Var4 != null ? xv3Var4.f19218c : 0) + 8192;
                        if (i3 <= f3290e) {
                            xv3Var.f19221f = xv3Var4;
                            xv3Var.f19218c = i3;
                            while (!atomicReferenceArray2.compareAndSet(id2, xv3Var4, xv3Var)) {
                                if (atomicReferenceArray2.get(id2) != xv3Var4) {
                                }
                            }
                            return;
                        }
                        int i4 = f3288c;
                        if (i2 >= i4) {
                            return;
                        }
                        i2++;
                        id2 = (id2 + 1) & (i4 - 1);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static final xv3 m2803b() {
        AtomicReferenceArray atomicReferenceArray;
        xv3 xv3Var;
        xv3 xv3Var2;
        int id = (int) ((((long) f3287b) - 1) & Thread.currentThread().getId());
        do {
            atomicReferenceArray = f3291f;
            xv3Var = f3286a;
            xv3Var2 = (xv3) atomicReferenceArray.getAndSet(id, xv3Var);
        } while (nz1.m7903b(xv3Var2, xv3Var));
        if (xv3Var2 != null) {
            atomicReferenceArray.set(id, xv3Var2.f19221f);
            xv3Var2.f19221f = null;
            xv3Var2.f19218c = 0;
            return xv3Var2;
        }
        atomicReferenceArray.set(id, null);
        if (f3289d <= 0) {
            xv3.Companion.getClass();
            return new xv3();
        }
        int i = f3288c;
        int id2 = (int) (Thread.currentThread().getId() & (((long) i) - 1));
        int i2 = 0;
        while (true) {
            AtomicReferenceArray atomicReferenceArray2 = f3292g;
            xv3 xv3Var3 = (xv3) atomicReferenceArray2.getAndSet(id2, xv3Var);
            if (!nz1.m7903b(xv3Var3, xv3Var)) {
                if (xv3Var3 != null) {
                    atomicReferenceArray2.set(id2, xv3Var3.f19221f);
                    xv3Var3.f19221f = null;
                    xv3Var3.f19218c = 0;
                    return xv3Var3;
                }
                atomicReferenceArray2.set(id2, null);
                if (i2 >= i) {
                    xv3.Companion.getClass();
                    return new xv3();
                }
                id2 = (id2 + 1) & (i - 1);
                i2++;
            }
        }
    }
}
