package p000;

import java.io.File;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class da3 implements Comparable {
    public static final ca3 Companion = new ca3();

    /* JADX INFO: renamed from: b */
    public static final String f3547b;

    /* JADX INFO: renamed from: a */
    public final C1545hu f3548a;

    static {
        String str = File.separator;
        str.getClass();
        f3547b = str;
    }

    public da3(C1545hu c1545hu) {
        c1545hu.getClass();
        this.f3548a = c1545hu;
    }

    /* JADX INFO: renamed from: a */
    public final ArrayList m2943a() {
        ArrayList arrayList = new ArrayList();
        int iM1721a = AbstractC0500c.m1721a(this);
        C1545hu c1545hu = this.f3548a;
        if (iM1721a == -1) {
            iM1721a = 0;
        } else if (iM1721a < c1545hu.mo3213d() && c1545hu.mo3217i(iM1721a) == 92) {
            iM1721a++;
        }
        int iMo3213d = c1545hu.mo3213d();
        int i = iM1721a;
        while (iM1721a < iMo3213d) {
            if (c1545hu.mo3217i(iM1721a) == 47 || c1545hu.mo3217i(iM1721a) == 92) {
                arrayList.add(c1545hu.mo3222o(i, iM1721a));
                i = iM1721a + 1;
            }
            iM1721a++;
        }
        if (i < c1545hu.mo3213d()) {
            arrayList.add(c1545hu.mo3222o(i, c1545hu.mo3213d()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public final da3 m2944b() {
        C1545hu c1545hu = AbstractC0500c.f1917d;
        C1545hu c1545hu2 = this.f3548a;
        if (nz1.m7903b(c1545hu2, c1545hu)) {
            return null;
        }
        C1545hu c1545hu3 = AbstractC0500c.f1914a;
        if (nz1.m7903b(c1545hu2, c1545hu3)) {
            return null;
        }
        C1545hu c1545hu4 = AbstractC0500c.f1915b;
        if (nz1.m7903b(c1545hu2, c1545hu4)) {
            return null;
        }
        C1545hu c1545hu5 = AbstractC0500c.f1918e;
        c1545hu2.getClass();
        c1545hu5.getClass();
        int iMo3213d = c1545hu2.mo3213d();
        byte[] bArr = c1545hu5.f6800a;
        if (c1545hu2.mo3219l(iMo3213d - bArr.length, c1545hu5, bArr.length) && (c1545hu2.mo3213d() == 2 || c1545hu2.mo3219l(c1545hu2.mo3213d() - 3, c1545hu3, 1) || c1545hu2.mo3219l(c1545hu2.mo3213d() - 3, c1545hu4, 1))) {
            return null;
        }
        int iM4562k = C1545hu.m4562k(c1545hu2, c1545hu3);
        if (iM4562k == -1) {
            iM4562k = C1545hu.m4562k(c1545hu2, c1545hu4);
        }
        if (iM4562k == 2 && m2947e() != null) {
            if (c1545hu2.mo3213d() == 3) {
                return null;
            }
            return new da3(C1545hu.m4563p(c1545hu2, 0, 3, 1));
        }
        if (iM4562k == 1) {
            c1545hu4.getClass();
            if (c1545hu2.mo3219l(0, c1545hu4, c1545hu4.mo3213d())) {
                return null;
            }
        }
        if (iM4562k != -1 || m2947e() == null) {
            if (iM4562k == -1) {
                return new da3(c1545hu);
            }
            return iM4562k == 0 ? new da3(C1545hu.m4563p(c1545hu2, 0, 1, 1)) : new da3(C1545hu.m4563p(c1545hu2, 0, iM4562k, 1));
        }
        if (c1545hu2.mo3213d() == 2) {
            return null;
        }
        return new da3(C1545hu.m4563p(c1545hu2, 0, 2, 1));
    }

    /* JADX INFO: renamed from: c */
    public final da3 m2945c(da3 da3Var) {
        da3Var.getClass();
        C1545hu c1545hu = da3Var.f3548a;
        int iM1721a = AbstractC0500c.m1721a(this);
        C1545hu c1545hu2 = this.f3548a;
        da3 da3Var2 = iM1721a == -1 ? null : new da3(c1545hu2.mo3222o(0, iM1721a));
        int iM1721a2 = AbstractC0500c.m1721a(da3Var);
        if (!nz1.m7903b(da3Var2, iM1721a2 != -1 ? new da3(c1545hu.mo3222o(0, iM1721a2)) : null)) {
            throw new IllegalArgumentException(("Paths of different roots cannot be relative to each other: " + this + " and " + da3Var).toString());
        }
        ArrayList arrayListM2943a = m2943a();
        ArrayList arrayListM2943a2 = da3Var.m2943a();
        int iMin = Math.min(arrayListM2943a.size(), arrayListM2943a2.size());
        int i = 0;
        while (i < iMin && nz1.m7903b(arrayListM2943a.get(i), arrayListM2943a2.get(i))) {
            i++;
        }
        if (i == iMin && c1545hu2.mo3213d() == c1545hu.mo3213d()) {
            Companion.getClass();
            return ca3.m1890a(".");
        }
        if (arrayListM2943a2.subList(i, arrayListM2943a2.size()).indexOf(AbstractC0500c.f1918e) != -1) {
            throw new IllegalArgumentException(("Impossible relative path to resolve: " + this + " and " + da3Var).toString());
        }
        if (nz1.m7903b(c1545hu, AbstractC0500c.f1917d)) {
            return this;
        }
        C2714qs c2714qs = new C2714qs();
        C1545hu c1545huM1723c = AbstractC0500c.m1723c(da3Var);
        if (c1545huM1723c == null && (c1545huM1723c = AbstractC0500c.m1723c(this)) == null) {
            c1545huM1723c = AbstractC0500c.m1726f(f3547b);
        }
        int size = arrayListM2943a2.size();
        for (int i2 = i; i2 < size; i2++) {
            c2714qs.m9336b0(AbstractC0500c.f1918e);
            c2714qs.m9336b0(c1545huM1723c);
        }
        int size2 = arrayListM2943a.size();
        while (i < size2) {
            c2714qs.m9336b0((C1545hu) arrayListM2943a.get(i));
            c2714qs.m9336b0(c1545huM1723c);
            i++;
        }
        return AbstractC0500c.m1724d(c2714qs, false);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        da3 da3Var = (da3) obj;
        da3Var.getClass();
        return this.f3548a.compareTo(da3Var.f3548a);
    }

    /* JADX INFO: renamed from: d */
    public final da3 m2946d(String str) {
        str.getClass();
        C2714qs c2714qs = new C2714qs();
        c2714qs.m9342h0(str);
        return AbstractC0500c.m1722b(this, AbstractC0500c.m1724d(c2714qs, false), false);
    }

    /* JADX INFO: renamed from: e */
    public final Character m2947e() {
        C1545hu c1545hu = AbstractC0500c.f1914a;
        C1545hu c1545hu2 = this.f3548a;
        if (C1545hu.m4561g(c1545hu2, c1545hu) != -1 || c1545hu2.mo3213d() < 2 || c1545hu2.mo3217i(1) != 58) {
            return null;
        }
        char cMo3217i = (char) c1545hu2.mo3217i(0);
        if (('a' > cMo3217i || cMo3217i >= '{') && ('A' > cMo3217i || cMo3217i >= '[')) {
            return null;
        }
        return Character.valueOf(cMo3217i);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof da3) && nz1.m7903b(((da3) obj).f3548a, this.f3548a);
    }

    public final int hashCode() {
        return this.f3548a.hashCode();
    }

    public final File toFile() {
        return new File(this.f3548a.m4565s());
    }

    public final String toString() {
        return this.f3548a.m4565s();
    }
}
