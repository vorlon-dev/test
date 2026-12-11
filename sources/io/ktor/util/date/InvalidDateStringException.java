package io.ktor.util.date;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class InvalidDateStringException extends IllegalStateException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InvalidDateStringException(String str, int i, String str2) {
        super("Failed to parse date string: \"" + str + "\" at index " + i + ". Pattern: \"" + str2 + '\"');
        str.getClass();
        str2.getClass();
    }
}
