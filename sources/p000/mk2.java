package p000;

import java.io.OutputStream;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class mk2 extends OutputStream {

    /* JADX INFO: renamed from: a */
    public final ArrayList f10666a = new ArrayList();

    /* JADX INFO: renamed from: b */
    public s23 f10667b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ok2 f10668c;

    public mk2(ok2 ok2Var) {
        this.f10668c = ok2Var;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) {
        jg1 jg1Var = this.f10668c.f11897w;
        s23 s23Var = this.f10667b;
        ArrayList arrayList = this.f10666a;
        if (s23Var == null) {
            jg1Var.getClass();
            s23 s23VarM6494g = jg1.m6494g(i2);
            this.f10667b = s23VarM6494g;
            arrayList.add(s23VarM6494g);
        }
        while (i2 > 0) {
            int iMin = Math.min(i2, this.f10667b.f15141b);
            s23 s23Var2 = this.f10667b;
            if (iMin == 0) {
                int iMax = Math.max(i2, s23Var2.f15142c * 2);
                jg1Var.getClass();
                s23 s23VarM6494g2 = jg1.m6494g(iMax);
                this.f10667b = s23VarM6494g2;
                arrayList.add(s23VarM6494g2);
            } else {
                s23Var2.m9729a(bArr, i, iMin);
                i += iMin;
                i2 -= iMin;
            }
        }
    }

    @Override // java.io.OutputStream
    public final void write(int i) {
        s23 s23Var = this.f10667b;
        if (s23Var != null && s23Var.f15141b > 0) {
            s23Var.f15140a.m9337c0((byte) i);
            s23Var.f15141b--;
            s23Var.f15142c++;
            return;
        }
        write(new byte[]{(byte) i}, 0, 1);
    }
}
