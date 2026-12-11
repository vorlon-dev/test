package p000;

import java.util.Locale;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ry3 {

    /* JADX INFO: renamed from: a */
    public final ue4 f15078a;

    /* JADX INFO: renamed from: b */
    public final kq4 f15079b;

    public ry3(ue4 ue4Var, kq4 kq4Var) {
        ue4Var.getClass();
        kq4Var.getClass();
        this.f15078a = ue4Var;
        this.f15079b = kq4Var;
    }

    /* JADX INFO: renamed from: a */
    public final iy3 m9709a(iy3 iy3Var) {
        String str;
        this.f15079b.getClass();
        UUID uuidRandomUUID = UUID.randomUUID();
        uuidRandomUUID.getClass();
        String string = uuidRandomUUID.toString();
        string.getClass();
        String lowerCase = v74.m10603Q0(string, "-", "").toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        String str2 = (iy3Var == null || (str = iy3Var.f7634b) == null) ? lowerCase : str;
        int i = iy3Var != null ? iy3Var.f7635c + 1 : 0;
        this.f15078a.getClass();
        return new iy3(lowerCase, str2, i, ue4.m10375a().f16063b);
    }
}
