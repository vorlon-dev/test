package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class xq4 extends wq4 {

    /* JADX INFO: renamed from: a */
    public ea3[] f19124a;

    /* JADX INFO: renamed from: b */
    public String f19125b;

    /* JADX INFO: renamed from: c */
    public int f19126c;

    public xq4(xq4 xq4Var) {
        this.f19124a = null;
        this.f19126c = 0;
        this.f19125b = xq4Var.f19125b;
        ea3[] ea3VarArr = xq4Var.f19124a;
        ea3[] ea3VarArr2 = new ea3[ea3VarArr.length];
        for (int i = 0; i < ea3VarArr.length; i++) {
            ea3VarArr2[i] = new ea3(ea3VarArr[i]);
        }
        this.f19124a = ea3VarArr2;
    }

    public ea3[] getPathData() {
        return this.f19124a;
    }

    public String getPathName() {
        return this.f19125b;
    }

    public void setPathData(ea3[] ea3VarArr) {
        ea3[] ea3VarArr2 = this.f19124a;
        if (ea3VarArr2 != null && ea3VarArr != null && ea3VarArr2.length == ea3VarArr.length) {
            int i = 0;
            while (true) {
                if (i >= ea3VarArr2.length) {
                    ea3[] ea3VarArr3 = this.f19124a;
                    for (int i2 = 0; i2 < ea3VarArr.length; i2++) {
                        ea3VarArr3[i2].f4177a = ea3VarArr[i2].f4177a;
                        int i3 = 0;
                        while (true) {
                            float[] fArr = ea3VarArr[i2].f4178b;
                            if (i3 < fArr.length) {
                                ea3VarArr3[i2].f4178b[i3] = fArr[i3];
                                i3++;
                            }
                        }
                    }
                    return;
                }
                ea3 ea3Var = ea3VarArr2[i];
                char c = ea3Var.f4177a;
                ea3 ea3Var2 = ea3VarArr[i];
                if (c != ea3Var2.f4177a || ea3Var.f4178b.length != ea3Var2.f4178b.length) {
                    break;
                } else {
                    i++;
                }
            }
        }
        ea3[] ea3VarArr4 = new ea3[ea3VarArr.length];
        for (int i4 = 0; i4 < ea3VarArr.length; i4++) {
            ea3VarArr4[i4] = new ea3(ea3VarArr[i4]);
        }
        this.f19124a = ea3VarArr4;
    }

    public xq4() {
        this.f19124a = null;
        this.f19126c = 0;
    }
}
