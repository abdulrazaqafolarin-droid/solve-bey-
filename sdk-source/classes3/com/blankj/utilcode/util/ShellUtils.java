package com.blankj.utilcode.util;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.Key;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public final class ShellUtils {
    public static final String a = System.getProperty("line.separator");

    public static class CommandResult {
        public String errorMsg;
        public int result;
        public String successMsg;

        public CommandResult(int i, String str, String str2) {
            this.result = i;
            this.successMsg = str;
            this.errorMsg = str2;
        }

        public String toString() {
            return "result: " + this.result + "\nsuccessMsg: " + this.successMsg + "\nerrorMsg: " + this.errorMsg;
        }
    }

    public ShellUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    public static CommandResult execCmd(String str, boolean z2) {
        return execCmd(new String[]{str}, z2, true);
    }

    public static Utils.Task<CommandResult> execCmdAsync(String str, boolean z2, Utils.Consumer<CommandResult> consumer) {
        return execCmdAsync(new String[]{str}, z2, true, consumer);
    }

    public static CommandResult execCmd(String str, List<String> list, boolean z2) {
        return execCmd(new String[]{str}, list == null ? null : (String[]) list.toArray(new String[0]), z2, true);
    }

    public static Utils.Task<CommandResult> execCmdAsync(List<String> list, boolean z2, Utils.Consumer<CommandResult> consumer) {
        return execCmdAsync(list == null ? null : (String[]) list.toArray(new String[0]), z2, true, consumer);
    }

    public static Utils.Task<CommandResult> execCmdAsync(String[] strArr, boolean z2, Utils.Consumer<CommandResult> consumer) {
        return execCmdAsync(strArr, z2, true, consumer);
    }

    public static Utils.Task<CommandResult> execCmdAsync(String str, boolean z2, boolean z3, Utils.Consumer<CommandResult> consumer) {
        return execCmdAsync(new String[]{str}, z2, z3, consumer);
    }

    public static CommandResult execCmd(List<String> list, boolean z2) {
        return execCmd(list == null ? null : (String[]) list.toArray(new String[0]), z2, true);
    }

    public static Utils.Task<CommandResult> execCmdAsync(List<String> list, boolean z2, boolean z3, Utils.Consumer<CommandResult> consumer) {
        return execCmdAsync(list == null ? null : (String[]) list.toArray(new String[0]), z2, z3, consumer);
    }

    public static CommandResult execCmd(List<String> list, List<String> list2, boolean z2) {
        return execCmd(list == null ? null : (String[]) list.toArray(new String[0]), list2 != null ? (String[]) list2.toArray(new String[0]) : null, z2, true);
    }

    public static Utils.Task<CommandResult> execCmdAsync(final String[] strArr, final boolean z2, final boolean z3, @NonNull Utils.Consumer<CommandResult> consumer) {
        return UtilsBridge.v(new Utils.Task<CommandResult>(consumer) { // from class: com.blankj.utilcode.util.ShellUtils.1
            @Override // com.blankj.utilcode.util.ThreadUtils.Task
            /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
            public CommandResult doInBackground() {
                return ShellUtils.execCmd(strArr, z2, z3);
            }
        });
    }

    public static CommandResult execCmd(String[] strArr, boolean z2) {
        return execCmd(strArr, z2, true);
    }

    public static CommandResult execCmd(String str, boolean z2, boolean z3) {
        return execCmd(new String[]{str}, z2, z3);
    }

    public static CommandResult execCmd(String str, List<String> list, boolean z2, boolean z3) {
        return execCmd(new String[]{str}, list == null ? null : (String[]) list.toArray(new String[0]), z2, z3);
    }

    public static CommandResult execCmd(String str, String[] strArr, boolean z2, boolean z3) {
        return execCmd(new String[]{str}, strArr, z2, z3);
    }

    public static CommandResult execCmd(List<String> list, boolean z2, boolean z3) {
        return execCmd(list == null ? null : (String[]) list.toArray(new String[0]), z2, z3);
    }

    public static CommandResult execCmd(String[] strArr, boolean z2, boolean z3) {
        return execCmd(strArr, (String[]) null, z2, z3);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x013c  */
    /* JADX WARN: Code duplicated, block: B:105:0x0144  */
    /* JADX WARN: Code duplicated, block: B:106:0x0146  */
    /* JADX WARN: Code duplicated, block: B:109:0x014d  */
    /* JADX WARN: Code duplicated, block: B:129:0x0176  */
    /* JADX WARN: Code duplicated, block: B:135:0x0132 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:137:0x016c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:142:0x0128 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:148:0x0162 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:150:0x011e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:157:0x0158 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:172:? A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    public static CommandResult execCmd(String[] strArr, String[] strArr2, boolean z2, boolean z3) throws Throwable {
        Process processExec;
        ?? r4;
        StringBuilder sb;
        ?? r5;
        StringBuilder sb2;
        StringBuilder sb3;
        String string;
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2;
        BufferedReader bufferedReader3;
        String string2 = "";
        int iWaitFor = -1;
        if (strArr != null && strArr.length != 0) {
            DataOutputStream dataOutputStream = null;
            BufferedReader bufferedReader4 = null;
            dataOutputStream = null;
            try {
                processExec = Runtime.getRuntime().exec(z2 ? "su" : "sh", strArr2, (File) null);
                try {
                    DataOutputStream dataOutputStream2 = new DataOutputStream(processExec.getOutputStream());
                    try {
                        try {
                            for (String str : strArr) {
                                if (str != null) {
                                    dataOutputStream2.write(str.getBytes());
                                    dataOutputStream2.writeBytes(a);
                                    dataOutputStream2.flush();
                                }
                            }
                            dataOutputStream2.writeBytes("exit" + a);
                            dataOutputStream2.flush();
                            iWaitFor = processExec.waitFor();
                            if (z3) {
                                sb3 = new StringBuilder();
                                try {
                                    sb2 = new StringBuilder();
                                    try {
                                        bufferedReader2 = new BufferedReader(new InputStreamReader(processExec.getInputStream(), Key.STRING_CHARSET_NAME));
                                        try {
                                            bufferedReader3 = new BufferedReader(new InputStreamReader(processExec.getErrorStream(), Key.STRING_CHARSET_NAME));
                                            try {
                                                String line = bufferedReader2.readLine();
                                                if (line != null) {
                                                    sb3.append(line);
                                                    while (true) {
                                                        String line2 = bufferedReader2.readLine();
                                                        if (line2 == null) {
                                                            break;
                                                        }
                                                        sb3.append(a);
                                                        sb3.append(line2);
                                                    }
                                                }
                                                String line3 = bufferedReader3.readLine();
                                                if (line3 != null) {
                                                    sb2.append(line3);
                                                    while (true) {
                                                        String line4 = bufferedReader3.readLine();
                                                        if (line4 == null) {
                                                            break;
                                                        }
                                                        sb2.append(a);
                                                        sb2.append(line4);
                                                    }
                                                }
                                                bufferedReader4 = bufferedReader2;
                                                bufferedReader = bufferedReader3;
                                            } catch (Exception e) {
                                                e = e;
                                                dataOutputStream = dataOutputStream2;
                                                sb = sb3;
                                                e = e;
                                                r4 = bufferedReader2;
                                                r5 = bufferedReader3;
                                                try {
                                                    e.printStackTrace();
                                                    if (dataOutputStream != null) {
                                                        try {
                                                            dataOutputStream.close();
                                                        } catch (IOException e2) {
                                                            e2.printStackTrace();
                                                        }
                                                    }
                                                    if (r4 != 0) {
                                                        try {
                                                            r4.close();
                                                        } catch (IOException e3) {
                                                            e3.printStackTrace();
                                                        }
                                                    }
                                                    if (r5 != 0) {
                                                        try {
                                                            r5.close();
                                                        } catch (IOException e4) {
                                                            e4.printStackTrace();
                                                        }
                                                    }
                                                    if (processExec != null) {
                                                        processExec.destroy();
                                                    }
                                                    sb3 = sb;
                                                } catch (Throwable th) {
                                                    th = th;
                                                    if (dataOutputStream != null) {
                                                        try {
                                                            dataOutputStream.close();
                                                        } catch (IOException e5) {
                                                            e5.printStackTrace();
                                                        }
                                                    }
                                                    if (r4 != 0) {
                                                        try {
                                                            r4.close();
                                                        } catch (IOException e6) {
                                                            e6.printStackTrace();
                                                        }
                                                    }
                                                    if (r5 != 0) {
                                                        try {
                                                            r5.close();
                                                        } catch (IOException e7) {
                                                            e7.printStackTrace();
                                                        }
                                                    }
                                                    if (processExec != null) {
                                                        processExec.destroy();
                                                        throw th;
                                                    }
                                                    throw th;
                                                }
                                            } catch (Throwable th2) {
                                                th = th2;
                                                r4 = bufferedReader2;
                                                r5 = bufferedReader3;
                                                dataOutputStream = dataOutputStream2;
                                                if (dataOutputStream != null) {
                                                    dataOutputStream.close();
                                                }
                                                if (r4 != 0) {
                                                    r4.close();
                                                }
                                                if (r5 != 0) {
                                                    r5.close();
                                                }
                                                if (processExec != null) {
                                                    processExec.destroy();
                                                    throw th;
                                                }
                                                throw th;
                                            }
                                        } catch (Exception e8) {
                                            e = e8;
                                            bufferedReader3 = null;
                                        } catch (Throwable th3) {
                                            th = th3;
                                            r5 = 0;
                                            r4 = bufferedReader2;
                                        }
                                    } catch (Exception e9) {
                                        e = e9;
                                        bufferedReader2 = null;
                                        bufferedReader3 = null;
                                    }
                                } catch (Exception e10) {
                                    r4 = 0;
                                    r5 = 0;
                                    dataOutputStream = dataOutputStream2;
                                    sb = sb3;
                                    e = e10;
                                    sb2 = null;
                                }
                            } else {
                                sb3 = null;
                                sb2 = null;
                                bufferedReader = null;
                            }
                            try {
                                dataOutputStream2.close();
                            } catch (IOException e11) {
                                e11.printStackTrace();
                            }
                            if (bufferedReader4 != null) {
                                try {
                                    bufferedReader4.close();
                                } catch (IOException e12) {
                                    e12.printStackTrace();
                                }
                            }
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (IOException e13) {
                                    e13.printStackTrace();
                                }
                            }
                            processExec.destroy();
                        } catch (Exception e14) {
                            e = e14;
                            sb2 = null;
                            r4 = 0;
                            r5 = 0;
                            dataOutputStream = dataOutputStream2;
                            sb = null;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        r4 = 0;
                        r5 = 0;
                    }
                } catch (Exception e15) {
                    e = e15;
                    sb = null;
                    sb2 = sb;
                    StringBuilder sb4 = sb2;
                    r5 = sb4;
                    r4 = sb4;
                    e.printStackTrace();
                    if (dataOutputStream != null) {
                        dataOutputStream.close();
                    }
                    if (r4 != 0) {
                        r4.close();
                    }
                    if (r5 != 0) {
                        r5.close();
                    }
                    if (processExec != null) {
                        processExec.destroy();
                    }
                    sb3 = sb;
                    if (sb3 == null) {
                        string = "";
                    } else {
                        string = sb3.toString();
                    }
                    if (sb2 != null) {
                        string2 = sb2.toString();
                    }
                    return new CommandResult(iWaitFor, string, string2);
                } catch (Throwable th5) {
                    th = th5;
                    r4 = 0;
                    r5 = r4;
                    if (dataOutputStream != null) {
                        dataOutputStream.close();
                    }
                    if (r4 != 0) {
                        r4.close();
                    }
                    if (r5 != 0) {
                        r5.close();
                    }
                    if (processExec != null) {
                        processExec.destroy();
                        throw th;
                    }
                    throw th;
                }
            } catch (Exception e16) {
                e = e16;
                processExec = null;
                sb = null;
            } catch (Throwable th6) {
                th = th6;
                processExec = null;
                r4 = 0;
            }
            if (sb3 == null) {
                string = "";
            } else {
                string = sb3.toString();
            }
            if (sb2 != null) {
                string2 = sb2.toString();
            }
            return new CommandResult(iWaitFor, string, string2);
        }
        return new CommandResult(-1, "", "");
    }
}
