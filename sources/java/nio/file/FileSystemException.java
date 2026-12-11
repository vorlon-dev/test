package java.nio.file;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public class FileSystemException extends IOException {

    /* JADX INFO: renamed from: a */
    private final String f8310a;

    /* JADX INFO: renamed from: b */
    private final String f8311b;

    public FileSystemException(String str) {
        super((String) null);
        this.f8310a = str;
        this.f8311b = null;
    }

    public String getFile() {
        return this.f8310a;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        if (this.f8310a == null && this.f8311b == null) {
            return getReason();
        }
        StringBuilder sb = new StringBuilder();
        if (this.f8310a != null) {
            sb.append(this.f8310a);
        }
        if (this.f8311b != null) {
            sb.append(" -> ");
            sb.append(this.f8311b);
        }
        if (getReason() != null) {
            sb.append(": ");
            sb.append(getReason());
        }
        return sb.toString();
    }

    public String getOtherFile() {
        return this.f8311b;
    }

    public String getReason() {
        return super.getMessage();
    }

    public FileSystemException(String str, String str2, String str3) {
        super(str3);
        this.f8310a = str;
        this.f8311b = str2;
    }
}
