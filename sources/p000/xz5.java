package p000;

import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class xz5 implements gl5 {

    /* JADX INFO: renamed from: a */
    public final gl5 f19296a;

    /* JADX INFO: renamed from: b */
    public final byte[] f19297b;

    public xz5(gl5 gl5Var, byte[] bArr) {
        this.f19296a = gl5Var;
        this.f19297b = bArr;
    }

    @Override // p000.gl5
    /* JADX INFO: renamed from: a */
    public final byte[] mo3267a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArr3 = this.f19297b;
        int length = bArr3.length;
        gl5 gl5Var = this.f19296a;
        if (length == 0) {
            return gl5Var.mo3267a(bArr, null);
        }
        if (m56.m7388b(bArr3, bArr)) {
            return gl5Var.mo3267a(Arrays.copyOfRange(bArr, bArr3.length, bArr.length), null);
        }
        nl5.m7797e("Invalid ciphertext (output prefix mismatch)");
        return null;
    }
}
