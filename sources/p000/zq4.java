package p000;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class zq4 extends Drawable.ConstantState {

    /* JADX INFO: renamed from: a */
    public int f20696a;

    /* JADX INFO: renamed from: b */
    public yq4 f20697b;

    /* JADX INFO: renamed from: c */
    public ColorStateList f20698c;

    /* JADX INFO: renamed from: d */
    public PorterDuff.Mode f20699d;

    /* JADX INFO: renamed from: e */
    public boolean f20700e;

    /* JADX INFO: renamed from: f */
    public Bitmap f20701f;

    /* JADX INFO: renamed from: g */
    public ColorStateList f20702g;

    /* JADX INFO: renamed from: h */
    public PorterDuff.Mode f20703h;

    /* JADX INFO: renamed from: i */
    public int f20704i;

    /* JADX INFO: renamed from: j */
    public boolean f20705j;

    /* JADX INFO: renamed from: k */
    public boolean f20706k;

    /* JADX INFO: renamed from: l */
    public Paint f20707l;

    @Override // android.graphics.drawable.Drawable.ConstantState
    public int getChangingConfigurations() {
        return this.f20696a;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        return new br4(this);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        return new br4(this);
    }
}
