package p008j$.nio.file.attribute;

import java.nio.file.attribute.UserPrincipalLookupService;

/* JADX INFO: renamed from: j$.nio.file.attribute.a0 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2164a0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ UserPrincipalLookupService f7737a;

    public C2164a0(UserPrincipalLookupService userPrincipalLookupService) {
        this.f7737a = userPrincipalLookupService;
    }

    public final /* synthetic */ boolean equals(Object obj) {
        UserPrincipalLookupService userPrincipalLookupService = this.f7737a;
        if (obj instanceof C2164a0) {
            obj = ((C2164a0) obj).f7737a;
        }
        return userPrincipalLookupService.equals(obj);
    }

    public final /* synthetic */ int hashCode() {
        return this.f7737a.hashCode();
    }
}
