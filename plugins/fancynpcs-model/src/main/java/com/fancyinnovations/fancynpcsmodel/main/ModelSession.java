package com.fancyinnovations.fancynpcsmodel.main;

import org.bukkit.plugin.Plugin;
import org.bukkit.command.CommandSender;

import java.util.List;

public interface ModelSession {
    Plugin host();

    void start();

    void stop(boolean restoreCarriers);

    int modelCount();

    List<String> publicNpcNames(String prefix);

    void publicNpc(CommandSender sender, String target, String mode);
}
