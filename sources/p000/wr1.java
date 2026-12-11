package p000;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class wr1 extends zq1 {
    @Override // p000.ar1
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public wr1 mo1211a(Object obj) {
        obj.getClass();
        m12027c(obj);
        return this;
    }

    /* JADX INFO: renamed from: h */
    public xr1 mo11059h() {
        int i = this.f20678b;
        if (i == 0) {
            int i2 = xr1.f19133c;
            return bn3.f1643y;
        }
        Object[] objArr = this.f20677a;
        if (i != 1) {
            xr1 xr1VarM11375i = xr1.m11375i(i, objArr);
            this.f20678b = xr1VarM11375i.size();
            this.f20679c = true;
            return xr1VarM11375i;
        }
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        int i3 = xr1.f19133c;
        return new s34(obj);
    }
}
