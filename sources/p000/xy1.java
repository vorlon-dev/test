package p000;

import java.nio.charset.Charset;
import java.util.BitSet;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class xy1 {

    /* JADX INFO: renamed from: a */
    public static final Charset f19277a = Charset.forName("US-ASCII");

    /* JADX INFO: renamed from: b */
    public static final C2752rn f19278b = fl2.f5121e;

    /* JADX INFO: renamed from: a */
    public static dl2 m11428a(String str, wy1 wy1Var) {
        boolean z = false;
        if (!str.isEmpty() && str.charAt(0) == ':') {
            z = true;
        }
        BitSet bitSet = cl2.f2350d;
        return new dl2(str, z, wy1Var);
    }
}
