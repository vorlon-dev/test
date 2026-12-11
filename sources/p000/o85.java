package p000;

import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class o85 {
    protected transient int zza;

    /* JADX INFO: renamed from: d */
    public static void m8007d(Iterable iterable, List list) {
        iterable.getClass();
        if (iterable instanceof rb5) {
            list.addAll((Collection) iterable);
            return;
        }
        if (iterable instanceof Collection) {
            int size = ((Collection) iterable).size();
            if (list instanceof ArrayList) {
                ((ArrayList) list).ensureCapacity(list.size() + size);
            } else if (list instanceof ub5) {
                ub5 ub5Var = (ub5) list;
                int i = ub5Var.f16880c + size;
                int length = ub5Var.f16879b.length;
                if (i > length) {
                    if (length != 0) {
                        while (length < i) {
                            length = vc4.m10661n(length, 3, 2, 1, 10);
                        }
                        ub5Var.f16879b = Arrays.copyOf(ub5Var.f16879b, length);
                    } else {
                        ub5Var.f16879b = new Object[Math.max(i, 10)];
                    }
                }
            }
        }
        int size2 = list.size();
        if (!(iterable instanceof List) || !(iterable instanceof RandomAccess)) {
            for (Object obj : iterable) {
                if (obj == null) {
                    x95.m11219a(size2, list);
                    throw null;
                }
                list.add(obj);
            }
            return;
        }
        List list2 = (List) iterable;
        int size3 = list2.size();
        for (int i2 = 0; i2 < size3; i2++) {
            Object obj2 = list2.get(i2);
            if (obj2 == null) {
                x95.m11219a(size2, list);
                throw null;
            }
            list.add(obj2);
        }
    }

    /* JADX INFO: renamed from: a */
    public final byte[] m8008a() {
        try {
            aa5 aa5Var = (aa5) this;
            int iM284m = aa5Var.m284m();
            byte[] bArr = new byte[iM284m];
            boolean z = j95.f8292b;
            a95 a95Var = new a95(bArr, iM284m);
            aa5Var.m277f(a95Var);
            if (a95Var.m267x() > 0) {
                throw new IllegalStateException("Did not write as much data as expected.");
            }
            if (a95Var.m267x() >= 0) {
                return bArr;
            }
            throw new IllegalStateException("Wrote more data than expected.");
        } catch (IOException e) {
            String name = getClass().getName();
            xh2.m11308n(n32.m7636l(new StringBuilder(name.length() + 72), "Serializing ", name, " to a byte array threw an IOException (should never happen)."), e);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m8009b(OutputStream outputStream) {
        aa5 aa5Var = (aa5) this;
        int iM284m = aa5Var.m284m();
        boolean z = j95.f8292b;
        if (iM284m > 4096) {
            iM284m = 4096;
        }
        c95 c95Var = new c95(outputStream, iM284m);
        aa5Var.m277f(c95Var);
        if (c95Var.f2131e > 0) {
            c95Var.m1880B();
        }
    }

    /* JADX INFO: renamed from: c */
    public abstract int mo276c(yb5 yb5Var);
}
