package com.blankj.utilcode.util;

import androidx.annotation.NonNull;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ShellUtils {
    private static final String LINE_SEP = System.getProperty("line.separator");

    public static class CommandResult {
        public String errorMsg;
        public int result;
        public String successMsg;

        public CommandResult(int i7, String str, String str2) {
            this.result = i7;
            this.successMsg = str;
            this.errorMsg = str2;
        }

        public String toString() {
            return "result: " + this.result + "\nsuccessMsg: " + this.successMsg + "\nerrorMsg: " + this.errorMsg;
        }
    }

    private ShellUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    public static CommandResult execCmd(String str, boolean z6) {
        return execCmd(new String[]{str}, z6, true);
    }

    public static Utils.Task<CommandResult> execCmdAsync(String str, boolean z6, Utils.Consumer<CommandResult> consumer) {
        return execCmdAsync(new String[]{str}, z6, true, consumer);
    }

    public static CommandResult execCmd(String str, List<String> list, boolean z6) {
        return execCmd(new String[]{str}, list == null ? null : (String[]) list.toArray(new String[0]), z6, true);
    }

    public static Utils.Task<CommandResult> execCmdAsync(List<String> list, boolean z6, Utils.Consumer<CommandResult> consumer) {
        return execCmdAsync(list == null ? null : (String[]) list.toArray(new String[0]), z6, true, consumer);
    }

    public static Utils.Task<CommandResult> execCmdAsync(String[] strArr, boolean z6, Utils.Consumer<CommandResult> consumer) {
        return execCmdAsync(strArr, z6, true, consumer);
    }

    public static Utils.Task<CommandResult> execCmdAsync(String str, boolean z6, boolean z7, Utils.Consumer<CommandResult> consumer) {
        return execCmdAsync(new String[]{str}, z6, z7, consumer);
    }

    public static CommandResult execCmd(List<String> list, boolean z6) {
        return execCmd(list == null ? null : (String[]) list.toArray(new String[0]), z6, true);
    }

    public static Utils.Task<CommandResult> execCmdAsync(List<String> list, boolean z6, boolean z7, Utils.Consumer<CommandResult> consumer) {
        return execCmdAsync(list == null ? null : (String[]) list.toArray(new String[0]), z6, z7, consumer);
    }

    public static CommandResult execCmd(List<String> list, List<String> list2, boolean z6) {
        return execCmd(list == null ? null : (String[]) list.toArray(new String[0]), list2 != null ? (String[]) list2.toArray(new String[0]) : null, z6, true);
    }

    public static Utils.Task<CommandResult> execCmdAsync(final String[] strArr, final boolean z6, final boolean z7, @NonNull Utils.Consumer<CommandResult> consumer) {
        return UtilsBridge.doAsync(new Utils.Task<CommandResult>(consumer) { // from class: com.blankj.utilcode.util.ShellUtils.1
            @Override // com.blankj.utilcode.util.ThreadUtils.Task
            public CommandResult doInBackground() {
                return ShellUtils.execCmd(strArr, z6, z7);
            }
        });
    }

    public static CommandResult execCmd(String[] strArr, boolean z6) {
        return execCmd(strArr, z6, true);
    }

    public static CommandResult execCmd(String str, boolean z6, boolean z7) {
        return execCmd(new String[]{str}, z6, z7);
    }

    public static CommandResult execCmd(String str, List<String> list, boolean z6, boolean z7) {
        return execCmd(new String[]{str}, list == null ? null : (String[]) list.toArray(new String[0]), z6, z7);
    }

    public static CommandResult execCmd(String str, String[] strArr, boolean z6, boolean z7) {
        return execCmd(new String[]{str}, strArr, z6, z7);
    }

    public static CommandResult execCmd(List<String> list, boolean z6, boolean z7) {
        return execCmd(list == null ? null : (String[]) list.toArray(new String[0]), z6, z7);
    }

    public static CommandResult execCmd(String[] strArr, boolean z6, boolean z7) {
        return execCmd(strArr, (String[]) null, z6, z7);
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
    public static CommandResult execCmd(String[] strArr, String[] strArr2, boolean z6, boolean z7) throws Throwable {
        Process processExec;
        ?? r6;
        StringBuilder sb;
        ?? r7;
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
                processExec = Runtime.getRuntime().exec(z6 ? "su" : "sh", strArr2, (File) null);
                try {
                    DataOutputStream dataOutputStream2 = new DataOutputStream(processExec.getOutputStream());
                    try {
                        try {
                            for (String str : strArr) {
                                if (str != null) {
                                    dataOutputStream2.write(str.getBytes());
                                    dataOutputStream2.writeBytes(LINE_SEP);
                                    dataOutputStream2.flush();
                                }
                            }
                            dataOutputStream2.writeBytes("exit" + LINE_SEP);
                            dataOutputStream2.flush();
                            iWaitFor = processExec.waitFor();
                            if (z7) {
                                sb3 = new StringBuilder();
                                try {
                                    sb2 = new StringBuilder();
                                    try {
                                        bufferedReader2 = new BufferedReader(new InputStreamReader(processExec.getInputStream(), "UTF-8"));
                                        try {
                                            bufferedReader3 = new BufferedReader(new InputStreamReader(processExec.getErrorStream(), "UTF-8"));
                                            try {
                                                String line = bufferedReader2.readLine();
                                                if (line != null) {
                                                    sb3.append(line);
                                                    while (true) {
                                                        String line2 = bufferedReader2.readLine();
                                                        if (line2 == null) {
                                                            break;
                                                        }
                                                        sb3.append(LINE_SEP);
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
                                                        sb2.append(LINE_SEP);
                                                        sb2.append(line4);
                                                    }
                                                }
                                                bufferedReader4 = bufferedReader2;
                                                bufferedReader = bufferedReader3;
                                            } catch (Exception e7) {
                                                e = e7;
                                                dataOutputStream = dataOutputStream2;
                                                sb = sb3;
                                                e = e;
                                                r6 = bufferedReader2;
                                                r7 = bufferedReader3;
                                                try {
                                                    e.printStackTrace();
                                                    if (dataOutputStream != null) {
                                                        try {
                                                            dataOutputStream.close();
                                                        } catch (IOException e8) {
                                                            e8.printStackTrace();
                                                        }
                                                    }
                                                    if (r6 != 0) {
                                                        try {
                                                            r6.close();
                                                        } catch (IOException e9) {
                                                            e9.printStackTrace();
                                                        }
                                                    }
                                                    if (r7 != 0) {
                                                        try {
                                                            r7.close();
                                                        } catch (IOException e10) {
                                                            e10.printStackTrace();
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
                                                        } catch (IOException e11) {
                                                            e11.printStackTrace();
                                                        }
                                                    }
                                                    if (r6 != 0) {
                                                        try {
                                                            r6.close();
                                                        } catch (IOException e12) {
                                                            e12.printStackTrace();
                                                        }
                                                    }
                                                    if (r7 != 0) {
                                                        try {
                                                            r7.close();
                                                        } catch (IOException e13) {
                                                            e13.printStackTrace();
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
                                                r6 = bufferedReader2;
                                                r7 = bufferedReader3;
                                                dataOutputStream = dataOutputStream2;
                                                if (dataOutputStream != null) {
                                                    dataOutputStream.close();
                                                }
                                                if (r6 != 0) {
                                                    r6.close();
                                                }
                                                if (r7 != 0) {
                                                    r7.close();
                                                }
                                                if (processExec != null) {
                                                    processExec.destroy();
                                                    throw th;
                                                }
                                                throw th;
                                            }
                                        } catch (Exception e14) {
                                            e = e14;
                                            bufferedReader3 = null;
                                        } catch (Throwable th3) {
                                            th = th3;
                                            r7 = 0;
                                            r6 = bufferedReader2;
                                        }
                                    } catch (Exception e15) {
                                        e = e15;
                                        bufferedReader2 = null;
                                        bufferedReader3 = null;
                                    }
                                } catch (Exception e16) {
                                    r6 = 0;
                                    r7 = 0;
                                    dataOutputStream = dataOutputStream2;
                                    sb = sb3;
                                    e = e16;
                                    sb2 = null;
                                }
                            } else {
                                sb3 = null;
                                sb2 = null;
                                bufferedReader = null;
                            }
                            try {
                                dataOutputStream2.close();
                            } catch (IOException e17) {
                                e17.printStackTrace();
                            }
                            if (bufferedReader4 != null) {
                                try {
                                    bufferedReader4.close();
                                } catch (IOException e18) {
                                    e18.printStackTrace();
                                }
                            }
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (IOException e19) {
                                    e19.printStackTrace();
                                }
                            }
                            processExec.destroy();
                        } catch (Exception e20) {
                            e = e20;
                            sb2 = null;
                            r6 = 0;
                            r7 = 0;
                            dataOutputStream = dataOutputStream2;
                            sb = null;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        r6 = 0;
                        r7 = 0;
                    }
                } catch (Exception e21) {
                    e = e21;
                    sb = null;
                    sb2 = sb;
                    StringBuilder sb4 = sb2;
                    r7 = sb4;
                    r6 = sb4;
                    e.printStackTrace();
                    if (dataOutputStream != null) {
                        dataOutputStream.close();
                    }
                    if (r6 != 0) {
                        r6.close();
                    }
                    if (r7 != 0) {
                        r7.close();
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
                    r6 = 0;
                    r7 = r6;
                    if (dataOutputStream != null) {
                        dataOutputStream.close();
                    }
                    if (r6 != 0) {
                        r6.close();
                    }
                    if (r7 != 0) {
                        r7.close();
                    }
                    if (processExec != null) {
                        processExec.destroy();
                        throw th;
                    }
                    throw th;
                }
            } catch (Exception e22) {
                e = e22;
                processExec = null;
                sb = null;
            } catch (Throwable th6) {
                th = th6;
                processExec = null;
                r6 = 0;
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
