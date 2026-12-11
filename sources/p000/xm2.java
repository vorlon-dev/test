package p000;

import java.net.SocketAddress;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class xm2 {

    /* JADX INFO: renamed from: a */
    public final String[] f19059a;

    /* JADX INFO: renamed from: b */
    public final int f19060b;

    public xm2(ls0 ls0Var) {
        jd1.m6448t(ls0Var, "eag");
        List list = ls0Var.f10154a;
        this.f19059a = new String[list.size()];
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            this.f19059a[i] = ((SocketAddress) it.next()).toString();
            i++;
        }
        Arrays.sort(this.f19059a);
        this.f19060b = Arrays.hashCode(this.f19059a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof xm2)) {
            return false;
        }
        xm2 xm2Var = (xm2) obj;
        if (xm2Var.f19060b == this.f19060b) {
            String[] strArr = xm2Var.f19059a;
            int length = strArr.length;
            String[] strArr2 = this.f19059a;
            if (length == strArr2.length) {
                return Arrays.equals(strArr, strArr2);
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f19060b;
    }

    public final String toString() {
        return Arrays.toString(this.f19059a);
    }
}
