package p000;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: renamed from: ez */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1408ez {

    /* JADX INFO: renamed from: a */
    public final String f4681a;

    /* JADX INFO: renamed from: b */
    public List f4682b = mr0.f10746a;

    /* JADX INFO: renamed from: c */
    public final ArrayList f4683c = new ArrayList();

    /* JADX INFO: renamed from: d */
    public final HashSet f4684d = new HashSet();

    /* JADX INFO: renamed from: e */
    public final ArrayList f4685e = new ArrayList();

    /* JADX INFO: renamed from: f */
    public final ArrayList f4686f = new ArrayList();

    /* JADX INFO: renamed from: g */
    public final ArrayList f4687g = new ArrayList();

    public C1408ez(String str) {
        this.f4681a = str;
    }

    /* JADX INFO: renamed from: a */
    public static void m3484a(C1408ez c1408ez, String str, ww3 ww3Var) {
        c1408ez.getClass();
        str.getClass();
        ww3Var.getClass();
        if (!c1408ez.f4684d.add(str)) {
            StringBuilder sbM7642r = n32.m7642r("Element with name '", str, "' is already registered in ");
            sbM7642r.append(c1408ez.f4681a);
            throw new IllegalArgumentException(sbM7642r.toString().toString());
        }
        c1408ez.f4683c.add(str);
        c1408ez.f4685e.add(ww3Var);
        c1408ez.f4686f.add(mr0.f10746a);
        c1408ez.f4687g.add(false);
    }
}
