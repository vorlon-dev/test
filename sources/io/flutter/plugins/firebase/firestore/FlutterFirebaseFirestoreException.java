package io.flutter.plugins.firebase.firestore;

import com.google.firebase.firestore.FirebaseFirestoreException;
import io.ktor.sse.ServerSentEventKt;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class FlutterFirebaseFirestoreException extends Exception {
    private static final String ERROR_ABORTED = "The operation was aborted, typically due to a concurrency issue like transaction aborts, etc.";
    private static final String ERROR_ALREADY_EXISTS = "Some document that we attempted to create already exists.";
    private static final String ERROR_CANCELLED = "The operation was cancelled (typically by the caller).";
    private static final String ERROR_DATA_LOSS = "Unrecoverable data loss or corruption.";
    private static final String ERROR_DEADLINE_EXCEEDED = "Deadline expired before operation could complete. For operations that change the state of the system, this error may be returned even if the operation has completed successfully. For example, a successful response from a server could have been delayed long enough for the deadline to expire.";
    private static final String ERROR_FAILED_PRECONDITION = "Operation was rejected because the system is not in a state required for the operation's execution. If performing a query, ensure it has been indexed via the Firebase console.";
    private static final String ERROR_INTERNAL = "Internal errors. Means some invariants expected by underlying system has been broken. If you see one of these errors, something is very broken.";
    private static final String ERROR_INVALID_ARGUMENT = "Client specified an invalid argument. Note that this differs from failed-precondition. invalid-argument indicates arguments that are problematic regardless of the state of the system (e.g., an invalid field name).";
    private static final String ERROR_NOT_FOUND = "Some requested document was not found.";
    private static final String ERROR_OUT_OF_RANGE = "Operation was attempted past the valid range.";
    private static final String ERROR_PERMISSION_DENIED = "The caller does not have permission to execute the specified operation.";
    private static final String ERROR_RESOURCE_EXHAUSTED = "Some resource has been exhausted, perhaps a per-user quota, or perhaps the entire file system is out of space.";
    private static final String ERROR_UNAUTHENTICATED = "The request does not have valid authentication credentials for the operation.";
    private static final String ERROR_UNAVAILABLE = "The service is currently unavailable. This is a most likely a transient condition and may be corrected by retrying with a backoff.";
    private static final String ERROR_UNIMPLEMENTED = "Operation is not implemented or not supported/enabled.";
    private static final String ERROR_UNKNOWN = "Operation is not implemented or not supported/enabled.";
    private final String code;
    private final String message;

    /* JADX INFO: renamed from: io.flutter.plugins.firebase.firestore.FlutterFirebaseFirestoreException$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static /* synthetic */ class C16701 {

        /* JADX INFO: renamed from: $SwitchMap$com$google$firebase$firestore$FirebaseFirestoreException$Code */
        static final /* synthetic */ int[] f7369xf2f5b1d8;

        static {
            int[] iArr = new int[FirebaseFirestoreException.Code.values().length];
            f7369xf2f5b1d8 = iArr;
            try {
                iArr[FirebaseFirestoreException.Code.ABORTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f7369xf2f5b1d8[FirebaseFirestoreException.Code.ALREADY_EXISTS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f7369xf2f5b1d8[FirebaseFirestoreException.Code.CANCELLED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f7369xf2f5b1d8[FirebaseFirestoreException.Code.DATA_LOSS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f7369xf2f5b1d8[FirebaseFirestoreException.Code.DEADLINE_EXCEEDED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f7369xf2f5b1d8[FirebaseFirestoreException.Code.FAILED_PRECONDITION.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f7369xf2f5b1d8[FirebaseFirestoreException.Code.INTERNAL.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f7369xf2f5b1d8[FirebaseFirestoreException.Code.INVALID_ARGUMENT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f7369xf2f5b1d8[FirebaseFirestoreException.Code.NOT_FOUND.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f7369xf2f5b1d8[FirebaseFirestoreException.Code.OUT_OF_RANGE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f7369xf2f5b1d8[FirebaseFirestoreException.Code.PERMISSION_DENIED.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f7369xf2f5b1d8[FirebaseFirestoreException.Code.RESOURCE_EXHAUSTED.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f7369xf2f5b1d8[FirebaseFirestoreException.Code.UNAUTHENTICATED.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f7369xf2f5b1d8[FirebaseFirestoreException.Code.UNAVAILABLE.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f7369xf2f5b1d8[FirebaseFirestoreException.Code.UNIMPLEMENTED.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f7369xf2f5b1d8[FirebaseFirestoreException.Code.UNKNOWN.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:137:0x0242  */
    public FlutterFirebaseFirestoreException(FirebaseFirestoreException firebaseFirestoreException, Throwable th) {
        String str;
        String str2;
        String str3;
        String message;
        String str4;
        super(firebaseFirestoreException != null ? firebaseFirestoreException.getMessage() : "", th);
        if (th != null && th.getMessage() != null) {
            String message2 = th.getMessage();
            str = ERROR_DATA_LOSS;
            if (message2.contains(ServerSentEventKt.COLON)) {
                Matcher matcher = Pattern.compile("([A-Z_]{3,25}):\\s(.*)").matcher(th.getMessage());
                if (matcher.find()) {
                    String strTrim = matcher.group(1).trim();
                    str2 = "data-loss";
                    String strTrim2 = matcher.group(2).trim();
                    strTrim.getClass();
                    switch (strTrim) {
                        case "DATA_LOSS":
                            message = str;
                            str3 = str2;
                            break;
                        case "INVALID_ARGUMENT":
                            message = ERROR_INVALID_ARGUMENT;
                            str3 = "invalid-argument";
                            break;
                        case "PERMISSION_DENIED":
                            message = ERROR_PERMISSION_DENIED;
                            str3 = "permission-denied";
                            break;
                        case "CANCELLED":
                            message = ERROR_CANCELLED;
                            str3 = "cancelled";
                            break;
                        case "RESOURCE_EXHAUSTED":
                            message = ERROR_RESOURCE_EXHAUSTED;
                            str3 = "resource-exhausted";
                            break;
                        case "UNAUTHENTICATED":
                            message = ERROR_UNAUTHENTICATED;
                            str3 = "unauthenticated";
                            break;
                        case "ABORTED":
                            message = ERROR_ABORTED;
                            str3 = "aborted";
                            break;
                        case "DEADLINE_EXCEEDED":
                            message = ERROR_DEADLINE_EXCEEDED;
                            str3 = "deadline-exceeded";
                            break;
                        case "UNKNOWN":
                            str3 = "unknown";
                            message = "Operation is not implemented or not supported/enabled.";
                            break;
                        case "OUT_OF_RANGE":
                            message = ERROR_OUT_OF_RANGE;
                            str3 = "out-of-range";
                            break;
                        case "FAILED_PRECONDITION":
                            message = strTrim2.contains("index") ? strTrim2 : ERROR_FAILED_PRECONDITION;
                            str3 = "failed-precondition";
                            break;
                        case "NOT_FOUND":
                            message = ERROR_NOT_FOUND;
                            str3 = "not-found";
                            break;
                        case "INTERNAL":
                            message = ERROR_INTERNAL;
                            str3 = "internal";
                            break;
                        case "UNAVAILABLE":
                            message = ERROR_UNAVAILABLE;
                            str3 = "unavailable";
                            break;
                        case "ALREADY_EXISTS":
                            message = ERROR_ALREADY_EXISTS;
                            str3 = "already-exists";
                            break;
                        case "UNIMPLEMENTED":
                            str3 = "unimplemented";
                            message = "Operation is not implemented or not supported/enabled.";
                            break;
                    }
                }
                str3 = null;
                message = null;
            }
            if (str3 != null && firebaseFirestoreException != null) {
                switch (C16701.f7369xf2f5b1d8[firebaseFirestoreException.getCode().ordinal()]) {
                    case 1:
                        message = ERROR_ABORTED;
                        str4 = "aborted";
                        break;
                    case 2:
                        message = ERROR_ALREADY_EXISTS;
                        str4 = "already-exists";
                        break;
                    case 3:
                        message = ERROR_CANCELLED;
                        str4 = "cancelled";
                        break;
                    case 4:
                        message = str;
                        str4 = str2;
                        break;
                    case 5:
                        message = ERROR_DEADLINE_EXCEEDED;
                        str4 = "deadline-exceeded";
                        break;
                    case 6:
                        message = ((firebaseFirestoreException.getMessage() == null || !firebaseFirestoreException.getMessage().contains("query requires an index")) && !firebaseFirestoreException.getMessage().contains("ensure it has been indexed")) ? ERROR_FAILED_PRECONDITION : firebaseFirestoreException.getMessage();
                        str4 = "failed-precondition";
                        break;
                    case 7:
                        message = ERROR_INTERNAL;
                        str4 = "internal";
                        break;
                    case 8:
                        message = ERROR_INVALID_ARGUMENT;
                        str4 = "invalid-argument";
                        break;
                    case 9:
                        message = ERROR_NOT_FOUND;
                        str4 = "not-found";
                        break;
                    case 10:
                        message = ERROR_OUT_OF_RANGE;
                        str4 = "out-of-range";
                        break;
                    case 11:
                        message = ERROR_PERMISSION_DENIED;
                        str4 = "permission-denied";
                        break;
                    case 12:
                        message = ERROR_RESOURCE_EXHAUSTED;
                        str4 = "resource-exhausted";
                        break;
                    case 13:
                        message = ERROR_UNAUTHENTICATED;
                        str4 = "unauthenticated";
                        break;
                    case 14:
                        message = ERROR_UNAVAILABLE;
                        str4 = "unavailable";
                        break;
                    case 15:
                        str4 = "unimplemented";
                        message = "Operation is not implemented or not supported/enabled.";
                        break;
                    case 16:
                        message = "Unknown error or an error from a different error domain.";
                        str4 = "unknown";
                        break;
                    default:
                        message = "An unknown error occurred";
                        str4 = "unknown";
                        break;
                }
            } else {
                str4 = str3;
            }
            if (firebaseFirestoreException != null && firebaseFirestoreException.getMessage() != null && !firebaseFirestoreException.getMessage().isEmpty()) {
                message = firebaseFirestoreException.getMessage();
            }
            this.code = str4;
            this.message = message;
        }
        str = ERROR_DATA_LOSS;
        str2 = "data-loss";
        str3 = null;
        message = null;
        if (str3 != null) {
            str4 = str3;
        } else {
            str4 = str3;
        }
        if (firebaseFirestoreException != null) {
            message = firebaseFirestoreException.getMessage();
        }
        this.code = str4;
        this.message = message;
    }

    public String getCode() {
        return this.code;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.message;
    }
}
