package io.ktor.util;

import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Iterator;
import java.util.List;
import p000.C0522cg;
import p000.InterfaceC2437kw;
import p000.bd2;
import p000.cj0;
import p000.f12;
import p000.gu2;
import p000.h10;
import p000.i10;
import p000.in0;
import p000.kj0;
import p000.la0;
import p000.nd1;
import p000.pd6;
import p000.sa0;
import p000.ym4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class NonceKt {
    private static final int INSECURE_NONCE_COUNT_FACTOR = 4;
    private static final la0 NonceGeneratorCoroutineName;
    private static final int SECURE_NONCE_COUNT = 8;
    private static final int SECURE_RESEED_PERIOD = 30000;
    private static final String SHA1PRNG = "SHA1PRNG";
    private static final f12 nonceGeneratorJob;
    private static final List<String> SECURE_RANDOM_PROVIDERS = i10.m4763p0("NativePRNGNonBlocking", "WINDOWS-PRNG", "DRBG");
    private static final InterfaceC2437kw seedChannel = pd6.m8854a(1024, null, 6);

    static {
        la0 la0Var = new la0("nonce-generator");
        NonceGeneratorCoroutineName = la0Var;
        kj0 kj0Var = in0.f7320a;
        nonceGeneratorJob = ym4.m11703r(nd1.f11104a, cj0.f2297b.plus(gu2.f6141a).plus(la0Var), sa0.f15291b, new NonceKt$nonceGeneratorJob$1(null));
    }

    public static final void ensureNonceGeneratorRunning() {
        nonceGeneratorJob.start();
    }

    private static final SecureRandom getInstanceOrNull(String str) {
        try {
            return str != null ? SecureRandom.getInstance(str) : new SecureRandom();
        } catch (NoSuchAlgorithmException unused) {
            return null;
        }
    }

    public static /* synthetic */ SecureRandom getInstanceOrNull$default(String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        return getInstanceOrNull(str);
    }

    public static final InterfaceC2437kw getSeedChannel() {
        return seedChannel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SecureRandom lookupSecureRandom() {
        SecureRandom instanceOrNull;
        String property = System.getProperty("io.ktor.random.secure.random.provider");
        if (property != null && (instanceOrNull = getInstanceOrNull(property)) != null) {
            return instanceOrNull;
        }
        Iterator<String> it = SECURE_RANDOM_PROVIDERS.iterator();
        while (it.hasNext()) {
            SecureRandom instanceOrNull2 = getInstanceOrNull(it.next());
            if (instanceOrNull2 != null) {
                return instanceOrNull2;
            }
        }
        bd2.m1414b("io.ktor.util.random").mo4278g("None of the " + h10.m4367I0(SECURE_RANDOM_PROVIDERS, ", ", null, null, null, 62) + " found, fallback to default");
        SecureRandom instanceOrNull$default = getInstanceOrNull$default(null, 1, null);
        if (instanceOrNull$default != null) {
            return instanceOrNull$default;
        }
        C0522cg.m1953m("No SecureRandom implementation found");
        return null;
    }

    private static /* synthetic */ void getNonceGeneratorJob$annotations() {
    }
}
