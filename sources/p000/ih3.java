package p000;

import com.google.protobuf.MessageLite;
import com.google.protobuf.Parser;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ih3 {

    /* JADX INFO: renamed from: d */
    public static final ThreadLocal f7218d = new ThreadLocal();

    /* JADX INFO: renamed from: a */
    public final Parser f7219a;

    /* JADX INFO: renamed from: b */
    public final MessageLite f7220b;

    /* JADX INFO: renamed from: c */
    public final int f7221c;

    public ih3(MessageLite messageLite) {
        jd1.m6448t(messageLite, "defaultInstance cannot be null");
        this.f7220b = messageLite;
        this.f7219a = messageLite.getParserForType();
        this.f7221c = -1;
    }
}
