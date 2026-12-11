package io.flutter.plugins.firebase.auth;

import java.util.List;
import p000.i10;
import p000.si0;
import p000.vc4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class InternalTotpSecret {
    public static final Companion Companion = new Companion(null);
    private final Long codeIntervalSeconds;
    private final Long codeLength;
    private final Long enrollmentCompletionDeadline;
    private final String hashingAlgorithm;
    private final String secretKey;

    public /* synthetic */ InternalTotpSecret(Long l, Long l2, Long l3, String str, String str2, int i, si0 si0Var) {
        this((i & 1) != 0 ? null : l, (i & 2) != 0 ? null : l2, (i & 4) != 0 ? null : l3, (i & 8) != 0 ? null : str, str2);
    }

    public static /* synthetic */ InternalTotpSecret copy$default(InternalTotpSecret internalTotpSecret, Long l, Long l2, Long l3, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            l = internalTotpSecret.codeIntervalSeconds;
        }
        if ((i & 2) != 0) {
            l2 = internalTotpSecret.codeLength;
        }
        if ((i & 4) != 0) {
            l3 = internalTotpSecret.enrollmentCompletionDeadline;
        }
        if ((i & 8) != 0) {
            str = internalTotpSecret.hashingAlgorithm;
        }
        if ((i & 16) != 0) {
            str2 = internalTotpSecret.secretKey;
        }
        String str3 = str2;
        Long l4 = l3;
        return internalTotpSecret.copy(l, l2, l4, str, str3);
    }

    public final Long component1() {
        return this.codeIntervalSeconds;
    }

    public final Long component2() {
        return this.codeLength;
    }

    public final Long component3() {
        return this.enrollmentCompletionDeadline;
    }

    public final String component4() {
        return this.hashingAlgorithm;
    }

    public final String component5() {
        return this.secretKey;
    }

    public final InternalTotpSecret copy(Long l, Long l2, Long l3, String str, String str2) {
        str2.getClass();
        return new InternalTotpSecret(l, l2, l3, str, str2);
    }

    public boolean equals(Object obj) {
        if (obj != null && obj.getClass().equals(InternalTotpSecret.class)) {
            if (this == obj) {
                return true;
            }
            InternalTotpSecret internalTotpSecret = (InternalTotpSecret) obj;
            GeneratedAndroidFirebaseAuthPigeonUtils generatedAndroidFirebaseAuthPigeonUtils = GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE;
            if (generatedAndroidFirebaseAuthPigeonUtils.deepEquals(this.codeIntervalSeconds, internalTotpSecret.codeIntervalSeconds) && generatedAndroidFirebaseAuthPigeonUtils.deepEquals(this.codeLength, internalTotpSecret.codeLength) && generatedAndroidFirebaseAuthPigeonUtils.deepEquals(this.enrollmentCompletionDeadline, internalTotpSecret.enrollmentCompletionDeadline) && generatedAndroidFirebaseAuthPigeonUtils.deepEquals(this.hashingAlgorithm, internalTotpSecret.hashingAlgorithm) && generatedAndroidFirebaseAuthPigeonUtils.deepEquals(this.secretKey, internalTotpSecret.secretKey)) {
                return true;
            }
        }
        return false;
    }

    public final Long getCodeIntervalSeconds() {
        return this.codeIntervalSeconds;
    }

    public final Long getCodeLength() {
        return this.codeLength;
    }

    public final Long getEnrollmentCompletionDeadline() {
        return this.enrollmentCompletionDeadline;
    }

    public final String getHashingAlgorithm() {
        return this.hashingAlgorithm;
    }

    public final String getSecretKey() {
        return this.secretKey;
    }

    public int hashCode() {
        int iHashCode = InternalTotpSecret.class.hashCode() * 31;
        GeneratedAndroidFirebaseAuthPigeonUtils generatedAndroidFirebaseAuthPigeonUtils = GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE;
        return ((((((((iHashCode + generatedAndroidFirebaseAuthPigeonUtils.deepHash(this.codeIntervalSeconds)) * 31) + generatedAndroidFirebaseAuthPigeonUtils.deepHash(this.codeLength)) * 31) + generatedAndroidFirebaseAuthPigeonUtils.deepHash(this.enrollmentCompletionDeadline)) * 31) + generatedAndroidFirebaseAuthPigeonUtils.deepHash(this.hashingAlgorithm)) * 31) + generatedAndroidFirebaseAuthPigeonUtils.deepHash(this.secretKey);
    }

    public final List<Object> toList() {
        return i10.m4763p0(this.codeIntervalSeconds, this.codeLength, this.enrollmentCompletionDeadline, this.hashingAlgorithm, this.secretKey);
    }

    public String toString() {
        Long l = this.codeIntervalSeconds;
        Long l2 = this.codeLength;
        Long l3 = this.enrollmentCompletionDeadline;
        String str = this.hashingAlgorithm;
        String str2 = this.secretKey;
        StringBuilder sb = new StringBuilder("InternalTotpSecret(codeIntervalSeconds=");
        sb.append(l);
        sb.append(", codeLength=");
        sb.append(l2);
        sb.append(", enrollmentCompletionDeadline=");
        sb.append(l3);
        sb.append(", hashingAlgorithm=");
        sb.append(str);
        sb.append(", secretKey=");
        return vc4.m10665r(sb, str2, ")");
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        public final InternalTotpSecret fromList(List<? extends Object> list) {
            list.getClass();
            Long l = (Long) list.get(0);
            Long l2 = (Long) list.get(1);
            Long l3 = (Long) list.get(2);
            String str = (String) list.get(3);
            Object obj = list.get(4);
            obj.getClass();
            return new InternalTotpSecret(l, l2, l3, str, (String) obj);
        }

        private Companion() {
        }
    }

    public InternalTotpSecret(Long l, Long l2, Long l3, String str, String str2) {
        str2.getClass();
        this.codeIntervalSeconds = l;
        this.codeLength = l2;
        this.enrollmentCompletionDeadline = l3;
        this.hashingAlgorithm = str;
        this.secretKey = str2;
    }
}
