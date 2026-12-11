package io.flutter.plugins.firebase.auth;

import java.util.List;
import p000.ba0;
import p000.i10;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class InternalVerifyPhoneNumberRequest {
    public static final Companion Companion = new Companion(null);
    private final String autoRetrievedSmsCodeForTesting;
    private final Long forceResendingToken;
    private final String multiFactorInfoId;
    private final String multiFactorSessionId;
    private final String phoneNumber;
    private final long timeout;

    public /* synthetic */ InternalVerifyPhoneNumberRequest(String str, long j, Long l, String str2, String str3, String str4, int i, si0 si0Var) {
        this((i & 1) != 0 ? null : str, j, (i & 4) != 0 ? null : l, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? null : str3, (i & 32) != 0 ? null : str4);
    }

    public static /* synthetic */ InternalVerifyPhoneNumberRequest copy$default(InternalVerifyPhoneNumberRequest internalVerifyPhoneNumberRequest, String str, long j, Long l, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = internalVerifyPhoneNumberRequest.phoneNumber;
        }
        if ((i & 2) != 0) {
            j = internalVerifyPhoneNumberRequest.timeout;
        }
        if ((i & 4) != 0) {
            l = internalVerifyPhoneNumberRequest.forceResendingToken;
        }
        if ((i & 8) != 0) {
            str2 = internalVerifyPhoneNumberRequest.autoRetrievedSmsCodeForTesting;
        }
        if ((i & 16) != 0) {
            str3 = internalVerifyPhoneNumberRequest.multiFactorInfoId;
        }
        if ((i & 32) != 0) {
            str4 = internalVerifyPhoneNumberRequest.multiFactorSessionId;
        }
        return internalVerifyPhoneNumberRequest.copy(str, j, l, str2, str3, str4);
    }

    public final String component1() {
        return this.phoneNumber;
    }

    public final long component2() {
        return this.timeout;
    }

    public final Long component3() {
        return this.forceResendingToken;
    }

    public final String component4() {
        return this.autoRetrievedSmsCodeForTesting;
    }

    public final String component5() {
        return this.multiFactorInfoId;
    }

    public final String component6() {
        return this.multiFactorSessionId;
    }

    public final InternalVerifyPhoneNumberRequest copy(String str, long j, Long l, String str2, String str3, String str4) {
        return new InternalVerifyPhoneNumberRequest(str, j, l, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (obj != null && obj.getClass().equals(InternalVerifyPhoneNumberRequest.class)) {
            if (this == obj) {
                return true;
            }
            InternalVerifyPhoneNumberRequest internalVerifyPhoneNumberRequest = (InternalVerifyPhoneNumberRequest) obj;
            GeneratedAndroidFirebaseAuthPigeonUtils generatedAndroidFirebaseAuthPigeonUtils = GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE;
            if (generatedAndroidFirebaseAuthPigeonUtils.deepEquals(this.phoneNumber, internalVerifyPhoneNumberRequest.phoneNumber) && generatedAndroidFirebaseAuthPigeonUtils.deepEquals(Long.valueOf(this.timeout), Long.valueOf(internalVerifyPhoneNumberRequest.timeout)) && generatedAndroidFirebaseAuthPigeonUtils.deepEquals(this.forceResendingToken, internalVerifyPhoneNumberRequest.forceResendingToken) && generatedAndroidFirebaseAuthPigeonUtils.deepEquals(this.autoRetrievedSmsCodeForTesting, internalVerifyPhoneNumberRequest.autoRetrievedSmsCodeForTesting) && generatedAndroidFirebaseAuthPigeonUtils.deepEquals(this.multiFactorInfoId, internalVerifyPhoneNumberRequest.multiFactorInfoId) && generatedAndroidFirebaseAuthPigeonUtils.deepEquals(this.multiFactorSessionId, internalVerifyPhoneNumberRequest.multiFactorSessionId)) {
                return true;
            }
        }
        return false;
    }

    public final String getAutoRetrievedSmsCodeForTesting() {
        return this.autoRetrievedSmsCodeForTesting;
    }

    public final Long getForceResendingToken() {
        return this.forceResendingToken;
    }

    public final String getMultiFactorInfoId() {
        return this.multiFactorInfoId;
    }

    public final String getMultiFactorSessionId() {
        return this.multiFactorSessionId;
    }

    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    public final long getTimeout() {
        return this.timeout;
    }

    public int hashCode() {
        int iHashCode = InternalVerifyPhoneNumberRequest.class.hashCode() * 31;
        GeneratedAndroidFirebaseAuthPigeonUtils generatedAndroidFirebaseAuthPigeonUtils = GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE;
        return ((((((((((iHashCode + generatedAndroidFirebaseAuthPigeonUtils.deepHash(this.phoneNumber)) * 31) + generatedAndroidFirebaseAuthPigeonUtils.deepHash(Long.valueOf(this.timeout))) * 31) + generatedAndroidFirebaseAuthPigeonUtils.deepHash(this.forceResendingToken)) * 31) + generatedAndroidFirebaseAuthPigeonUtils.deepHash(this.autoRetrievedSmsCodeForTesting)) * 31) + generatedAndroidFirebaseAuthPigeonUtils.deepHash(this.multiFactorInfoId)) * 31) + generatedAndroidFirebaseAuthPigeonUtils.deepHash(this.multiFactorSessionId);
    }

    public final List<Object> toList() {
        return i10.m4763p0(this.phoneNumber, Long.valueOf(this.timeout), this.forceResendingToken, this.autoRetrievedSmsCodeForTesting, this.multiFactorInfoId, this.multiFactorSessionId);
    }

    public String toString() {
        String str = this.phoneNumber;
        long j = this.timeout;
        Long l = this.forceResendingToken;
        String str2 = this.autoRetrievedSmsCodeForTesting;
        String str3 = this.multiFactorInfoId;
        String str4 = this.multiFactorSessionId;
        StringBuilder sb = new StringBuilder("InternalVerifyPhoneNumberRequest(phoneNumber=");
        sb.append(str);
        sb.append(", timeout=");
        sb.append(j);
        sb.append(", forceResendingToken=");
        sb.append(l);
        sb.append(", autoRetrievedSmsCodeForTesting=");
        sb.append(str2);
        ba0.m1356B(sb, ", multiFactorInfoId=", str3, ", multiFactorSessionId=", str4);
        sb.append(")");
        return sb.toString();
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        public final InternalVerifyPhoneNumberRequest fromList(List<? extends Object> list) {
            list.getClass();
            String str = (String) list.get(0);
            Object obj = list.get(1);
            obj.getClass();
            return new InternalVerifyPhoneNumberRequest(str, ((Long) obj).longValue(), (Long) list.get(2), (String) list.get(3), (String) list.get(4), (String) list.get(5));
        }

        private Companion() {
        }
    }

    public InternalVerifyPhoneNumberRequest(String str, long j, Long l, String str2, String str3, String str4) {
        this.phoneNumber = str;
        this.timeout = j;
        this.forceResendingToken = l;
        this.autoRetrievedSmsCodeForTesting = str2;
        this.multiFactorInfoId = str3;
        this.multiFactorSessionId = str4;
    }
}
