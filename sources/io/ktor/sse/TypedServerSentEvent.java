package io.ktor.sse;

import io.ktor.utils.p007io.InternalAPI;
import p000.ba0;
import p000.n91;
import p000.nz1;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class TypedServerSentEvent<T> implements ServerSentEventMetadata<T> {
    private final String comments;
    private final T data;
    private final String event;

    /* JADX INFO: renamed from: id */
    private final String f7430id;
    private final Long retry;

    public /* synthetic */ TypedServerSentEvent(Object obj, String str, String str2, Long l, String str3, int i, si0 si0Var) {
        this((i & 1) != 0 ? null : obj, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : l, (i & 16) != 0 ? null : str3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TypedServerSentEvent copy$default(TypedServerSentEvent typedServerSentEvent, Object obj, String str, String str2, Long l, String str3, int i, Object obj2) {
        if ((i & 1) != 0) {
            obj = typedServerSentEvent.data;
        }
        if ((i & 2) != 0) {
            str = typedServerSentEvent.event;
        }
        if ((i & 4) != 0) {
            str2 = typedServerSentEvent.f7430id;
        }
        if ((i & 8) != 0) {
            l = typedServerSentEvent.retry;
        }
        if ((i & 16) != 0) {
            str3 = typedServerSentEvent.comments;
        }
        String str4 = str3;
        String str5 = str2;
        return typedServerSentEvent.copy(obj, str, str5, l, str4);
    }

    public final T component1() {
        return this.data;
    }

    public final String component2() {
        return this.event;
    }

    public final String component3() {
        return this.f7430id;
    }

    public final Long component4() {
        return this.retry;
    }

    public final String component5() {
        return this.comments;
    }

    public final TypedServerSentEvent<T> copy(T t, String str, String str2, Long l, String str3) {
        return new TypedServerSentEvent<>(t, str, str2, l, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TypedServerSentEvent)) {
            return false;
        }
        TypedServerSentEvent typedServerSentEvent = (TypedServerSentEvent) obj;
        return nz1.m7903b(this.data, typedServerSentEvent.data) && nz1.m7903b(this.event, typedServerSentEvent.event) && nz1.m7903b(this.f7430id, typedServerSentEvent.f7430id) && nz1.m7903b(this.retry, typedServerSentEvent.retry) && nz1.m7903b(this.comments, typedServerSentEvent.comments);
    }

    @Override // io.ktor.sse.ServerSentEventMetadata
    public String getComments() {
        return this.comments;
    }

    @Override // io.ktor.sse.ServerSentEventMetadata
    public T getData() {
        return this.data;
    }

    @Override // io.ktor.sse.ServerSentEventMetadata
    public String getEvent() {
        return this.event;
    }

    @Override // io.ktor.sse.ServerSentEventMetadata
    public String getId() {
        return this.f7430id;
    }

    @Override // io.ktor.sse.ServerSentEventMetadata
    public Long getRetry() {
        return this.retry;
    }

    public int hashCode() {
        T t = this.data;
        int iHashCode = (t == null ? 0 : t.hashCode()) * 31;
        String str = this.event;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f7430id;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.retry;
        int iHashCode4 = (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        String str3 = this.comments;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("TypedServerSentEvent(data=");
        sb.append(this.data);
        sb.append(", event=");
        sb.append(this.event);
        sb.append(", id=");
        sb.append(this.f7430id);
        sb.append(", retry=");
        sb.append(this.retry);
        sb.append(", comments=");
        return ba0.m1379r(sb, this.comments, ')');
    }

    public TypedServerSentEvent(T t, String str, String str2, Long l, String str3) {
        this.data = t;
        this.event = str;
        this.f7430id = str2;
        this.retry = l;
        this.comments = str3;
    }

    public TypedServerSentEvent() {
        this(null, null, null, null, null, 31, null);
    }

    @InternalAPI
    public final String toString(n91 n91Var) {
        n91Var.getClass();
        T data = getData();
        return ServerSentEventKt.eventToString(data != null ? (String) n91Var.invoke(data) : null, getEvent(), getId(), getRetry(), getComments());
    }
}
