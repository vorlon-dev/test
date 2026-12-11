package p000;

import android.graphics.Canvas;
import android.graphics.Matrix;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class p04 extends v04 {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ArrayList f13049c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Matrix f13050d;

    public p04(ArrayList arrayList, Matrix matrix) {
        this.f13049c = arrayList;
        this.f13050d = matrix;
    }

    @Override // p000.v04
    /* JADX INFO: renamed from: a */
    public final void mo8715a(Matrix matrix, k04 k04Var, int i, Canvas canvas) {
        Iterator it = this.f13049c.iterator();
        while (it.hasNext()) {
            ((v04) it.next()).mo8715a(this.f13050d, k04Var, i, canvas);
        }
    }
}
