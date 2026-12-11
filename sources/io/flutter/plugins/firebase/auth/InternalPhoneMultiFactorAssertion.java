package io.flutter.plugins.firebase.auth;

import java.util.List;
import p000.ba0;
import p000.i10;
import p000.si0;
import p000.vc4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class InternalPhoneMultiFactorAssertion {
    public static final Companion Companion = new Companion(null);
    private final String verificationCode;
    private final String verificationId;

    public InternalPhoneMultiFactorAssertion(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.verificationId = str;
        this.verificationCode = str2;
    }

    public static /* synthetic */ InternalPhoneMultiFactorAssertion copy$default(InternalPhoneMultiFactorAssertion internalPhoneMultiFactorAssertion, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = internalPhoneMultiFactorAssertion.verificationId;
        }
        if ((i & 2) != 0) {
            str2 = internalPhoneMultiFactorAssertion.verificationCode;
        }
        return internalPhoneMultiFactorAssertion.copy(str, str2);
    }

    public final String component1() {
        return this.verificationId;
    }

    public final String component2() {
        return this.verificationCode;
    }

    public final InternalPhoneMultiFactorAssertion copy(String str, String str2) {
        str.getClass();
        str2.getClass();
        return new InternalPhoneMultiFactorAssertion(str, str2);
    }

    public boolean equals(Object obj) {
        if (obj != null && obj.getClass().equals(InternalPhoneMultiFactorAssertion.class)) {
            if (this == obj) {
                return true;
            }
            InternalPhoneMultiFactorAssertion internalPhoneMultiFactorAssertion = (InternalPhoneMultiFactorAssertion) obj;
            GeneratedAndroidFirebaseAuthPigeonUtils generatedAndroidFirebaseAuthPigeonUtils = GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE;
            if (generatedAndroidFirebaseAuthPigeonUtils.deepEquals(this.verificationId, internalPhoneMultiFactorAssertion.verificationId) && generatedAndroidFirebaseAuthPigeonUtils.deepEquals(this.verificationCode, internalPhoneMultiFactorAssertion.verificationCode)) {
                return true;
            }
        }
        return false;
    }

    public final String getVerificationCode() {
        return this.verificationCode;
    }

    public final String getVerificationId() {
        return this.verificationId;
    }

    public int hashCode() {
        int iHashCode = InternalPhoneMultiFactorAssertion.class.hashCode() * 31;
        GeneratedAndroidFirebaseAuthPigeonUtils generatedAndroidFirebaseAuthPigeonUtils = GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE;
        return ((iHashCode + generatedAndroidFirebaseAuthPigeonUtils.deepHash(this.verificationId)) * 31) + generatedAndroidFirebaseAuthPigeonUtils.deepHash(this.verificationCode);
    }

    public final List<Object> toList() {
        return i10.m4763p0(this.verificationId, this.verificationCode);
    }

    public String toString() {
        return vc4.m10664q("InternalPhoneMultiFactorAssertion(verificationId=", this.verificationId, ", verificationCode=", this.verificationCode, ")");
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        public final InternalPhoneMultiFactorAssertion fromList(List<? extends Object> list) {
            String str = (String) ba0.m1368g(0, list);
            Object obj = list.get(1);
            obj.getClass();
            return new InternalPhoneMultiFactorAssertion(str, (String) obj);
        }

        private Companion() {
        }
    }
}
