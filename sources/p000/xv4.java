package p000;

import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class xv4 extends wv4 {

    /* JADX INFO: renamed from: s */
    public jx1 f19223s;

    /* JADX INFO: renamed from: t */
    public jx1 f19224t;

    /* JADX INFO: renamed from: u */
    public jx1 f19225u;

    public xv4(fw4 fw4Var, WindowInsets windowInsets) {
        super(fw4Var, windowInsets);
        this.f19223s = null;
        this.f19224t = null;
        this.f19225u = null;
    }

    @Override // p000.cw4
    /* JADX INFO: renamed from: i */
    public jx1 mo2809i() {
        if (this.f19224t == null) {
            this.f19224t = jx1.m6612b(this.f17283c.getMandatorySystemGestureInsets());
        }
        return this.f19224t;
    }

    @Override // p000.cw4
    /* JADX INFO: renamed from: k */
    public jx1 mo2811k() {
        if (this.f19223s == null) {
            this.f19223s = jx1.m6612b(this.f17283c.getSystemGestureInsets());
        }
        return this.f19223s;
    }

    @Override // p000.cw4
    /* JADX INFO: renamed from: m */
    public jx1 mo2813m() {
        if (this.f19225u == null) {
            this.f19225u = jx1.m6612b(this.f17283c.getTappableElementInsets());
        }
        return this.f19225u;
    }

    @Override // p000.uv4, p000.cw4
    /* JADX INFO: renamed from: p */
    public fw4 mo2814p(int i, int i2, int i3, int i4) {
        return fw4.m3969c(this.f17283c.inset(i, i2, i3, i4), null);
    }

    @Override // p000.vv4, p000.cw4
    /* JADX INFO: renamed from: w */
    public void mo2820w(jx1 jx1Var) {
    }
}
