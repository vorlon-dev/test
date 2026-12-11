package p000;

import android.text.TextUtils;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class rr4 extends sg2 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f14972e;

    public rr4(int i, Class cls, int i2, int i3, int i4) {
        this.f14972e = i4;
        this.f15433a = i;
        this.f15436d = cls;
        this.f15435c = i2;
        this.f15434b = i3;
    }

    @Override // p000.sg2
    /* JADX INFO: renamed from: c */
    public final Object mo9634c(View view) {
        switch (this.f14972e) {
            case 0:
                return Boolean.valueOf(xr4.m11384c(view));
            case 1:
                return xr4.m11382a(view);
            default:
                return Boolean.valueOf(xr4.m11383b(view));
        }
    }

    @Override // p000.sg2
    /* JADX INFO: renamed from: d */
    public final void mo9635d(View view, Object obj) {
        switch (this.f14972e) {
            case 0:
                xr4.m11387f(view, ((Boolean) obj).booleanValue());
                break;
            case 1:
                xr4.m11386e(view, (CharSequence) obj);
                break;
            default:
                xr4.m11385d(view, ((Boolean) obj).booleanValue());
                break;
        }
    }

    @Override // p000.sg2
    /* JADX INFO: renamed from: g */
    public final boolean mo9636g(Object obj, Object obj2) {
        switch (this.f14972e) {
            case 0:
                Boolean bool = (Boolean) obj;
                Boolean bool2 = (Boolean) obj2;
                return !((bool != null && bool.booleanValue()) == (bool2 != null && bool2.booleanValue()));
            case 1:
                return !TextUtils.equals((CharSequence) obj, (CharSequence) obj2);
            default:
                Boolean bool3 = (Boolean) obj;
                Boolean bool4 = (Boolean) obj2;
                return !((bool3 != null && bool3.booleanValue()) == (bool4 != null && bool4.booleanValue()));
        }
    }
}
