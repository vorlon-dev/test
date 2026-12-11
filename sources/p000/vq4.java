package p000;

import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class vq4 extends wq4 {

    /* JADX INFO: renamed from: a */
    public final Matrix f17824a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f17825b;

    /* JADX INFO: renamed from: c */
    public float f17826c;

    /* JADX INFO: renamed from: d */
    public float f17827d;

    /* JADX INFO: renamed from: e */
    public float f17828e;

    /* JADX INFO: renamed from: f */
    public float f17829f;

    /* JADX INFO: renamed from: g */
    public float f17830g;

    /* JADX INFO: renamed from: h */
    public float f17831h;

    /* JADX INFO: renamed from: i */
    public float f17832i;

    /* JADX INFO: renamed from: j */
    public final Matrix f17833j;

    /* JADX INFO: renamed from: k */
    public String f17834k;

    public vq4(vq4 vq4Var, C1478ge c1478ge) {
        xq4 tq4Var;
        this.f17824a = new Matrix();
        this.f17825b = new ArrayList();
        this.f17826c = 0.0f;
        this.f17827d = 0.0f;
        this.f17828e = 0.0f;
        this.f17829f = 1.0f;
        this.f17830g = 1.0f;
        this.f17831h = 0.0f;
        this.f17832i = 0.0f;
        Matrix matrix = new Matrix();
        this.f17833j = matrix;
        this.f17834k = null;
        this.f17826c = vq4Var.f17826c;
        this.f17827d = vq4Var.f17827d;
        this.f17828e = vq4Var.f17828e;
        this.f17829f = vq4Var.f17829f;
        this.f17830g = vq4Var.f17830g;
        this.f17831h = vq4Var.f17831h;
        this.f17832i = vq4Var.f17832i;
        String str = vq4Var.f17834k;
        this.f17834k = str;
        if (str != null) {
            c1478ge.put(str, this);
        }
        matrix.set(vq4Var.f17833j);
        ArrayList arrayList = vq4Var.f17825b;
        for (int i = 0; i < arrayList.size(); i++) {
            Object obj = arrayList.get(i);
            if (obj instanceof vq4) {
                this.f17825b.add(new vq4((vq4) obj, c1478ge));
            } else {
                if (obj instanceof uq4) {
                    uq4 uq4Var = (uq4) obj;
                    uq4 uq4Var2 = new uq4(uq4Var);
                    uq4Var2.f17132e = 0.0f;
                    uq4Var2.f17134g = 1.0f;
                    uq4Var2.f17135h = 1.0f;
                    uq4Var2.f17136i = 0.0f;
                    uq4Var2.f17137j = 1.0f;
                    uq4Var2.f17138k = 0.0f;
                    uq4Var2.f17139l = Paint.Cap.BUTT;
                    uq4Var2.f17140m = Paint.Join.MITER;
                    uq4Var2.f17141n = 4.0f;
                    uq4Var2.f17131d = uq4Var.f17131d;
                    uq4Var2.f17132e = uq4Var.f17132e;
                    uq4Var2.f17134g = uq4Var.f17134g;
                    uq4Var2.f17133f = uq4Var.f17133f;
                    uq4Var2.f19126c = uq4Var.f19126c;
                    uq4Var2.f17135h = uq4Var.f17135h;
                    uq4Var2.f17136i = uq4Var.f17136i;
                    uq4Var2.f17137j = uq4Var.f17137j;
                    uq4Var2.f17138k = uq4Var.f17138k;
                    uq4Var2.f17139l = uq4Var.f17139l;
                    uq4Var2.f17140m = uq4Var.f17140m;
                    uq4Var2.f17141n = uq4Var.f17141n;
                    tq4Var = uq4Var2;
                } else {
                    if (!(obj instanceof tq4)) {
                        C0522cg.m1953m("Unknown object in the tree!");
                        throw null;
                    }
                    tq4Var = new tq4((tq4) obj);
                }
                this.f17825b.add(tq4Var);
                Object obj2 = tq4Var.f19125b;
                if (obj2 != null) {
                    c1478ge.put(obj2, tq4Var);
                }
            }
        }
    }

    @Override // p000.wq4
    /* JADX INFO: renamed from: a */
    public final boolean mo10419a() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.f17825b;
            if (i >= arrayList.size()) {
                return false;
            }
            if (((wq4) arrayList.get(i)).mo10419a()) {
                return true;
            }
            i++;
        }
    }

    @Override // p000.wq4
    /* JADX INFO: renamed from: b */
    public final boolean mo10420b(int[] iArr) {
        int i = 0;
        boolean zMo10420b = false;
        while (true) {
            ArrayList arrayList = this.f17825b;
            if (i >= arrayList.size()) {
                return zMo10420b;
            }
            zMo10420b |= ((wq4) arrayList.get(i)).mo10420b(iArr);
            i++;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m10712c() {
        Matrix matrix = this.f17833j;
        matrix.reset();
        matrix.postTranslate(-this.f17827d, -this.f17828e);
        matrix.postScale(this.f17829f, this.f17830g);
        matrix.postRotate(this.f17826c, 0.0f, 0.0f);
        matrix.postTranslate(this.f17831h + this.f17827d, this.f17832i + this.f17828e);
    }

    public String getGroupName() {
        return this.f17834k;
    }

    public Matrix getLocalMatrix() {
        return this.f17833j;
    }

    public float getPivotX() {
        return this.f17827d;
    }

    public float getPivotY() {
        return this.f17828e;
    }

    public float getRotation() {
        return this.f17826c;
    }

    public float getScaleX() {
        return this.f17829f;
    }

    public float getScaleY() {
        return this.f17830g;
    }

    public float getTranslateX() {
        return this.f17831h;
    }

    public float getTranslateY() {
        return this.f17832i;
    }

    public void setPivotX(float f) {
        if (f != this.f17827d) {
            this.f17827d = f;
            m10712c();
        }
    }

    public void setPivotY(float f) {
        if (f != this.f17828e) {
            this.f17828e = f;
            m10712c();
        }
    }

    public void setRotation(float f) {
        if (f != this.f17826c) {
            this.f17826c = f;
            m10712c();
        }
    }

    public void setScaleX(float f) {
        if (f != this.f17829f) {
            this.f17829f = f;
            m10712c();
        }
    }

    public void setScaleY(float f) {
        if (f != this.f17830g) {
            this.f17830g = f;
            m10712c();
        }
    }

    public void setTranslateX(float f) {
        if (f != this.f17831h) {
            this.f17831h = f;
            m10712c();
        }
    }

    public void setTranslateY(float f) {
        if (f != this.f17832i) {
            this.f17832i = f;
            m10712c();
        }
    }

    public vq4() {
        this.f17824a = new Matrix();
        this.f17825b = new ArrayList();
        this.f17826c = 0.0f;
        this.f17827d = 0.0f;
        this.f17828e = 0.0f;
        this.f17829f = 1.0f;
        this.f17830g = 1.0f;
        this.f17831h = 0.0f;
        this.f17832i = 0.0f;
        this.f17833j = new Matrix();
        this.f17834k = null;
    }
}
