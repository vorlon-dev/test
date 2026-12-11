package io.flutter.plugins.firebase.auth;

import java.util.List;
import p000.i10;
import p000.si0;
import p000.vc4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class InternalActionCodeInfoData {
    public static final Companion Companion = new Companion(null);
    private final String email;
    private final String previousEmail;

    public /* synthetic */ InternalActionCodeInfoData(String str, String str2, int i, si0 si0Var) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2);
    }

    public static /* synthetic */ InternalActionCodeInfoData copy$default(InternalActionCodeInfoData internalActionCodeInfoData, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = internalActionCodeInfoData.email;
        }
        if ((i & 2) != 0) {
            str2 = internalActionCodeInfoData.previousEmail;
        }
        return internalActionCodeInfoData.copy(str, str2);
    }

    public final String component1() {
        return this.email;
    }

    public final String component2() {
        return this.previousEmail;
    }

    public final InternalActionCodeInfoData copy(String str, String str2) {
        return new InternalActionCodeInfoData(str, str2);
    }

    public boolean equals(Object obj) {
        if (obj != null && obj.getClass().equals(InternalActionCodeInfoData.class)) {
            if (this == obj) {
                return true;
            }
            InternalActionCodeInfoData internalActionCodeInfoData = (InternalActionCodeInfoData) obj;
            GeneratedAndroidFirebaseAuthPigeonUtils generatedAndroidFirebaseAuthPigeonUtils = GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE;
            if (generatedAndroidFirebaseAuthPigeonUtils.deepEquals(this.email, internalActionCodeInfoData.email) && generatedAndroidFirebaseAuthPigeonUtils.deepEquals(this.previousEmail, internalActionCodeInfoData.previousEmail)) {
                return true;
            }
        }
        return false;
    }

    public final String getEmail() {
        return this.email;
    }

    public final String getPreviousEmail() {
        return this.previousEmail;
    }

    public int hashCode() {
        int iHashCode = InternalActionCodeInfoData.class.hashCode() * 31;
        GeneratedAndroidFirebaseAuthPigeonUtils generatedAndroidFirebaseAuthPigeonUtils = GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE;
        return ((iHashCode + generatedAndroidFirebaseAuthPigeonUtils.deepHash(this.email)) * 31) + generatedAndroidFirebaseAuthPigeonUtils.deepHash(this.previousEmail);
    }

    public final List<Object> toList() {
        return i10.m4763p0(this.email, this.previousEmail);
    }

    public String toString() {
        return vc4.m10664q("InternalActionCodeInfoData(email=", this.email, ", previousEmail=", this.previousEmail, ")");
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        public final InternalActionCodeInfoData fromList(List<? extends Object> list) {
            list.getClass();
            return new InternalActionCodeInfoData((String) list.get(0), (String) list.get(1));
        }

        private Companion() {
        }
    }

    public InternalActionCodeInfoData(String str, String str2) {
        this.email = str;
        this.previousEmail = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public InternalActionCodeInfoData() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
