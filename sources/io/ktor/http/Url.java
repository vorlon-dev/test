package io.ktor.http;

import io.ktor.http.Url;
import io.ktor.utils.p007io.JvmSerializable_jvmKt;
import java.io.Serializable;
import java.util.List;
import p000.C0522cg;
import p000.bb4;
import p000.dx3;
import p000.h10;
import p000.is0;
import p000.l91;
import p000.mr0;
import p000.n32;
import p000.nz1;
import p000.o74;
import p000.r42;
import p000.sf1;
import p000.si0;
import p000.w52;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3(with = UrlSerializer.class)
public final class Url implements Serializable {
    public static final Companion Companion = new Companion(null);
    private final w52 encodedFragment$delegate;
    private final w52 encodedPassword$delegate;
    private final w52 encodedPath$delegate;
    private final w52 encodedPathAndQuery$delegate;
    private final w52 encodedQuery$delegate;
    private final w52 encodedUser$delegate;
    private final String fragment;
    private final String host;
    private final Parameters parameters;
    private final String password;
    private final List<String> pathSegments;
    private final URLProtocol protocol;
    private final URLProtocol protocolOrNull;
    private final List<String> rawSegments;
    private final w52 segments$delegate;
    private final int specifiedPort;
    private final boolean trailingQuery;
    private final String urlString;
    private final String user;

