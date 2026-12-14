package org.apache.ftpserver.command;

import java.util.HashMap;
import java.util.Map;
import org.apache.ftpserver.command.impl.ABOR;
import org.apache.ftpserver.command.impl.ACCT;
import org.apache.ftpserver.command.impl.APPE;
import org.apache.ftpserver.command.impl.AUTH;
import org.apache.ftpserver.command.impl.CDUP;
import org.apache.ftpserver.command.impl.CWD;
import org.apache.ftpserver.command.impl.DELE;
import org.apache.ftpserver.command.impl.DefaultCommandFactory;
import org.apache.ftpserver.command.impl.EPRT;
import org.apache.ftpserver.command.impl.EPSV;
import org.apache.ftpserver.command.impl.FEAT;
import org.apache.ftpserver.command.impl.HELP;
import org.apache.ftpserver.command.impl.LANG;
import org.apache.ftpserver.command.impl.LIST;
import org.apache.ftpserver.command.impl.MD5;
import org.apache.ftpserver.command.impl.MDTM;
import org.apache.ftpserver.command.impl.MFMT;
import org.apache.ftpserver.command.impl.MKD;
import org.apache.ftpserver.command.impl.MLSD;
import org.apache.ftpserver.command.impl.MLST;
import org.apache.ftpserver.command.impl.MODE;
import org.apache.ftpserver.command.impl.NLST;
import org.apache.ftpserver.command.impl.NOOP;
import org.apache.ftpserver.command.impl.OPTS;
import org.apache.ftpserver.command.impl.PASS;
import org.apache.ftpserver.command.impl.PASV;
import org.apache.ftpserver.command.impl.PBSZ;
import org.apache.ftpserver.command.impl.PORT;
import org.apache.ftpserver.command.impl.PROT;
import org.apache.ftpserver.command.impl.PWD;
import org.apache.ftpserver.command.impl.QUIT;
import org.apache.ftpserver.command.impl.REIN;
import org.apache.ftpserver.command.impl.REST;
import org.apache.ftpserver.command.impl.RETR;
import org.apache.ftpserver.command.impl.RMD;
import org.apache.ftpserver.command.impl.RNFR;
import org.apache.ftpserver.command.impl.RNTO;
import org.apache.ftpserver.command.impl.SITE;
import org.apache.ftpserver.command.impl.SITE_DESCUSER;
import org.apache.ftpserver.command.impl.SITE_HELP;
import org.apache.ftpserver.command.impl.SITE_STAT;
import org.apache.ftpserver.command.impl.SITE_WHO;
import org.apache.ftpserver.command.impl.SITE_ZONE;
import org.apache.ftpserver.command.impl.SIZE;
import org.apache.ftpserver.command.impl.STAT;
import org.apache.ftpserver.command.impl.STOR;
import org.apache.ftpserver.command.impl.STOU;
import org.apache.ftpserver.command.impl.STRU;
import org.apache.ftpserver.command.impl.SYST;
import org.apache.ftpserver.command.impl.TYPE;
import org.apache.ftpserver.command.impl.USER;
import org.apache.mina.proxy.handlers.http.HttpProxyConstants;

/* JADX INFO: loaded from: classes8.dex */
public class CommandFactoryFactory {
    private static final HashMap<String, Command> DEFAULT_COMMAND_MAP;
    private Map<String, Command> commandMap = new HashMap();
    private boolean useDefaultCommands = true;

    static {
        HashMap<String, Command> map = new HashMap<>();
        DEFAULT_COMMAND_MAP = map;
        map.put("ABOR", new ABOR());
        map.put("ACCT", new ACCT());
        map.put("APPE", new APPE());
        map.put("AUTH", new AUTH());
        map.put("CDUP", new CDUP());
        map.put("CWD", new CWD());
        map.put("DELE", new DELE());
        map.put("EPRT", new EPRT());
        map.put("EPSV", new EPSV());
        map.put("FEAT", new FEAT());
        map.put("HELP", new HELP());
        map.put("LANG", new LANG());
        map.put("LIST", new LIST());
        map.put("MD5", new MD5());
        map.put("MFMT", new MFMT());
        map.put("MMD5", new MD5());
        map.put("MDTM", new MDTM());
        map.put("MLST", new MLST());
        map.put("MKD", new MKD());
        map.put("MLSD", new MLSD());
        map.put("MODE", new MODE());
        map.put("NLST", new NLST());
        map.put("NOOP", new NOOP());
        map.put("OPTS", new OPTS());
        map.put("PASS", new PASS());
        map.put("PASV", new PASV());
        map.put("PBSZ", new PBSZ());
        map.put("PORT", new PORT());
        map.put("PROT", new PROT());
        map.put(HttpProxyConstants.PWD_PROPERTY, new PWD());
        map.put("QUIT", new QUIT());
        map.put("REIN", new REIN());
        map.put("REST", new REST());
        map.put("RETR", new RETR());
        map.put("RMD", new RMD());
        map.put("RNFR", new RNFR());
        map.put("RNTO", new RNTO());
        map.put("SITE", new SITE());
        map.put("SIZE", new SIZE());
        map.put("SITE_DESCUSER", new SITE_DESCUSER());
        map.put("SITE_HELP", new SITE_HELP());
        map.put("SITE_STAT", new SITE_STAT());
        map.put("SITE_WHO", new SITE_WHO());
        map.put("SITE_ZONE", new SITE_ZONE());
        map.put("STAT", new STAT());
        map.put("STOR", new STOR());
        map.put("STOU", new STOU());
        map.put("STRU", new STRU());
        map.put("SYST", new SYST());
        map.put("TYPE", new TYPE());
        map.put(HttpProxyConstants.USER_PROPERTY, new USER());
    }

    public void addCommand(String str, Command command) {
        if (str == null) {
            throw new NullPointerException("commandName can not be null");
        }
        if (command == null) {
            throw new NullPointerException("command can not be null");
        }
        this.commandMap.put(str.toUpperCase(), command);
    }

    public CommandFactory createCommandFactory() {
        HashMap map = new HashMap();
        if (this.useDefaultCommands) {
            map.putAll(DEFAULT_COMMAND_MAP);
        }
        map.putAll(this.commandMap);
        return new DefaultCommandFactory(map);
    }

    public Map<String, Command> getCommandMap() {
        return this.commandMap;
    }

    public boolean isUseDefaultCommands() {
        return this.useDefaultCommands;
    }

    public void setCommandMap(Map<String, Command> map) {
        if (map == null) {
            throw new NullPointerException("commandMap can not be null");
        }
        this.commandMap.clear();
        for (Map.Entry<String, Command> entry : map.entrySet()) {
            this.commandMap.put(entry.getKey().toUpperCase(), entry.getValue());
        }
    }

    public void setUseDefaultCommands(boolean z6) {
        this.useDefaultCommands = z6;
    }
}
