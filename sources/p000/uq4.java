package p000;

import android.content.res.ColorStateList;
import android.graphics.Paint;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class uq4 extends xq4 {

    /* JADX INFO: renamed from: d */
    public C1474gb f17131d;

    /* JADX INFO: renamed from: e */
    public float f17132e;

    /* JADX INFO: renamed from: f */
    public C1474gb f17133f;

    /* JADX INFO: renamed from: g */
    public float f17134g;

    /* JADX INFO: renamed from: h */
    public float f17135h;

    /* JADX INFO: renamed from: i */
    public float f17136i;

    /* JADX INFO: renamed from: j */
    public float f17137j;

    /* JADX INFO: renamed from: k */
    public float f17138k;

    /* JADX INFO: renamed from: l */
    public Paint.Cap f17139l;

    /* JADX INFO: renamed from: m */
    public Paint.Join f17140m;

    /* JADX INFO: renamed from: n */
    public float f17141n;

    @Override // p000.wq4
    /* JADX INFO: renamed from: a */
    public final boolean mo10419a() {
        return this.f17133f.m4102g() || this.f17131d.m4102g();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003a  */
    /* JADX WARN: Code duplicated, block: B:7:0x001e  */
    @Override // p000.wq4
    /* JADX INFO: renamed from: b */
    public final boolean mo10420b(int[] iArr) {
        boolean z;
        C1474gb c1474gb = this.f17133f;
        boolean z2 = true;
        if (c1474gb.m4102g()) {
            ColorStateList colorStateList = (ColorStateList) c1474gb.f5732d;
            int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
            if (colorForState != c1474gb.f5730b) {
                c1474gb.f5730b = colorForState;
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        C1474gb c1474gb2 = this.f17131d;
        if (c1474gb2.m4102g()) {
            ColorStateList colorStateList2 = (ColorStateList) c1474gb2.f5732d;
            int colorForState2 = colorStateList2.getColorForState(iArr, colorStateList2.getDefaultColor());
            if (colorForState2 != c1474gb2.f5730b) {
                c1474gb2.f5730b = colorForState2;
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        return z | z2;
    }

    public float getFillAlpha() {
        return this.f17135h;
    }

    public int getFillColor() {
        return this.f17133f.f5730b;
    }

    public float getStrokeAlpha() {
        return this.f17134g;
    }

    public int getStrokeColor() {
        return this.f17131d.f5730b;
    }

    public float getStrokeWidth() {
        return this.f17132e;
    }

    public float getTrimPathEnd() {
        return this.f17137j;
    }

    public float getTrimPathOffset() {
        return this.f17138k;
    }

    public float getTrimPathStart() {
        return this.f17136i;
    }

    public void setFillAlpha(float f) {
        this.f17135h = f;
    }

    public void setFillColor(int i) {
        this.f17133f.f5730b = i;
    }

    public void setStrokeAlpha(float f) {
        this.f17134g = f;
    }

    public void setStrokeColor(int i) {
        this.f17131d.f5730b = i;
    }

    public void setStrokeWidth(float f) {
        this.f17132e = f;
    }

    public void setTrimPathEnd(float f) {
        this.f17137j = f;
    }

    public void setTrimPathOffset(float f) {
        this.f17138k = f;
    }

    public void setTrimPathStart(float f) {
        this.f17136i = f;
    }
}
