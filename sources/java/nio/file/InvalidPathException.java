package java.nio.file;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public class InvalidPathException extends IllegalArgumentException {

    /* JADX INFO: renamed from: a */
    private final String f8312a;

    /* JADX INFO: renamed from: b */
    private final int f8313b;

    public InvalidPathException(String str, String str2, int i) {
        super(str2);
        if (str == null || str2 == null) {
            throw null;
        }
        if (i < -1) {
            throw new IllegalArgumentException();
        }
        this.f8312a = str;
        this.f8313b = i;
    }

    public int getIndex() {
        return this.f8313b;
    }

    public String getInput() {
        return this.f8312a;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        StringBuilder sb = new StringBuilder();
        sb.append(getReason());
        if (this.f8313b > -1) {
            sb.append(" at index ");
            sb.append(this.f8313b);
        }
        sb.append(": ");
        sb.append(this.f8312a);
        return sb.toString();
    }

    public String getReason() {
        return super.getMessage();
    }

    public InvalidPathException(String str, String str2) {
        this(str, str2, -1);
    }
}
