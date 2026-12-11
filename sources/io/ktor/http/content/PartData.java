package io.ktor.http.content;

import io.ktor.http.ContentDisposition;
import io.ktor.http.ContentType;
import io.ktor.http.Headers;
import io.ktor.http.HttpHeaders;
import io.ktor.http.content.PartData;
import p000.dn2;
import p000.i62;
import p000.l91;
import p000.si0;
import p000.tx3;
import p000.w52;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class PartData {
    private final w52 contentDisposition$delegate;
    private final w52 contentType$delegate;
    private final l91 dispose;
    private final Headers headers;

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class BinaryChannelItem extends PartData {
        private final l91 provider;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BinaryChannelItem(l91 l91Var, Headers headers) {
            super(new dn2(23), headers, null);
            l91Var.getClass();
            headers.getClass();
            this.provider = l91Var;
        }

        public final l91 getProvider() {
            return this.provider;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class BinaryItem extends PartData {
        private final l91 provider;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BinaryItem(l91 l91Var, l91 l91Var2, Headers headers) {
            super(l91Var2, headers, null);
            l91Var.getClass();
            l91Var2.getClass();
            headers.getClass();
            this.provider = l91Var;
        }

        public final l91 getProvider() {
            return this.provider;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class FileItem extends PartData {
        private final String originalFileName;
        private final l91 provider;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public FileItem(l91 l91Var, l91 l91Var2, Headers headers) {
            super(l91Var2, headers, 0 == true ? 1 : 0);
            l91Var.getClass();
            l91Var2.getClass();
            headers.getClass();
            this.provider = l91Var;
            ContentDisposition contentDisposition = getContentDisposition();
            this.originalFileName = contentDisposition != null ? contentDisposition.parameter(ContentDisposition.Parameters.FileName) : null;
        }

        public final String getOriginalFileName() {
            return this.originalFileName;
        }

        public final l91 getProvider() {
            return this.provider;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class FormItem extends PartData {
        private final String value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FormItem(String str, l91 l91Var, Headers headers) {
            super(l91Var, headers, null);
            str.getClass();
            l91Var.getClass();
            headers.getClass();
            this.value = str;
        }

        public final String getValue() {
            return this.value;
        }
    }

    private PartData(l91 l91Var, Headers headers) {
        this.dispose = l91Var;
        this.headers = headers;
        final int i = 0;
        l91 l91Var2 = new l91(this) { // from class: ba3

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ PartData f1409b;

            {
                this.f1409b = this;
            }

            @Override // p000.l91
            public final Object invoke() {
                int i2 = i;
                PartData partData = this.f1409b;
                switch (i2) {
                    case 0:
                        return PartData.contentDisposition_delegate$lambda$1(partData);
                    default:
                        return PartData.contentType_delegate$lambda$3(partData);
                }
            }
        };
        i62 i62Var = i62.f6986b;
        this.contentDisposition$delegate = tx3.m10190r(i62Var, l91Var2);
        final int i2 = 1;
        this.contentType$delegate = tx3.m10190r(i62Var, new l91(this) { // from class: ba3

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ PartData f1409b;

            {
                this.f1409b = this;
            }

            @Override // p000.l91
            public final Object invoke() {
                int i3 = i2;
                PartData partData = this.f1409b;
                switch (i3) {
                    case 0:
                        return PartData.contentDisposition_delegate$lambda$1(partData);
                    default:
                        return PartData.contentType_delegate$lambda$3(partData);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ContentDisposition contentDisposition_delegate$lambda$1(PartData partData) {
        String str = partData.headers.get(HttpHeaders.INSTANCE.getContentDisposition());
        if (str != null) {
            return ContentDisposition.Companion.parse(str);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ContentType contentType_delegate$lambda$3(PartData partData) {
        String str = partData.headers.get(HttpHeaders.INSTANCE.getContentType());
        if (str != null) {
            return ContentType.Companion.parse(str);
        }
        return null;
    }

    public final ContentDisposition getContentDisposition() {
        return (ContentDisposition) this.contentDisposition$delegate.getValue();
    }

    public final ContentType getContentType() {
        return (ContentType) this.contentType$delegate.getValue();
    }

    public final l91 getDispose() {
        return this.dispose;
    }

    public final Headers getHeaders() {
        return this.headers;
    }

    public final String getName() {
        ContentDisposition contentDisposition = getContentDisposition();
        if (contentDisposition != null) {
            return contentDisposition.getName();
        }
        return null;
    }

    public /* synthetic */ PartData(l91 l91Var, Headers headers, si0 si0Var) {
        this(l91Var, headers);
    }
}
