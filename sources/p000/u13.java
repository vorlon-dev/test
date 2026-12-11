package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class u13 extends o52 implements l91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ t13 f16671a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ im1 f16672b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u13(t13 t13Var, im1 im1Var) {
        super(0);
        this.f16671a = t13Var;
        this.f16672b = im1Var;
    }

    @Override // p000.l91
    public final Object invoke() {
        im1 im1Var = this.f16672b;
        t13 t13Var = this.f16671a;
        t13Var.f15799g = im1Var;
        ArrayList arrayList = t13Var.f15800h;
        List listM4386b1 = h10.m4386b1(arrayList);
        arrayList.clear();
        return listM4386b1;
    }
}
