package io.flutter.plugins.firebase.auth;

import java.util.List;
import java.util.Map;
import p000.ba0;
import p000.i10;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class InternalUserDetails {
    public static final Companion Companion = new Companion(null);
    private final List<Map<Object, Object>> providerData;
    private final InternalUserInfo userInfo;

    /* JADX WARN: Multi-variable type inference failed */
    public InternalUserDetails(InternalUserInfo internalUserInfo, List<? extends Map<Object, ? extends Object>> list) {
        internalUserInfo.getClass();
        list.getClass();
        this.userInfo = internalUserInfo;
        this.providerData = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ InternalUserDetails copy$default(InternalUserDetails internalUserDetails, InternalUserInfo internalUserInfo, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            internalUserInfo = internalUserDetails.userInfo;
        }
        if ((i & 2) != 0) {
            list = internalUserDetails.providerData;
        }
        return internalUserDetails.copy(internalUserInfo, list);
    }

    public final InternalUserInfo component1() {
        return this.userInfo;
    }

    public final List<Map<Object, Object>> component2() {
        return this.providerData;
    }

    public final InternalUserDetails copy(InternalUserInfo internalUserInfo, List<? extends Map<Object, ? extends Object>> list) {
        internalUserInfo.getClass();
        list.getClass();
        return new InternalUserDetails(internalUserInfo, list);
    }

    public boolean equals(Object obj) {
        if (obj != null && obj.getClass().equals(InternalUserDetails.class)) {
            if (this == obj) {
                return true;
            }
            InternalUserDetails internalUserDetails = (InternalUserDetails) obj;
            GeneratedAndroidFirebaseAuthPigeonUtils generatedAndroidFirebaseAuthPigeonUtils = GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE;
            if (generatedAndroidFirebaseAuthPigeonUtils.deepEquals(this.userInfo, internalUserDetails.userInfo) && generatedAndroidFirebaseAuthPigeonUtils.deepEquals(this.providerData, internalUserDetails.providerData)) {
                return true;
            }
        }
        return false;
    }

    public final List<Map<Object, Object>> getProviderData() {
        return this.providerData;
    }

    public final InternalUserInfo getUserInfo() {
        return this.userInfo;
    }

    public int hashCode() {
        int iHashCode = InternalUserDetails.class.hashCode() * 31;
        GeneratedAndroidFirebaseAuthPigeonUtils generatedAndroidFirebaseAuthPigeonUtils = GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE;
        return ((iHashCode + generatedAndroidFirebaseAuthPigeonUtils.deepHash(this.userInfo)) * 31) + generatedAndroidFirebaseAuthPigeonUtils.deepHash(this.providerData);
    }

    public final List<Object> toList() {
        return i10.m4763p0(this.userInfo, this.providerData);
    }

    public String toString() {
        return "InternalUserDetails(userInfo=" + this.userInfo + ", providerData=" + this.providerData + ")";
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        public final InternalUserDetails fromList(List<? extends Object> list) {
            InternalUserInfo internalUserInfo = (InternalUserInfo) ba0.m1368g(0, list);
            Object obj = list.get(1);
            obj.getClass();
            return new InternalUserDetails(internalUserInfo, (List) obj);
        }

        private Companion() {
        }
    }
}
