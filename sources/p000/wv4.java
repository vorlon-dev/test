package p000;

import android.view.DisplayCutout;
import android.view.WindowInsets;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class wv4 extends vv4 {
    public wv4(fw4 fw4Var, WindowInsets windowInsets) {
        super(fw4Var, windowInsets);
    }

    @Override // p000.cw4
    /* JADX INFO: renamed from: a */
    public fw4 mo2804a() {
        return fw4.m3969c(this.f17283c.consumeDisplayCutout(), null);
    }

    @Override // p000.uv4, p000.cw4
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wv4)) {
            return false;
        }
        wv4 wv4Var = (wv4) obj;
        return Objects.equals(this.f17283c, wv4Var.f17283c) && Objects.equals(this.f17287g, wv4Var.f17287g) && uv4.m10507L(this.f17288h, wv4Var.f17288h);
    }

    @Override // p000.cw4
    /* JADX INFO: renamed from: g */
    public kn0 mo2808g() {
        DisplayCutout displayCutout = this.f17283c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new kn0(displayCutout);
    }

    @Override // p000.cw4
    public int hashCode() {
        return this.f17283c.hashCode();
    }
}
