package org.apache.ftpserver.command.impl;

import java.util.HashMap;
import java.util.Map;
import org.apache.ftpserver.command.Command;
import org.apache.ftpserver.command.CommandFactory;

/* JADX INFO: loaded from: classes8.dex */
public class DefaultCommandFactory implements CommandFactory {
    private final Map<String, Command> commandMap;

    public DefaultCommandFactory() {
        this(new HashMap());
    }

    @Override // org.apache.ftpserver.command.CommandFactory
    public Command getCommand(String str) {
        if (str == null || str.equals("")) {
            return null;
        }
        return this.commandMap.get(str.toUpperCase());
    }

    public DefaultCommandFactory(Map<String, Command> map) {
        this.commandMap = map;
    }
}
