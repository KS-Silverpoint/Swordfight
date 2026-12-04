package zenovra.swordfight.net.other

import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback
import com.mojang.brigadier.Command
import net.minecraft.commands.Commands

object ModCommands {
    fun init() {
        CommandRegistrationCallback.EVENT.register { dispatcher, _, _ ->
            dispatcher.register(
                Commands.literal("swordfight")
                    .requires(Commands.hasPermission(Commands.LEVEL_GAMEMASTERS))
                .then(
                    Commands.literal("save").executes { context ->
                        val player = context.source.playerOrException
                        ColosseumReturn.SaveLoc(player, player.level())
                        Command.SINGLE_SUCCESS
                    }
                )
                    .then(
                        Commands.literal("back").executes { context ->
                            val player = context.source.playerOrException
                            ColosseumReturn.BackLoc(player, player.level())
                            Command.SINGLE_SUCCESS
                        }
                    )
                    .then(
                        Commands.literal("colosseum_teleport").executes { context ->
                            val source = context.source
                            source.server.commands.performPrefixedCommand(
                                source,
                                "function swordfight:colosseum_teleport"
                            )
                            Command.SINGLE_SUCCESS
                        }
                    )
                    .then(
                        Commands.literal("colosseum_setup").executes { context ->
                            val source = context.source
                            source.server.commands.performPrefixedCommand(
                                source,
                                "function swordfight:colosseum_setup"
                            )
                            Command.SINGLE_SUCCESS
                        }
                    )
            )
        }
    }
}