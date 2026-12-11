package p000;

import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class cq5 implements yk5 {

    /* JADX INFO: renamed from: d */
    public static final byte[] f3209d = new byte[0];

    /* JADX INFO: renamed from: e */
    public static final Set f3210e;

    /* JADX INFO: renamed from: a */
    public final String f3211a;

    /* JADX INFO: renamed from: b */
    public final um5 f3212b;

    /* JADX INFO: renamed from: c */
    public final yk5 f3213c;

    static {
        HashSet hashSet = new HashSet();
        hashSet.add("type.googleapis.com/google.crypto.tink.AesGcmKey");
        hashSet.add("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key");
        hashSet.add("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key");
        hashSet.add("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey");
        hashSet.add("type.googleapis.com/google.crypto.tink.AesGcmSivKey");
        hashSet.add("type.googleapis.com/google.crypto.tink.AesEaxKey");
        f3210e = Collections.unmodifiableSet(hashSet);
    }

    public cq5(od6 od6Var, yk5 yk5Var) {
        if (!f3210e.contains(od6Var.m8045C())) {
            C0522cg.m1952l(n32.m7633i("Unsupported DEK key type: ", od6Var.m8045C(), ". Only Tink AEAD key types are supported."));
            throw null;
        }
        this.f3211a = od6Var.m8045C();
        md6 md6VarM8037u = od6.m8037u(od6Var);
        md6VarM8037u.m7471i(4);
        this.f3212b = jd1.m6432i0(((od6) md6VarM8037u.m6825d()).m9843c());
        this.f3213c = yk5Var;
    }

    @Override // p000.yk5
    /* JADX INFO: renamed from: a */
    public final byte[] mo1339a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        try {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            int i = byteBufferWrap.getInt();
            if (i <= 0 || i > 4096 || i > bArr.length - 4) {
                throw new GeneralSecurityException("length of encrypted DEK too large");
            }
            byte[] bArr3 = new byte[i];
            byteBufferWrap.get(bArr3, 0, i);
            byte[] bArr4 = new byte[byteBufferWrap.remaining()];
            byteBufferWrap.get(bArr4, 0, byteBufferWrap.remaining());
            byte[] bArrMo1339a = this.f3213c.mo1339a(bArr3, f3209d);
            String str = this.f3211a;
            try {
                ah5 ah5Var = xg5.f18961b;
                return ((yk5) a46.f83b.m169a(((i56) y36.f19368b.f19369a.get()).mo1586d(w92.m10899i(str, xg5.m11293e(bArrMo1339a, 0, bArrMo1339a.length), zm5.f20635d, xm5.f19067e, null)), yk5.class)).mo1339a(bArr4, bArr2);
            } catch (NegativeArraySizeException e) {
                e = e;
                throw new GeneralSecurityException("invalid ciphertext", e);
            } catch (BufferUnderflowException e2) {
                e = e2;
                throw new GeneralSecurityException("invalid ciphertext", e);
            }
        } catch (IndexOutOfBoundsException | NegativeArraySizeException | BufferUnderflowException e3) {
            e = e3;
        }
    }

    @Override // p000.yk5
    /* JADX INFO: renamed from: b */
    public final byte[] mo1340b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        dc0 dc0VarM8731a = p36.f13117b.m8731a(this.f3212b, null);
        byte[] bArrMo1340b = this.f3213c.mo1340b(((xg5) ((i56) y36.f19368b.f19369a.get()).mo1585b(dc0VarM8731a).f18166c).m11296m(), f3209d);
        if (bArrMo1340b.length <= 4096) {
            byte[] bArrMo1340b2 = ((yk5) a46.f83b.m169a(dc0VarM8731a, yk5.class)).mo1340b(bArr, bArr2);
            return ByteBuffer.allocate(bArrMo1340b.length + 4 + bArrMo1340b2.length).putInt(bArrMo1340b.length).put(bArrMo1340b).put(bArrMo1340b2).array();
        }
        nl5.m7797e("length of encrypted DEK too large");
        return null;
    }
}
