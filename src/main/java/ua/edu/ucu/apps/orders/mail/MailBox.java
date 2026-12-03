package ua.edu.ucu.apps.orders.mail;

import java.util.ArrayList;
import java.util.List;

/** Collects what has to be sent; sendAll() writes each letter with its strategy and sends it. */
public class MailBox {
    private final MailTemplates templates;
    private final MailSender sender;
    private final List<MailInfo> infos = new ArrayList<>();

    public MailBox(MailTemplates templates, MailSender sender) {
        if (templates == null || sender == null) {
            throw new IllegalArgumentException("templates and sender are required");
        }
        this.templates = templates;
        this.sender = sender;
    }

    public void addMailInfo(MailInfo info) {
        if (info == null) {
            throw new IllegalArgumentException("mail info is required");
        }
        infos.add(info);
    }

    public int size() {
        return infos.size();
    }

    /** Sends everything and empties the box. Returns how many letters were sent. */
    public int sendAll() {
        int sent = 0;
        while (!infos.isEmpty()) {
            MailInfo info = infos.get(0);
            sender.send(templates.create(info));
            infos.remove(0);
            sent++;
        }
        return sent;
    }
}
