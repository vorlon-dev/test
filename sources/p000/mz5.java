package p000;

import io.flutter.plugins.firebase.auth.Constants;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.Provider;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class mz5 implements gl5 {

    /* JADX INFO: renamed from: g */
    public static final byte[] f10897g = new byte[0];

    /* JADX INFO: renamed from: a */
    public final bm0 f10898a;

    /* JADX INFO: renamed from: b */
    public final oz5 f10899b;

    /* JADX INFO: renamed from: c */
    public final qo5 f10900c;

    /* JADX INFO: renamed from: d */
    public final hz5 f10901d;

    /* JADX INFO: renamed from: e */
    public final int f10902e;

    /* JADX INFO: renamed from: f */
    public final byte[] f10903f;

    public mz5(bm0 bm0Var, oz5 oz5Var, qo5 qo5Var, hz5 hz5Var, int i, e75 e75Var) {
        this.f10898a = bm0Var;
        this.f10899b = oz5Var;
        this.f10900c = qo5Var;
        this.f10901d = hz5Var;
        this.f10902e = i;
        this.f10903f = e75Var.m3329b();
    }

    /* JADX INFO: renamed from: b */
    public static gl5 m7605b(ex5 ex5Var) throws GeneralSecurityException {
        int i;
        String str;
        nx5 nx5Var = ex5Var.f4655j;
        e75 e75Var = (e75) ex5Var.f4656k.f17465b;
        cx5 cx5Var = nx5Var.f11447j;
        cx5 cx5Var2 = nx5Var.f11447j;
        bx5 bx5Var = cx5Var2.f3310a;
        bx5 bx5Var2 = bx5.f1851h;
        if (bx5Var != bx5Var2) {
            oz5 oz5VarM10302t0 = u30.m10302t0(bx5Var);
            qo5 qo5VarM10299q0 = u30.m10299q0(cx5Var2.f3311b);
            hz5 hz5VarM10301s0 = u30.m10301s0(cx5Var2.f3312c);
            bx5 bx5Var3 = bx5.f1850g;
            boolean zEquals = bx5Var.equals(bx5Var3);
            bx5 bx5Var4 = bx5.f1849f;
            bx5 bx5Var5 = bx5.f1848e;
            bx5 bx5Var6 = bx5.f1847d;
            if (zEquals) {
                i = 32;
            } else if (bx5Var == bx5Var6) {
                i = 65;
            } else if (bx5Var == bx5Var5) {
                i = 97;
            } else {
                if (bx5Var != bx5Var4) {
                    nl5.m7797e("Unrecognized or not NIST HPKE KEM identifier");
                    return null;
                }
                i = 133;
            }
            bx5 bx5Var7 = cx5Var.f3310a;
            if (bx5Var7.equals(bx5Var3) || bx5Var7 == bx5Var6 || bx5Var7 == bx5Var5 || bx5Var7 == bx5Var4) {
                return new mz5(new bm0(e75.m3328a(e75Var.m3329b()), nx5Var.f11448k, 26, false), oz5VarM10302t0, qo5VarM10299q0, hz5VarM10301s0, i, ((jy5) ex5Var.mo3479D0()).mo3236D0());
            }
            nl5.m7797e("Unrecognized or not NIST HPKE KEM identifier");
            return null;
        }
        byte[] bArr = v06.f17396e;
        if (!x06.m11151b()) {
            nl5.m7797e("Can't use X-Wing, as we might be in FIPS mode, Conscrypt is not available, or platform does not support X-Wing.");
            return null;
        }
        Provider providerM4202Q = gk5.m4202Q();
        if (providerM4202Q == null) {
            nl5.m7797e("Can't use X-Wing as Conscrypt is not available");
            return null;
        }
        bx5 bx5Var8 = cx5Var.f3310a;
        zw5 zw5Var = cx5Var.f3312c;
        ax5 ax5Var = cx5Var.f3311b;
        if (bx5Var8 != bx5Var2) {
            throw new GeneralSecurityException("Currently unsupported KEM: ".concat(String.valueOf(bx5Var8)));
        }
        if (ax5Var != ax5.f1187d) {
            throw new GeneralSecurityException("Currently unsupported KDF: ".concat(String.valueOf(ax5Var)));
        }
        if (zw5Var == zw5.f20798d) {
            str = "XWING/HKDF_SHA256/AES_128_GCM";
        } else if (zw5Var == zw5.f20799e) {
            str = "XWING/HKDF_SHA256/AES_256_GCM";
        } else {
            if (zw5Var != zw5.f20800f) {
                throw new GeneralSecurityException("Unknown AEAD ID: ".concat(String.valueOf(zw5Var)));
            }
            str = "XWING/HKDF_SHA256/CHACHA20POLY1305";
        }
        v06 v06Var = new v06(KeyFactory.getInstance("XWING", providerM4202Q).generatePrivate(new z06(e75Var.m3329b(), 0)), str, yz5.m11820a(bx5Var8), ((jy5) ex5Var.mo3479D0()).mo3236D0().m3329b());
        x06 x06VarM11150a = x06.m11150a(nx5Var);
        byte[] bArr2 = v06.f17397f;
        byte[] bArr3 = v06.f17398g;
        if (Arrays.equals(v06Var.mo3267a(x06VarM11150a.m11152c(bArr2, bArr3), bArr3), bArr2)) {
            return v06Var;
        }
        nl5.m7797e("Public key and private key do not match, cannot create HybridDecrypt instance");
        return null;
    }

    @Override // p000.gl5
    /* JADX INFO: renamed from: a */
    public final byte[] mo3267a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArr3;
        byte[] bArrM10753C;
        byte[] bArr4 = this.f10903f;
        int length = bArr4.length + this.f10902e;
        if (bArr.length < length) {
            nl5.m7797e("Ciphertext is too short.");
            return null;
        }
        if (!m56.m7388b(bArr4, bArr)) {
            nl5.m7797e("Invalid ciphertext (output prefix mismatch)");
            return null;
        }
        byte b = 0;
        byte[] bArr5 = new byte[0];
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, bArr4.length, length);
        bm0 bm0Var = this.f10898a;
        oz5 oz5Var = this.f10899b;
        qo5 qo5Var = this.f10900c;
        hz5 hz5Var = this.f10901d;
        byte[] bArrMo6985a = oz5Var.mo6985a(bArrCopyOfRange, bm0Var);
        byte[] bArr6 = yz5.f20163a;
        byte[] bArrZza = oz5Var.zza();
        String str = qo5Var.f14300b;
        switch (str.hashCode()) {
            case 984523022:
                if (!str.equals("HmacSha256")) {
                    b = -1;
                }
                break;
            case 984524074:
                b = !str.equals("HmacSha384") ? (byte) -1 : (byte) 1;
                break;
            case 984525777:
                b = !str.equals("HmacSha512") ? (byte) -1 : (byte) 2;
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
                bArr3 = yz5.f20168f;
                break;
            case 1:
                bArr3 = yz5.f20169g;
                break;
            case 2:
                bArr3 = yz5.f20170h;
                break;
            default:
                nl5.m7797e("Could not determine HPKE KDF ID");
                return null;
        }
        byte[] bArrM10754D = vx5.m10754D(yz5.f20176n, bArrZza, bArr3, hz5Var.zzc());
        byte[] bArr7 = yz5.f20174l;
        byte[] bArr8 = lx4.f10253x;
        byte[] bArr9 = yz5.f20177o;
        Charset charset = m56.f10359a;
        byte[] bArrM10754D2 = vx5.m10754D(bArr6, qo5Var.m9311b(vx5.m10754D(bArr9, bArrM10754D, "psk_id_hash".getBytes(charset), bArr8), bArr7), qo5Var.m9311b(vx5.m10754D(bArr9, bArrM10754D, "info_hash".getBytes(charset), bArr5), bArr7));
        byte[] bArrM9311b = qo5Var.m9311b(vx5.m10754D(bArr9, bArrM10754D, Constants.SECRET.getBytes(charset), bArr8), bArrMo6985a);
        int iZza = hz5Var.zza();
        byte[] bArrM9310a = qo5Var.m9310a(iZza, bArrM9311b, vx5.m10754D(yz5.m11821b(2, iZza), bArr9, bArrM10754D, io.flutter.plugins.firebase.crashlytics.Constants.KEY.getBytes(charset), bArrM10754D2));
        byte[] bArrM9310a2 = qo5Var.m9310a(12, bArrM9311b, vx5.m10754D(yz5.m11821b(2, 12), bArr9, bArrM10754D, "base_nonce".getBytes(charset), bArrM10754D2));
        BigInteger bigInteger = BigInteger.ONE;
        lx4 lx4Var = new lx4(bArrCopyOfRange, bArrM9310a, bArrM9310a2, bigInteger.shiftLeft(96).subtract(bigInteger), hz5Var);
        byte[] bArr10 = f10897g;
        synchronized (lx4Var) {
            BigInteger bigInteger2 = (BigInteger) lx4Var.f10257d;
            ((hz5) lx4Var.f10255b).getClass();
            bArrM10753C = vx5.m10753C(bArrM9310a2, dc0.m2962A0(bigInteger2, 12));
            if (((BigInteger) lx4Var.f10257d).compareTo((BigInteger) lx4Var.f10256c) >= 0) {
                throw new GeneralSecurityException("message limit reached");
            }
            lx4Var.f10257d = ((BigInteger) lx4Var.f10257d).add(bigInteger);
        }
        return ((hz5) lx4Var.f10255b).mo3435e(bArrM9310a, bArrM10753C, bArr, length, bArr10);
    }
}
