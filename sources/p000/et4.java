package p000;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class et4 extends gk5 {

    /* JADX INFO: renamed from: o */
    public static boolean f4580o = true;

    /* JADX INFO: renamed from: T */
    public float mo3448T(View view) {
        if (f4580o) {
            try {
                return view.getTransitionAlpha();
            } catch (NoSuchMethodError unused) {
                f4580o = false;
            }
        }
        return view.getAlpha();
    }

    /* JADX INFO: renamed from: U */
    public void mo3449U(View view, float f) {
        if (f4580o) {
            try {
                view.setTransitionAlpha(f);
                return;
            } catch (NoSuchMethodError unused) {
                f4580o = false;
            }
        }
        view.setAlpha(f);
    }
}
