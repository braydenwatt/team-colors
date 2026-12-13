package com.example.customcolors;

import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.fabricmc.fabric.api.permission.v1.PermissionContextOwner;
import net.minecraft.resources.Identifier;
import net.minecraft.server.permissions.PermissionLevel;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import java.util.Optional;
import net.minecraft.world.scores.TeamColor;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.TeamColorArgument;
import net.minecraft.network.chat.Component;
import net.minecraft.world.scores.PlayerTeam;
import net.minecraft.world.scores.Scoreboard;
import net.minecraft.server.level.ServerPlayer;

public class CustomColors implements ModInitializer {

    public static final Identifier PERMISSION_NODE = Identifier.fromNamespaceAndPath("customcolors", "use");

    @Override
    public void onInitialize() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            dispatcher.register(Commands.literal("color")
                    .requires(source -> ((PermissionContextOwner) (Object) source).checkPermission(PERMISSION_NODE, PermissionLevel.GAMEMASTERS))

                    .executes(this::listColors)
                    .then(Commands.argument("color", TeamColorArgument.teamColor()).executes(this::executeSetColor))
                    .then(Commands.literal("set")
                            .then(Commands.argument("color", TeamColorArgument.teamColor())
                                    .executes(this::executeSetColor)
                            )
                    )
                    .then(Commands.literal("reset")
                            .executes(this::executeResetColor)
                    )
            );
        });
    }

    private int listColors(CommandContext<CommandSourceStack> context) {
        var list = Component.literal("Name colors: ");
        for (TeamColor color : TeamColor.VALUES) {
            String name = color.getSerializedName();
            list.append(Component.literal(name + " ").withColor(color.textColor())
                    .withStyle(style -> style.withClickEvent(
                            new net.minecraft.network.chat.ClickEvent.SuggestCommand("/color " + name))));
        }
        context.getSource().sendSuccess(() -> list, false);
        return 1;
    }

    private int executeSetColor(CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
        CommandSourceStack source = context.getSource();
        ServerPlayer player = source.getPlayerOrException();
        TeamColor color = TeamColorArgument.getTeamColor(context, "color");
        Scoreboard scoreboard = source.getServer().getScoreboard();

        String teamName = "dc_" + color.getSerializedName();
        PlayerTeam team = scoreboard.getPlayerTeam(teamName);

        if (team == null) {
            team = scoreboard.addPlayerTeam(teamName);
            team.setColor(Optional.of(color));
        }

        scoreboard.addPlayerToTeam(player.getScoreboardName(), team);

        source.sendSuccess(() -> Component.literal("Your name color has been set to ")
                .append(Component.literal(color.getSerializedName()).withColor(color.textColor())), false);

        return 1;
    }

    private int executeResetColor(CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
        CommandSourceStack source = context.getSource();
        ServerPlayer player = source.getPlayerOrException();
        Scoreboard scoreboard = source.getServer().getScoreboard();
        PlayerTeam currentTeam = player.getTeam();

        if (currentTeam != null && currentTeam.getName().startsWith("dc_")) {
            scoreboard.removePlayerFromTeam(player.getScoreboardName(), currentTeam);
            source.sendSuccess(() -> Component.literal("Your color has been reset."), false);
        } else {
            source.sendFailure(Component.literal("You do not have a donator color active."));
        }


        return 1;
    }
}
