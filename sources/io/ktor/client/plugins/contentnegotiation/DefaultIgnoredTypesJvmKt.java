package io.ktor.client.plugins.contentnegotiation;

import java.io.InputStream;
import java.util.LinkedHashSet;
import java.util.Set;
import p000.d42;
import p000.fm3;
import p000.jh2;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class DefaultIgnoredTypesJvmKt {
    private static final Set<d42> DefaultIgnoredTypes;

    static {
        d42[] d42VarArr = {fm3.m3701a(InputStream.class)};
        LinkedHashSet linkedHashSet = new LinkedHashSet(jh2.m6505K(1));
        linkedHashSet.add(d42VarArr[0]);
        DefaultIgnoredTypes = linkedHashSet;
    }

    public static final Set<d42> getDefaultIgnoredTypes() {
        return DefaultIgnoredTypes;
    }
}
