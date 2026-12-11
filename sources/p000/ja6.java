package p000;

import io.flutter.embedding.android.KeyboardMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ja6 extends AbstractC2856u0 {

    /* JADX INFO: renamed from: w */
    public C0017ab f8308w;

    /* JADX INFO: renamed from: x */
    public final int f8309x;

    public ja6(C0017ab c0017ab, int i) {
        this.f8308w = c0017ab;
        this.f8309x = i;
    }

    @Override // p000.AbstractC2856u0
    /* JADX INFO: renamed from: c */
    public final void mo6375c() {
        AtomicLong atomicLong;
        long j;
        int i;
        int i2;
        boolean z;
        C0017ab c0017ab = this.f8308w;
        this.f8308w = null;
        if (c0017ab == null) {
            return;
        }
        AtomicReference atomicReference = (AtomicReference) c0017ab.f181c;
        do {
            atomicLong = (AtomicLong) c0017ab.f180b;
            j = atomicLong.get();
            i = (int) j;
            long j2 = j >>> 32;
            if (i == Integer.MIN_VALUE) {
                StringBuilder sb = new StringBuilder(String.valueOf(j).length() + 13);
                sb.append("Refcount is: ");
                sb.append(j);
                throw new AssertionError(sb.toString());
            }
            i2 = (int) j2;
            z = i == -2147483647;
            if (z) {
                i2++;
            }
        } while (!atomicLong.compareAndSet(j, (((long) i2) << 32) | (KeyboardMap.kValueMask & ((long) (i - 1)))));
        if (z) {
            while (true) {
                la6 la6Var = (la6) atomicReference.get();
                if (la6Var != null) {
                    if (la6Var.f9761w <= this.f8309x) {
                        la6Var.cancel(true);
                        while (!atomicReference.compareAndSet(la6Var, null)) {
                            if (atomicReference.get() != la6Var) {
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
            }
        }
    }

    @Override // p000.AbstractC2856u0
    /* JADX INFO: renamed from: j */
    public final String mo6376j() {
        InterfaceC2870ue interfaceC2870ue;
        C0017ab c0017ab = this.f8308w;
        if (c0017ab == null || (interfaceC2870ue = (InterfaceC2870ue) ((xx5) c0017ab.f179a).f19272b) == null) {
            return null;
        }
        String string = interfaceC2870ue.toString();
        String strM7636l = n32.m7636l(new StringBuilder(string.length() + 11), "callable=[", string, "]");
        la6 la6Var = (la6) ((AtomicReference) this.f8308w.f181c).get();
        if (la6Var == null) {
            return strM7636l;
        }
        int length = strM7636l.length();
        String string2 = la6Var.toString();
        return ba0.m1380s(new StringBuilder(string2.length() + length + 9 + 1), strM7636l, ", trial=[", string2, "]");
    }
}
