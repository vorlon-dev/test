package p000;

import android.text.InputFilter;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class dr0 extends pd6 {

    /* JADX INFO: renamed from: k */
    public final cr0 f3870k;

    public dr0(TextView textView) {
        this.f3870k = new cr0(textView);
    }

    @Override // p000.pd6
    /* JADX INFO: renamed from: N */
    public final void mo2763N(boolean z) {
        if (qq0.f14319k != null) {
            this.f3870k.mo2763N(z);
        }
    }

    @Override // p000.pd6
    /* JADX INFO: renamed from: Q */
    public final void mo2764Q(boolean z) {
        boolean z2 = qq0.f14319k != null;
        cr0 cr0Var = this.f3870k;
        if (z2) {
            cr0Var.mo2764Q(z);
        } else {
            cr0Var.f3216m = z;
        }
    }

    @Override // p000.pd6
    /* JADX INFO: renamed from: v */
    public final InputFilter[] mo2766v(InputFilter[] inputFilterArr) {
        return !(qq0.f14319k != null) ? inputFilterArr : this.f3870k.mo2766v(inputFilterArr);
    }
}
