package p000;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.Transformation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class z61 extends AnimationSet implements Runnable {

    /* JADX INFO: renamed from: a */
    public final ViewGroup f20359a;

    /* JADX INFO: renamed from: b */
    public final View f20360b;

    /* JADX INFO: renamed from: c */
    public boolean f20361c;

    /* JADX INFO: renamed from: d */
    public boolean f20362d;

    /* JADX INFO: renamed from: e */
    public boolean f20363e;

    public z61(Animation animation, ViewGroup viewGroup, View view) {
        super(false);
        this.f20363e = true;
        this.f20359a = viewGroup;
        this.f20360b = view;
        addAnimation(animation);
        viewGroup.post(this);
    }

    @Override // android.view.animation.AnimationSet, android.view.animation.Animation
    public final boolean getTransformation(long j, Transformation transformation) {
        this.f20363e = true;
        if (this.f20361c) {
            return !this.f20362d;
        }
        if (!super.getTransformation(j, transformation)) {
            this.f20361c = true;
            l33.m7072a(this.f20359a, this);
        }
        return true;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z = this.f20361c;
        ViewGroup viewGroup = this.f20359a;
        if (z || !this.f20363e) {
            viewGroup.endViewTransition(this.f20360b);
            this.f20362d = true;
        } else {
            this.f20363e = false;
            viewGroup.post(this);
        }
    }

    @Override // android.view.animation.Animation
    public final boolean getTransformation(long j, Transformation transformation, float f) {
        this.f20363e = true;
        if (this.f20361c) {
            return !this.f20362d;
        }
        if (!super.getTransformation(j, transformation, f)) {
            this.f20361c = true;
            l33.m7072a(this.f20359a, this);
        }
        return true;
    }
}
