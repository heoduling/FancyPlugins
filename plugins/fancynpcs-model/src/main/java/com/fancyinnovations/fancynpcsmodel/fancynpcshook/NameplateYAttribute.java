package com.fancyinnovations.fancynpcsmodel.fancynpcshook;

import com.fancyinnovations.fancynpcsmodel.main.FancyNpcsModelPlugin;
import de.oliver.fancynpcs.api.FancyNpcsPlugin;
import de.oliver.fancynpcs.api.Npc;
import de.oliver.fancynpcs.api.NpcAttribute;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.EntityType;

import java.util.List;
import java.util.regex.Pattern;

public final class NameplateYAttribute extends NpcAttribute {
    public static final String NAME = "nameplate_y";
    private static final Pattern DECIMAL = Pattern.compile("[+-]?(?:[0-9]+(?:\\.[0-9]*)?|\\.[0-9]+)");

    public NameplateYAttribute(List<EntityType> types) {
        // custom_model already reads the saved height when it renders each viewer.
        super(NAME, List.of(), types, (npc, value) -> {});
    }

    @Override
    public boolean isValidValue(String value) {
        return valid(value);
    }

    private static boolean valid(String value) {
        return value != null && DECIMAL.matcher(value).matches() && Double.isFinite(Double.parseDouble(value));
    }

    static double offset(Npc npc) {
        for (var entry : npc.getData().getAttributes().entrySet()) {
            if (NAME.equalsIgnoreCase(entry.getKey().getName())) {
                String value = entry.getValue();
                return valid(value) ? Double.parseDouble(value) : 0;
            }
        }
        return 0;
    }

    public static void execute(FancyNpcsPlugin host, CommandSender sender, Npc npc, String value) {
        var translator = FancyNpcsModelPlugin.get().getTranslator();
        var data = npc.getData();
        // Store the host's reference, not the attribute owned by this reloadable session.
        NpcAttribute attribute = host.getAttributeManager().getAttributeByName(data.getType(), NAME);
        if (attribute == null) {
            translator.translate("command_unsupported_npc_type").withPrefix().send(sender);
            return;
        }

        String result;
        if (value.equalsIgnoreCase("get")) {
            result = "current";
        } else {
            if (value.equalsIgnoreCase("reset")) {
                data.removeAttribute(attribute);
                result = "reset";
            } else if (valid(value)) {
                data.addAttribute(attribute, value);
                result = "set";
            } else {
                translator.translate("commands.npc.nameplate_y.invalid").withPrefix().send(sender);
                return;
            }
            CustomModelAttribute.refreshNameplates(npc);
        }
        translator.translate("commands.npc.nameplate_y." + result).withPrefix()
                .replaceStripped("npc", data.getName()).replace("offset", Double.toString(offset(npc))).send(sender);
    }
}
