package io.flutter.plugins.firebase.auth;

import java.util.List;
import p000.i10;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class InternalUserCredential {
    public static final Companion Companion = new Companion(null);
    private final InternalAdditionalUserInfo additionalUserInfo;
    private final InternalAuthCredential credential;
    private final InternalUserDetails user;

    public /* synthetic */ InternalUserCredential(InternalUserDetails internalUserDetails, InternalAdditionalUserInfo internalAdditionalUserInfo, InternalAuthCredential internalAuthCredential, int i, si0 si0Var) {
        this((i & 1) != 0 ? null : internalUserDetails, (i & 2) != 0 ? null : internalAdditionalUserInfo, (i & 4) != 0 ? null : internalAuthCredential);
    }

    public static /* synthetic */ InternalUserCredential copy$default(InternalUserCredential internalUserCredential, InternalUserDetails internalUserDetails, InternalAdditionalUserInfo internalAdditionalUserInfo, InternalAuthCredential internalAuthCredential, int i, Object obj) {
        if ((i & 1) != 0) {
            internalUserDetails = internalUserCredential.user;
        }
        if ((i & 2) != 0) {
            internalAdditionalUserInfo = internalUserCredential.additionalUserInfo;
        }
        if ((i & 4) != 0) {
            internalAuthCredential = internalUserCredential.credential;
        }
        return internalUserCredential.copy(internalUserDetails, internalAdditionalUserInfo, internalAuthCredential);
    }

    public final InternalUserDetails component1() {
        return this.user;
    }

    public final InternalAdditionalUserInfo component2() {
        return this.additionalUserInfo;
    }

    public final InternalAuthCredential component3() {
        return this.credential;
    }

    public final InternalUserCredential copy(InternalUserDetails internalUserDetails, InternalAdditionalUserInfo internalAdditionalUserInfo, InternalAuthCredential internalAuthCredential) {
        return new InternalUserCredential(internalUserDetails, internalAdditionalUserInfo, internalAuthCredential);
    }

    public boolean equals(Object obj) {
        if (obj != null && obj.getClass().equals(InternalUserCredential.class)) {
            if (this == obj) {
                return true;
            }
            InternalUserCredential internalUserCredential = (InternalUserCredential) obj;
            GeneratedAndroidFirebaseAuthPigeonUtils generatedAndroidFirebaseAuthPigeonUtils = GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE;
            if (generatedAndroidFirebaseAuthPigeonUtils.deepEquals(this.user, internalUserCredential.user) && generatedAndroidFirebaseAuthPigeonUtils.deepEquals(this.additionalUserInfo, internalUserCredential.additionalUserInfo) && generatedAndroidFirebaseAuthPigeonUtils.deepEquals(this.credential, internalUserCredential.credential)) {
                return true;
            }
        }
        return false;
    }

    public final InternalAdditionalUserInfo getAdditionalUserInfo() {
        return this.additionalUserInfo;
    }

    public final InternalAuthCredential getCredential() {
        return this.credential;
    }

    public final InternalUserDetails getUser() {
        return this.user;
    }

    public int hashCode() {
        int iHashCode = InternalUserCredential.class.hashCode() * 31;
        GeneratedAndroidFirebaseAuthPigeonUtils generatedAndroidFirebaseAuthPigeonUtils = GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE;
        return ((((iHashCode + generatedAndroidFirebaseAuthPigeonUtils.deepHash(this.user)) * 31) + generatedAndroidFirebaseAuthPigeonUtils.deepHash(this.additionalUserInfo)) * 31) + generatedAndroidFirebaseAuthPigeonUtils.deepHash(this.credential);
    }

    public final List<Object> toList() {
        return i10.m4763p0(this.user, this.additionalUserInfo, this.credential);
    }

    public String toString() {
        return "InternalUserCredential(user=" + this.user + ", additionalUserInfo=" + this.additionalUserInfo + ", credential=" + this.credential + ")";
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        public final InternalUserCredential fromList(List<? extends Object> list) {
            list.getClass();
            return new InternalUserCredential((InternalUserDetails) list.get(0), (InternalAdditionalUserInfo) list.get(1), (InternalAuthCredential) list.get(2));
        }

        private Companion() {
        }
    }

    public InternalUserCredential(InternalUserDetails internalUserDetails, InternalAdditionalUserInfo internalAdditionalUserInfo, InternalAuthCredential internalAuthCredential) {
        this.user = internalUserDetails;
        this.additionalUserInfo = internalAdditionalUserInfo;
        this.credential = internalAuthCredential;
    }

    public InternalUserCredential() {
        this(null, null, null, 7, null);
    }
}
