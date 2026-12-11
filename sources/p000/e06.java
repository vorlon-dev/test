package p000;

import java.security.GeneralSecurityException;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class e06 implements gl5 {

    /* JADX INFO: renamed from: a */
    public final o46 f4017a;

    public e06(o46 o46Var) {
        this.f4017a = o46Var;
    }

    @Override // p000.gl5
    /* JADX INFO: renamed from: a */
    public final byte[] mo3267a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        Iterator it = this.f4017a.m7960a(bArr).iterator();
        while (it.hasNext()) {
            try {
                return ((g06) it.next()).f5489a.mo3267a(bArr, null);
            } catch (GeneralSecurityException unused) {
            }
        }
        nl5.m7797e("decryption failed");
        return null;
    }
}
