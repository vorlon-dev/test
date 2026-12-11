package io.flutter.plugins.videoplayer;

import java.util.List;
import java.util.Map;
import p000.ba0;
import p000.i10;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class CreationOptions {
    public static final Companion Companion = new Companion(null);
    private final Long backBufferDurationMs;
    private final PlatformVideoFormat formatHint;
    private final Map<String, String> httpHeaders;
    private final String uri;
    private final String userAgent;

    public CreationOptions(String str, PlatformVideoFormat platformVideoFormat, Map<String, String> map, String str2, Long l) {
        str.getClass();
        map.getClass();
        this.uri = str;
        this.formatHint = platformVideoFormat;
        this.httpHeaders = map;
        this.userAgent = str2;
        this.backBufferDurationMs = l;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CreationOptions copy$default(CreationOptions creationOptions, String str, PlatformVideoFormat platformVideoFormat, Map map, String str2, Long l, int i, Object obj) {
        if ((i & 1) != 0) {
            str = creationOptions.uri;
        }
        if ((i & 2) != 0) {
            platformVideoFormat = creationOptions.formatHint;
        }
        if ((i & 4) != 0) {
            map = creationOptions.httpHeaders;
        }
        if ((i & 8) != 0) {
            str2 = creationOptions.userAgent;
        }
        if ((i & 16) != 0) {
            l = creationOptions.backBufferDurationMs;
        }
        Long l2 = l;
        Map map2 = map;
        return creationOptions.copy(str, platformVideoFormat, map2, str2, l2);
    }

    public final String component1() {
        return this.uri;
    }

    public final PlatformVideoFormat component2() {
        return this.formatHint;
    }

    public final Map<String, String> component3() {
        return this.httpHeaders;
    }

    public final String component4() {
        return this.userAgent;
    }

    public final Long component5() {
        return this.backBufferDurationMs;
    }

    public final CreationOptions copy(String str, PlatformVideoFormat platformVideoFormat, Map<String, String> map, String str2, Long l) {
        str.getClass();
        map.getClass();
        return new CreationOptions(str, platformVideoFormat, map, str2, l);
    }

    public boolean equals(Object obj) {
        if (obj != null && obj.getClass().equals(CreationOptions.class)) {
            if (this == obj) {
                return true;
            }
            CreationOptions creationOptions = (CreationOptions) obj;
            MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
            if (messagesPigeonUtils.deepEquals(this.uri, creationOptions.uri) && messagesPigeonUtils.deepEquals(this.formatHint, creationOptions.formatHint) && messagesPigeonUtils.deepEquals(this.httpHeaders, creationOptions.httpHeaders) && messagesPigeonUtils.deepEquals(this.userAgent, creationOptions.userAgent) && messagesPigeonUtils.deepEquals(this.backBufferDurationMs, creationOptions.backBufferDurationMs)) {
                return true;
            }
        }
        return false;
    }

    public final Long getBackBufferDurationMs() {
        return this.backBufferDurationMs;
    }

    public final PlatformVideoFormat getFormatHint() {
        return this.formatHint;
    }

    public final Map<String, String> getHttpHeaders() {
        return this.httpHeaders;
    }

    public final String getUri() {
        return this.uri;
    }

    public final String getUserAgent() {
        return this.userAgent;
    }

    public int hashCode() {
        int iHashCode = CreationOptions.class.hashCode() * 31;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return ((((((((iHashCode + messagesPigeonUtils.deepHash(this.uri)) * 31) + messagesPigeonUtils.deepHash(this.formatHint)) * 31) + messagesPigeonUtils.deepHash(this.httpHeaders)) * 31) + messagesPigeonUtils.deepHash(this.userAgent)) * 31) + messagesPigeonUtils.deepHash(this.backBufferDurationMs);
    }

    public final List<Object> toList() {
        return i10.m4763p0(this.uri, this.formatHint, this.httpHeaders, this.userAgent, this.backBufferDurationMs);
    }

    public String toString() {
        return "CreationOptions(uri=" + this.uri + ", formatHint=" + this.formatHint + ", httpHeaders=" + this.httpHeaders + ", userAgent=" + this.userAgent + ", backBufferDurationMs=" + this.backBufferDurationMs + ")";
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        public final CreationOptions fromList(List<? extends Object> list) {
            String str = (String) ba0.m1368g(0, list);
            PlatformVideoFormat platformVideoFormat = (PlatformVideoFormat) list.get(1);
            Object obj = list.get(2);
            obj.getClass();
            return new CreationOptions(str, platformVideoFormat, (Map) obj, (String) list.get(3), (Long) list.get(4));
        }

        private Companion() {
        }
    }

    public /* synthetic */ CreationOptions(String str, PlatformVideoFormat platformVideoFormat, Map map, String str2, Long l, int i, si0 si0Var) {
        this(str, (i & 2) != 0 ? null : platformVideoFormat, map, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? null : l);
    }
}
