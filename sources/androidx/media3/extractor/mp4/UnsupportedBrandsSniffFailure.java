package androidx.media3.extractor.mp4;

import androidx.media3.common.util.Util;
import androidx.media3.extractor.SniffFailure;
import java.util.ArrayList;
import java.util.Arrays;
import p000.dr1;
import p000.jd1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class UnsupportedBrandsSniffFailure implements SniffFailure {
    public final dr1 compatibleBrands;
    public final int majorBrand;

    public UnsupportedBrandsSniffFailure(int i, int[] iArr) {
        dr1 dr1Var;
        this.majorBrand = i;
        if (iArr != null) {
            dr1 dr1Var2 = dr1.f3871c;
            dr1Var = iArr.length == 0 ? dr1.f3871c : new dr1(Arrays.copyOf(iArr, iArr.length));
        } else {
            dr1Var = dr1.f3871c;
        }
        this.compatibleBrands = dr1Var;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList(this.compatibleBrands.f3873b);
        int i = 0;
        while (true) {
            dr1 dr1Var = this.compatibleBrands;
            int i2 = dr1Var.f3873b;
            if (i >= i2) {
                return "UnsupportedBrands{major=" + Util.toFourccString(this.majorBrand) + ", compatible=" + arrayList + "}";
            }
            jd1.m6446r(i, i2);
            arrayList.add(Util.toFourccString(dr1Var.f3872a[i]));
            i++;
        }
    }
}
