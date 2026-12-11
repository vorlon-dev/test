package p000;

import java.security.InvalidAlgorithmParameterException;
import java.util.Arrays;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class v65 implements rm5 {

    /* JADX INFO: renamed from: e */
    public static final byte[] f17499e = {0};

    /* JADX INFO: renamed from: a */
    public final i76 f17500a;

    /* JADX INFO: renamed from: b */
    public final int f17501b;

    /* JADX INFO: renamed from: c */
    public final byte[] f17502c;

    /* JADX INFO: renamed from: d */
    public final byte[] f17503d;

    public v65(x56 x56Var) {
        d66 d66Var = x56Var.f18729j;
        this.f17500a = new u96("HMAC".concat(String.valueOf(d66Var.f3486d)), new SecretKeySpec(((e75) x56Var.f18730k.f17465b).m3329b(), "HMAC"));
        this.f17501b = d66Var.f3484b;
        this.f17502c = x56Var.f18731l.m3329b();
        if (d66Var.f3485c.equals(ll5.f10053E)) {
            this.f17503d = Arrays.copyOf(f17499e, 1);
        } else {
            this.f17503d = new byte[0];
        }
    }

    /* JADX INFO: renamed from: a */
    public final byte[] m10589a(byte[] bArr) {
        byte[] bArr2 = this.f17503d;
        int length = bArr2.length;
        int i = this.f17501b;
        i76 i76Var = this.f17500a;
        byte[] bArr3 = this.f17502c;
        return length > 0 ? vx5.m10754D(bArr3, i76Var.mo4837b(i, vx5.m10754D(bArr, bArr2))) : vx5.m10754D(bArr3, i76Var.mo4837b(i, bArr));
    }

    public v65(k56 k56Var) {
        w56 w56Var = k56Var.f8963j;
        this.f17500a = ym4.m11684Q(h76.m4442D0(f76.m3568b(w56Var.f18072a), k56Var.f8964k));
        this.f17501b = w56Var.f18073b;
        this.f17502c = k56Var.f8965l.m3329b();
        if (w56Var.f18074c.equals(qo5.f14288G)) {
            this.f17503d = Arrays.copyOf(f17499e, 1);
        } else {
            this.f17503d = new byte[0];
        }
    }

    public v65(u96 u96Var, int i) throws InvalidAlgorithmParameterException {
        this.f17500a = u96Var;
        this.f17501b = i;
        this.f17502c = new byte[0];
        this.f17503d = new byte[0];
        if (i >= 10) {
            u96Var.mo4837b(i, new byte[0]);
            return;
        }
        throw new InvalidAlgorithmParameterException("tag size too small, need at least 10 bytes");
    }
}
