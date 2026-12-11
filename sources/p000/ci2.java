package p000;

import android.content.res.ColorStateList;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ci2 extends Drawable.ConstantState {

    /* JADX INFO: renamed from: a */
    public m04 f2272a;

    /* JADX INFO: renamed from: b */
    public kq0 f2273b;

    /* JADX INFO: renamed from: c */
    public ColorStateList f2274c;

    /* JADX INFO: renamed from: d */
    public ColorStateList f2275d;

    /* JADX INFO: renamed from: e */
    public ColorStateList f2276e;

    /* JADX INFO: renamed from: f */
    public PorterDuff.Mode f2277f;

    /* JADX INFO: renamed from: g */
    public Rect f2278g;

    /* JADX INFO: renamed from: h */
    public float f2279h;

    /* JADX INFO: renamed from: i */
    public float f2280i;

    /* JADX INFO: renamed from: j */
    public float f2281j;

    /* JADX INFO: renamed from: k */
    public int f2282k;

    /* JADX INFO: renamed from: l */
    public float f2283l;

    /* JADX INFO: renamed from: m */
    public float f2284m;

    /* JADX INFO: renamed from: n */
    public int f2285n;

    /* JADX INFO: renamed from: o */
    public int f2286o;

    /* JADX INFO: renamed from: p */
    public Paint.Style f2287p;

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        di2 di2Var = new di2(this);
        di2Var.f3722e = true;
        return di2Var;
    }
}