    public Url(URLProtocol uRLProtocol, String str, int i, List<String> list, Parameters parameters, String str2, String str3, String str4, boolean z, String str5) {
        str.getClass();
        list.getClass();
        parameters.getClass();
        str2.getClass();
        str5.getClass();
        this.host = str;
        this.specifiedPort = i;
        this.parameters = parameters;
        this.fragment = str2;
        this.user = str3;
        this.password = str4;
        this.trailingQuery = z;
        this.urlString = str5;
        if (i < 0 || i >= 65536) {
            C0522cg.m1951k(n32.m7629e(i, "Port must be between 0 and 65535, or 0 if not set. Provided: "));
            throw null;
        }
        this.pathSegments = list;
        this.rawSegments = list;
        final int i2 = 3;
        this.segments$delegate = new bb4(new sf1(i2, list));
        this.protocolOrNull = uRLProtocol;
        this.protocol = uRLProtocol == null ? URLProtocol.Companion.getHTTP() : uRLProtocol;
        this.encodedPath$delegate = new bb4(new is0(11, list, this));
        final int i3 = 0;
        this.encodedQuery$delegate = new bb4(new l91(this) { // from class: gp4

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ Url f6062b;

            {
                this.f6062b = this;
            }

            @Override // p000.l91
            public final Object invoke() {
                int i4 = i3;
                Url url = this.f6062b;
                switch (i4) {
                    case 0:
                        return Url.encodedQuery_delegate$lambda$4(url);
                    case 1:
                        return Url.encodedPathAndQuery_delegate$lambda$5(url);
                    case 2:
                        return Url.encodedUser_delegate$lambda$6(url);
                    case 3:
                        return Url.encodedPassword_delegate$lambda$7(url);
                    default:
                        return Url.encodedFragment_delegate$lambda$8(url);
                }
            }
        });
        final int i4 = 1;
        this.encodedPathAndQuery$delegate = new bb4(new l91(this) { // from class: gp4

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ Url f6062b;

            {
                this.f6062b = this;
            }

            @Override // p000.l91
            public final Object invoke() {
                int i5 = i4;
                Url url = this.f6062b;
                switch (i5) {
                    case 0:
                        return Url.encodedQuery_delegate$lambda$4(url);
                    case 1:
                        return Url.encodedPathAndQuery_delegate$lambda$5(url);
                    case 2:
                        return Url.encodedUser_delegate$lambda$6(url);
                    case 3:
                        return Url.encodedPassword_delegate$lambda$7(url);
                    default:
                        return Url.encodedFragment_delegate$lambda$8(url);
                }
            }
        });
        final int i5 = 2;
        this.encodedUser$delegate = new bb4(new l91(this) { // from class: gp4

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ Url f6062b;

            {
                this.f6062b = this;
            }

            @Override // p000.l91
            public final Object invoke() {
                int i6 = i5;
                Url url = this.f6062b;
                switch (i6) {
                    case 0:
                        return Url.encodedQuery_delegate$lambda$4(url);
                    case 1:
                        return Url.encodedPathAndQuery_delegate$lambda$5(url);
                    case 2:
                        return Url.encodedUser_delegate$lambda$6(url);
                    case 3:
                        return Url.encodedPassword_delegate$lambda$7(url);
                    default:
                        return Url.encodedFragment_delegate$lambda$8(url);
                }
            }
        });
        this.encodedPassword$delegate = new bb4(new l91(this) { // from class: gp4

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ Url f6062b;

            {
                this.f6062b = this;
            }

            @Override // p000.l91
            public final Object invoke() {
                int i6 = i2;
                Url url = this.f6062b;
                switch (i6) {
                    case 0:
                        return Url.encodedQuery_delegate$lambda$4(url);
                    case 1:
                        return Url.encodedPathAndQuery_delegate$lambda$5(url);
                    case 2:
                        return Url.encodedUser_delegate$lambda$6(url);
                    case 3:
                        return Url.encodedPassword_delegate$lambda$7(url);
                    default:
                        return Url.encodedFragment_delegate$lambda$8(url);
                }
            }
        });
        final int i6 = 4;
        this.encodedFragment$delegate = new bb4(new l91(this) { // from class: gp4

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ Url f6062b;

            {
                this.f6062b = this;
            }

            @Override // p000.l91
            public final Object invoke() {
                int i7 = i6;
                Url url = this.f6062b;
                switch (i7) {
                    case 0:
                        return Url.encodedQuery_delegate$lambda$4(url);
                    case 1:
                        return Url.encodedPathAndQuery_delegate$lambda$5(url);
                    case 2:
                        return Url.encodedUser_delegate$lambda$6(url);
                    case 3:
                        return Url.encodedPassword_delegate$lambda$7(url);
                    default:
                        return Url.encodedFragment_delegate$lambda$8(url);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String encodedFragment_delegate$lambda$8(Url url) {
        int iM7983d1 = o74.m7983d1(url.urlString, '#', 0, 6) + 1;
        return iM7983d1 == 0 ? "" : url.urlString.substring(iM7983d1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String encodedPassword_delegate$lambda$7(Url url) {
        String str = url.password;
        if (str == null) {
            return null;
        }
        if (str.length() == 0) {
            return "";
        }
        return url.urlString.substring(o74.m7983d1(url.urlString, ':', url.protocol.getName().length() + 3, 4) + 1, o74.m7983d1(url.urlString, '@', 0, 6));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String encodedPathAndQuery_delegate$lambda$5(Url url) {
        int iM7983d1 = o74.m7983d1(url.urlString, '/', url.protocol.getName().length() + 3, 4);
        if (iM7983d1 == -1) {
            return "";
        }
        int iM7983d2 = o74.m7983d1(url.urlString, '#', iM7983d1, 4);
        String str = url.urlString;
        return iM7983d2 == -1 ? str.substring(iM7983d1) : str.substring(iM7983d1, iM7983d2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String encodedPath_delegate$lambda$3(List list, Url url) {
        int iM7983d1;
        if (list.isEmpty() || (iM7983d1 = o74.m7983d1(url.urlString, '/', url.protocol.getName().length() + 3, 4)) == -1) {
            return "";
        }
        int iM7985f1 = o74.m7985f1(url.urlString, new char[]{'?', '#'}, iM7983d1, false);
        String str = url.urlString;
        return iM7985f1 == -1 ? str.substring(iM7983d1) : str.substring(iM7983d1, iM7985f1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String encodedQuery_delegate$lambda$4(Url url) {
        int iM7983d1 = o74.m7983d1(url.urlString, '?', 0, 6) + 1;
        if (iM7983d1 == 0) {
            return "";
        }
        int iM7983d2 = o74.m7983d1(url.urlString, '#', iM7983d1, 4);
        String str = url.urlString;
        return iM7983d2 == -1 ? str.substring(iM7983d1) : str.substring(iM7983d1, iM7983d2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String encodedUser_delegate$lambda$6(Url url) {
        String str = url.user;
        if (str == null) {
            return null;
        }
        if (str.length() == 0) {
            return "";
        }
        int length = url.protocol.getName().length() + 3;
        return url.urlString.substring(length, o74.m7985f1(url.urlString, new char[]{':', '@'}, length, false));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List segments_delegate$lambda$1(List list) {
        if (list.isEmpty()) {
            return mr0.f10746a;
        }
        return list.subList((((CharSequence) h10.m4361C0(list)).length() != 0 || list.size() <= 1) ? 0 : 1, ((CharSequence) h10.m4368J0(list)).length() == 0 ? list.size() - 1 : list.size());
    }

    private final Object writeReplace() {
        return JvmSerializable_jvmKt.JvmSerializerReplacement(UrlJvmSerializer.INSTANCE, this);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Url.class != obj.getClass()) {
            return false;
        }
        return nz1.m7903b(this.urlString, ((Url) obj).urlString);
    }

    public final String getEncodedFragment() {
        return (String) this.encodedFragment$delegate.getValue();
    }

    public final String getEncodedPassword() {
        return (String) this.encodedPassword$delegate.getValue();
    }

    public final String getEncodedPath() {
        return (String) this.encodedPath$delegate.getValue();
    }

    public final String getEncodedPathAndQuery() {
        return (String) this.encodedPathAndQuery$delegate.getValue();
    }

    public final String getEncodedQuery() {
        return (String) this.encodedQuery$delegate.getValue();
    }

    public final String getEncodedUser() {
        return (String) this.encodedUser$delegate.getValue();
    }

    public final String getFragment() {
        return this.fragment;
    }

    public final String getHost() {
        return this.host;
    }

    public final Parameters getParameters() {
        return this.parameters;
    }

    public final String getPassword() {
        return this.password;
    }

    public final List<String> getPathSegments() {
        return this.pathSegments;
    }

    public final int getPort() {
        Integer numValueOf = Integer.valueOf(this.specifiedPort);
        if (numValueOf.intValue() == 0) {
            numValueOf = null;
        }
        return numValueOf != null ? numValueOf.intValue() : this.protocol.getDefaultPort();
    }

    public final URLProtocol getProtocol() {
        return this.protocol;
    }

    public final URLProtocol getProtocolOrNull() {
        return this.protocolOrNull;
    }

    public final List<String> getRawSegments() {
        return this.rawSegments;
    }

    public final List<String> getSegments() {
        return (List) this.segments$delegate.getValue();
    }

    public final int getSpecifiedPort() {
        return this.specifiedPort;
    }

    public final boolean getTrailingQuery() {
        return this.trailingQuery;
    }

    public final String getUser() {
        return this.user;
    }

    public int hashCode() {
        return this.urlString.hashCode();
    }

    public String toString() {
        return this.urlString;
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        public final r42 serializer() {
            return UrlSerializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public static /* synthetic */ void getPathSegments$annotations() {
    }
}
