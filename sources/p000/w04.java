package p000;

import android.graphics.Matrix;
import android.graphics.Path;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class w04 {

    /* JADX INFO: renamed from: a */
    public float f18005a;

    /* JADX INFO: renamed from: b */
    public float f18006b;

    /* JADX INFO: renamed from: c */
    public float f18007c;

    /* JADX INFO: renamed from: d */
    public float f18008d;

    /* JADX INFO: renamed from: e */
    public float f18009e;

    /* JADX INFO: renamed from: f */
    public final ArrayList f18010f = new ArrayList();

    /* JADX INFO: renamed from: g */
    public final ArrayList f18011g = new ArrayList();

    public w04() {
        m10795d(0.0f, 270.0f, 0.0f);
    }

    /* JADX INFO: renamed from: a */
    public final void m10792a(float f) {
        float f2 = this.f18008d;
        if (f2 == f) {
            return;
        }
        float f3 = ((f - f2) + 360.0f) % 360.0f;
        if (f3 > 180.0f) {
            return;
        }
        float f4 = this.f18006b;
        float f5 = this.f18007c;
        s04 s04Var = new s04(f4, f5, f4, f5);
        s04Var.f15115f = this.f18008d;
        s04Var.f15116g = f3;
        this.f18011g.add(new q04(s04Var));
        this.f18008d = f;
    }

    /* JADX INFO: renamed from: b */
    public final void m10793b(Matrix matrix, Path path) {
        ArrayList arrayList = this.f18010f;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((u04) arrayList.get(i)).mo9710a(matrix, path);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m10794c(float f, float f2) {
        t04 t04Var = new t04();
        t04Var.f15787b = f;
        t04Var.f15788c = f2;
        this.f18010f.add(t04Var);
        r04 r04Var = new r04(t04Var, this.f18006b, this.f18007c);
        float fM9434b = r04Var.m9434b() + 270.0f;
        float fM9434b2 = r04Var.m9434b() + 270.0f;
        m10792a(fM9434b);
        this.f18011g.add(r04Var);
        this.f18008d = fM9434b2;
        this.f18006b = f;
        this.f18007c = f2;
    }

    /* JADX INFO: renamed from: d */
    public final void m10795d(float f, float f2, float f3) {
        this.f18005a = f;
        this.f18006b = 0.0f;
        this.f18007c = f;
        this.f18008d = f2;
        this.f18009e = (f2 + f3) % 360.0f;
        this.f18010f.clear();
        this.f18011g.clear();
    }
}
