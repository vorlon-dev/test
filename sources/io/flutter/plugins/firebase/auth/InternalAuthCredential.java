package io.flutter.plugins.firebase.auth;

import java.util.List;
import p000.ba0;
import p000.i10;
import p000.si0;
import p000.vc4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class InternalAuthCredential {
    public static final Companion Companion = new Companion(null);
    private final String accessToken;
    private final long nativeId;
    private final String providerId;
    private final String signInMethod;

    public InternalAuthCredential(String str, String str2, long j, String str3) {
        str.getClass();
        str2.getClass();
        this.providerId = str;
        this.signInMethod = str2;
        this.nativeId = j;
        this.accessToken = str3;
    }

    public static /* synthetic */ InternalAuthCredential copy$default(InternalAuthCredential internalAuthCredential, String str, String str2, long j, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = internalAuthCredential.providerId;
        }
        if ((i & 2) != 0) {
            str2 = internalAuthCredential.signInMethod;
        }
        if ((i & 4) != 0) {
            j = internalAuthCredential.nativeId;
        }
        if ((i & 8) != 0) {
            str3 = internalAuthCredential.accessToken;
        }
        String str4 = str3;
        return internalAuthCredential.copy(str, str2, j, str4);
    }

    public final String component1() {
        return this.providerId;
    }

    public final String component2() {
        return this.signInMethod;
    }

    public final long component3() {
        return this.nativeId;
    }

    public final String component4() {
        return this.accessToken;
    }

    public final InternalAuthCredential copy(String str, String str2, long j, String str3) {
        str.getClass();
        str2.getClass();
        return new InternalAuthCredential(str, str2, j, str3);
    }

    public boolean equals(Object obj) {
        if (obj != null && obj.getClass().equals(InternalAuthCredential.class)) {
            if (this == obj) {
                return true;
            }
            InternalAuthCredential internalAuthCredential = (InternalAuthCredential) obj;
            GeneratedAndroidFirebaseAuthPigeonUtils generatedAndroidFirebaseAuthPigeonUtils = GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE;
            if (generatedAndroidFirebaseAuthPigeonUtils.deepEquals(this.providerId, internalAuthCredential.providerId) && generatedAndroidFirebaseAuthPigeonUtils.deepEquals(this.signInMethod, internalAuthCredential.signInMethod) && generatedAndroidFirebaseAuthPigeonUtils.deepEquals(Long.valueOf(this.nativeId), Long.valueOf(internalAuthCredential.nativeId)) && generatedAndroidFirebaseAuthPigeonUtils.deepEquals(this.accessToken, internalAuthCredential.accessToken)) {
                return true;
            }
        }
        return false;
    }

    public final String getAccessToken() {
        return this.accessToken;
    }

    public final long getNativeId() {
        return this.nativeId;
    }

    public final String getProviderId() {
        return this.providerId;
    }

    public final String getSignInMethod() {
        return this.signInMethod;
    }

    public int hashCode() {
        int iHashCode = InternalAuthCredential.class.hashCode() * 31;
        GeneratedAndroidFirebaseAuthPigeonUtils generatedAndroidFirebaseAuthPigeonUtils = GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE;
        return ((((((iHashCode + generatedAndroidFirebaseAuthPigeonUtils.deepHash(this.providerId)) * 31) + generatedAndroidFirebaseAuthPigeonUtils.deepHash(this.signInMethod)) * 31) + generatedAndroidFirebaseAuthPigeonUtils.deepHash(Long.valueOf(this.nativeId))) * 31) + generatedAndroidFirebaseAuthPigeonUtils.deepHash(this.accessToken);
    }

    public final List<Object> toList() {
        return i10.m4763p0(this.providerId, this.signInMethod, Long.valueOf(this.nativeId), this.accessToken);
    }

    public String toString() {
        String str = this.providerId;
        String str2 = this.signInMethod;
        long j = this.nativeId;
        String str3 = this.accessToken;
        StringBuilder sbM10666s = vc4.m10666s("InternalAuthCredential(providerId=", str, ", signInMethod=", str2, ", nativeId=");
        sbM10666s.append(j);
        sbM10666s.append(", accessToken=");
        sbM10666s.append(str3);
        sbM10666s.append(")");
        return sbM10666s.toString();
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        public final InternalAuthCredential fromList(List<? extends Object> list) {
            String str = (String) ba0.m1368g(0, list);
            Object obj = list.get(1);
            obj.getClass();
            String str2 = (String) obj;
            Object obj2 = list.get(2);
            obj2.getClass();
            return new InternalAuthCredential(str, str2, ((Long) obj2).longValue(), (String) list.get(3));
        }

        private Companion() {
        }
    }

    public /* synthetic */ InternalAuthCredential(String str, String str2, long j, String str3, int i, si0 si0Var) {
        this(str, str2, j, (i & 8) != 0 ? null : str3);
    }
}
