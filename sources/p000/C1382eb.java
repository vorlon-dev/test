package p000;

import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.TextView;

/* JADX INFO: renamed from: eb */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C1382eb {

    /* JADX INFO: renamed from: a */
    public final TextView f4210a;

    /* JADX INFO: renamed from: b */
    public final kd1 f4211b;

    public C1382eb(TextView textView) {
        this.f4210a = textView;
        this.f4211b = new kd1(textView);
    }

    /* JADX INFO: renamed from: a */
    public final void m3347a(AttributeSet attributeSet, int i) {
        TypedArray typedArrayObtainStyledAttributes = this.f4210a.getContext().obtainStyledAttributes(attributeSet, hk3.f6666i, i, 0);
        try {
            boolean z = typedArrayObtainStyledAttributes.hasValue(14) ? typedArrayObtainStyledAttributes.getBoolean(14, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            m3349c(z);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m3348b(boolean z) {
        ((pd6) this.f4211b.f9110b).mo2763N(z);
    }

    /* JADX INFO: renamed from: c */
    public final void m3349c(boolean z) {
        ((pd6) this.f4211b.f9110b).mo2764Q(z);
    }
}
