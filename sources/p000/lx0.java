package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class lx0 extends o52 implements l91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ qx0 f10238a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lx0(qx0 qx0Var) {
        super(0);
        this.f10238a = qx0Var;
    }

    @Override // p000.l91
    public final Object invoke() {
        Map map = this.f10238a.f14432b;
        List listM10515b = uw0.m10515b();
        ArrayList arrayList = new ArrayList();
        Iterator it = ((AbstractC1340e1) listM10515b).iterator();
        while (true) {
            C0455b1 c0455b1 = (C0455b1) it;
            if (!c0455b1.hasNext()) {
                return arrayList;
            }
            uw0 uw0Var = (uw0) c0455b1.next();
            String strM10517c = nz1.m7903b(map.get(uw0Var), Boolean.TRUE) ? uw0Var.m10517c() : null;
            if (strM10517c != null) {
                arrayList.add(strM10517c);
            }
        }
    }
}
