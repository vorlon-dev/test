package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class uc6 extends mh5 {
    private static final uc6 zzc;
    private static volatile di5 zzd;
    private int zze;
    private int zzf;
    private int zzg;

    static {
        uc6 uc6Var = new uc6();
        zzc = uc6Var;
        mh5.m7487l(uc6.class, uc6Var);
    }

    /* JADX INFO: renamed from: A */
    public static uc6 m10360A() {
        return zzc;
    }

    /* JADX INFO: renamed from: z */
    public static tc6 m10364z() {
        return (tc6) zzc.m7493o();
    }

    @Override // p000.mh5
    /* JADX INFO: renamed from: d */
    public final Object mo1410d(int i) {
        di5 lh5Var;
        switch (sc6.f15365a[i - 1]) {
            case 1:
                return new uc6();
            case 2:
                return new tc6(zzc);
            case 3:
                return new hi5(zzc, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\f\u0002\f\u0003\f", new Object[]{"zze", "zzf", "zzg"});
            case 4:
                return zzc;
            case 5:
                di5 di5Var = zzd;
                if (di5Var != null) {
                    return di5Var;
                }
                synchronized (uc6.class) {
                    try {
                        lh5Var = zzd;
                        if (lh5Var == null) {
                            lh5Var = new lh5();
                            zzd = lh5Var;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return lh5Var;
            case 6:
                return (byte) 1;
            default:
                throw null;
        }
    }

    /* JADX INFO: renamed from: t */
    public final kc6 m10365t() {
        kc6 kc6Var;
        int i = this.zzg;
        if (i == 0) {
            kc6Var = kc6.AEAD_UNKNOWN;
        } else if (i == 1) {
            kc6Var = kc6.AES_128_GCM;
        } else if (i != 2) {
            kc6Var = i != 3 ? null : kc6.CHACHA20_POLY1305;
        } else {
            kc6Var = kc6.AES_256_GCM;
        }
        return kc6Var == null ? kc6.UNRECOGNIZED : kc6Var;
    }

    /* JADX INFO: renamed from: x */
    public final oc6 m10366x() {
        oc6 oc6Var;
        int i = this.zzf;
        if (i == 0) {
            oc6Var = oc6.KDF_UNKNOWN;
        } else if (i == 1) {
            oc6Var = oc6.HKDF_SHA256;
        } else if (i != 2) {
            oc6Var = i != 3 ? null : oc6.HKDF_SHA512;
        } else {
            oc6Var = oc6.HKDF_SHA384;
        }
        return oc6Var == null ? oc6.UNRECOGNIZED : oc6Var;
    }

    /* JADX INFO: renamed from: y */
    public final mc6 m10367y() {
        mc6 mc6Var;
        switch (this.zze) {
            case 0:
                mc6Var = mc6.KEM_UNKNOWN;
                break;
            case 1:
                mc6Var = mc6.DHKEM_X25519_HKDF_SHA256;
                break;
            case 2:
                mc6Var = mc6.DHKEM_P256_HKDF_SHA256;
                break;
            case 3:
                mc6Var = mc6.DHKEM_P384_HKDF_SHA384;
                break;
            case 4:
                mc6Var = mc6.DHKEM_P521_HKDF_SHA512;
                break;
            case 5:
                mc6Var = mc6.X_WING;
                break;
            case 6:
                mc6Var = mc6.ML_KEM768;
                break;
            case 7:
                mc6Var = mc6.ML_KEM1024;
                break;
            default:
                mc6Var = null;
                break;
        }
        return mc6Var == null ? mc6.UNRECOGNIZED : mc6Var;
    }
}
