package io.ktor.http.content;

import io.ktor.util.AttributeKey;
import io.ktor.util.reflect.TypeInfo;
import java.util.List;
import p000.C1337dz;
import p000.fm3;
import p000.mm4;
import p000.mr0;
import p000.t42;
import p000.v42;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class VersionsKt {
    private static final AttributeKey<List<Version>> VersionListProperty;

    static {
        mm4 mm4VarM3703c;
        C1337dz c1337dzM3701a = fm3.m3701a(List.class);
        try {
            t42 t42Var = v42.Companion;
            mm4 mm4VarM3702b = fm3.m3702b(Version.class);
            t42Var.getClass();
            mm4VarM3703c = fm3.m3703c(List.class, t42.m9939a(mm4VarM3702b));
        } catch (Throwable unused) {
            mm4VarM3703c = null;
        }
        VersionListProperty = new AttributeKey<>("VersionList", new TypeInfo(c1337dzM3701a, mm4VarM3703c));
    }

    public static final EntityTagVersion EntityTagVersion(String str) {
        str.getClass();
        return EntityTagVersion.Companion.parseSingle(str);
    }

    public static final AttributeKey<List<Version>> getVersionListProperty() {
        return VersionListProperty;
    }

    public static final List<Version> getVersions(OutgoingContent outgoingContent) {
        outgoingContent.getClass();
        List<Version> list = (List) outgoingContent.getProperty(VersionListProperty);
        return list == null ? mr0.f10746a : list;
    }

    public static final void setVersions(OutgoingContent outgoingContent, List<? extends Version> list) {
        outgoingContent.getClass();
        list.getClass();
        outgoingContent.setProperty(VersionListProperty, list);
    }
}
