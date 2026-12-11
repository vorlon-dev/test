package io.ktor.http.content;

import androidx.webkit.ProxyConfig;
import io.ktor.http.ApplicationResponsePropertiesKt;
import io.ktor.http.HeaderValue;
import io.ktor.http.HeaderValueWithParametersKt;
import io.ktor.http.Headers;
import io.ktor.http.HeadersBuilder;
import io.ktor.http.HttpHeaderValueParserKt;
import io.ktor.http.HttpHeaders;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p000.j10;
import p000.n32;
import p000.nz1;
import p000.o74;
import p000.si0;
import p000.v74;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class EntityTagVersion implements Version {
    public static final Companion Companion = new Companion(null);
    private static final EntityTagVersion STAR = new EntityTagVersion(ProxyConfig.MATCH_ALL_SCHEMES, false);
    private final String etag;
    private final String normalized;
    private final boolean weak;

    public EntityTagVersion(String str, boolean z) {
        str.getClass();
        this.etag = str;
        this.weak = z;
        this.normalized = (str.equals(ProxyConfig.MATCH_ALL_SCHEMES) || v74.m10604R0(str, "\"", false)) ? str : HeaderValueWithParametersKt.quote(str);
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = this.etag.charAt(i);
            if ((nz1.m7911j(cCharAt, 32) <= 0 || cCharAt == '\"') && i != 0 && i != o74.m7980a1(this.etag)) {
                throw new IllegalArgumentException(("Character '" + cCharAt + "' is not allowed in entity-tag.").toString());
            }
        }
    }

    public static /* synthetic */ EntityTagVersion copy$default(EntityTagVersion entityTagVersion, String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = entityTagVersion.etag;
        }
        if ((i & 2) != 0) {
            z = entityTagVersion.weak;
        }
        return entityTagVersion.copy(str, z);
    }

    @Override // io.ktor.http.content.Version
    public void appendHeadersTo(HeadersBuilder headersBuilder) {
        headersBuilder.getClass();
        ApplicationResponsePropertiesKt.etag(headersBuilder, this.normalized);
    }

    @Override // io.ktor.http.content.Version
    public VersionCheckResult check(Headers headers) {
        List<EntityTagVersion> list;
        VersionCheckResult versionCheckResultMatch;
        List<EntityTagVersion> list2;
        VersionCheckResult versionCheckResultNoneMatch;
        headers.getClass();
        HttpHeaders httpHeaders = HttpHeaders.INSTANCE;
        String str = headers.get(httpHeaders.getIfNoneMatch());
        if (str != null && (list2 = Companion.parse(str)) != null && (versionCheckResultNoneMatch = noneMatch(list2)) != VersionCheckResult.f7420OK) {
            return versionCheckResultNoneMatch;
        }
        String str2 = headers.get(httpHeaders.getIfMatch());
        return (str2 == null || (list = Companion.parse(str2)) == null || (versionCheckResultMatch = match(list)) == VersionCheckResult.f7420OK) ? VersionCheckResult.f7420OK : versionCheckResultMatch;
    }

    public final String component1() {
        return this.etag;
    }

    public final boolean component2() {
        return this.weak;
    }

    public final EntityTagVersion copy(String str, boolean z) {
        str.getClass();
        return new EntityTagVersion(str, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EntityTagVersion)) {
            return false;
        }
        EntityTagVersion entityTagVersion = (EntityTagVersion) obj;
        return nz1.m7903b(this.etag, entityTagVersion.etag) && this.weak == entityTagVersion.weak;
    }

    public final String getEtag() {
        return this.etag;
    }

    public final boolean getWeak() {
        return this.weak;
    }

    public int hashCode() {
        return Boolean.hashCode(this.weak) + (this.etag.hashCode() * 31);
    }

    public final VersionCheckResult match(List<EntityTagVersion> list) {
        list.getClass();
        if (list.isEmpty()) {
            return VersionCheckResult.f7420OK;
        }
        if (list.contains(STAR)) {
            return VersionCheckResult.f7420OK;
        }
        Iterator<EntityTagVersion> it = list.iterator();
        while (it.hasNext()) {
            if (match(it.next())) {
                return VersionCheckResult.f7420OK;
            }
        }
        return VersionCheckResult.PRECONDITION_FAILED;
    }

    public final VersionCheckResult noneMatch(List<EntityTagVersion> list) {
        list.getClass();
        if (list.contains(STAR)) {
            return VersionCheckResult.f7420OK;
        }
        if (!list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (match((EntityTagVersion) it.next())) {
                    return VersionCheckResult.NOT_MODIFIED;
                }
            }
        }
        return VersionCheckResult.f7420OK;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("EntityTagVersion(etag=");
        sb.append(this.etag);
        sb.append(", weak=");
        return n32.m7637m(sb, this.weak, ')');
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        public final EntityTagVersion getSTAR() {
            return EntityTagVersion.STAR;
        }

        public final List<EntityTagVersion> parse(String str) {
            str.getClass();
            List<HeaderValue> headerValue = HttpHeaderValueParserKt.parseHeaderValue(str);
            ArrayList arrayList = new ArrayList(j10.m6215t0(headerValue, 10));
            for (HeaderValue headerValue2 : headerValue) {
                if (headerValue2.getQuality() != 1.0d) {
                    throw new IllegalStateException(("entity-tag quality parameter is not allowed: " + headerValue2.getQuality() + '.').toString());
                }
                if (!headerValue2.getParams().isEmpty()) {
                    throw new IllegalStateException(("entity-tag parameters are not allowed: " + headerValue2.getParams() + '.').toString());
                }
                arrayList.add(EntityTagVersion.Companion.parseSingle(headerValue2.getValue()));
            }
            return arrayList;
        }

        public final EntityTagVersion parseSingle(String str) {
            boolean z;
            str.getClass();
            if (str.equals(ProxyConfig.MATCH_ALL_SCHEMES)) {
                return getSTAR();
            }
            if (v74.m10604R0(str, "W/", false)) {
                str = o74.m7977X0(2, str);
                z = true;
            } else {
                z = false;
            }
            if (!v74.m10604R0(str, "\"", false)) {
                str = HeaderValueWithParametersKt.quote(str);
            }
            return new EntityTagVersion(str, z);
        }

        private Companion() {
        }
    }

    public final boolean match(EntityTagVersion entityTagVersion) {
        entityTagVersion.getClass();
        EntityTagVersion entityTagVersion2 = STAR;
        if (equals(entityTagVersion2) || entityTagVersion.equals(entityTagVersion2)) {
            return true;
        }
        return nz1.m7903b(this.normalized, entityTagVersion.normalized);
    }
}
