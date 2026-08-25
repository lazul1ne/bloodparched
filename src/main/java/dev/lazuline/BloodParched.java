package dev.lazuline;

import dev.lazuline.effect.ModEffects;
import dev.lazuline.enchantment.ModEnchantments;
import dev.lazuline.item.ModItemGroups;
import dev.lazuline.item.ModItems;
import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.server.command.CommandManager;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.awt.*;

import static com.mojang.brigadier.builder.LiteralArgumentBuilder.literal;

public class BloodParched implements ModInitializer {
	public static final String MOD_ID = "bloodparched";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);



	@Override
	public void onInitialize() {


		LOGGER.info("Hello Fabric world!!!");
		ModItemGroups.registerModItemGroups();
		ModItems.registerModItems();
		ModEnchantments.registerModEnchantments();
		ModEffects.registerModEffects();


		registerCommands();

	}
	// to be moved to its own class
	private void registerCommands() {
		/*CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
			dispatcher.register(CommandManager.literal("bloodparched")
					.requires(source -> source.hasPermissionLevel(3))
					.then(CommandManager.literal("vampire")*/

		//commenting this out since I cant figure out how to do the true/false thing
		/*CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
			dispatcher.register(CommandManager.literal("bloodparched")
					//.requires(source -> source.hasPermissionLevel(3))
					.executes(context -> {
						context.getSource().sendMessage(Text.of("Called command with no arguments."));

				return 1;
			}).then(CommandManager.literal("setVampire").executes(context ->{
				context.getSource().sendMessage(Text.of("run again with 'true' or 'false' to either set yourself to be a vampire, or to remove it. You currently can't modify other players."));
				//var commandUser = context.getSource().getPlayer();
				var commandUsername = context.getSource().getPlayerNames();
				// test to see if I can get the display name of the user.
				context.getSource().sendMessage(Text.of("Wait are you... " + commandUsername));

				return 1;
					} )));
		});*/
		// -----


		CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
			dispatcher.register(CommandManager.literal("bloodparched")
					.requires(source -> source.hasPermissionLevel(3))
					.executes(context -> {
						context.getSource().sendMessage(Text.of("Called command with no arguments."));

				return 1;
			}).then(CommandManager.literal("becomeVampire").executes(context ->{


				//var commandUsername = context.getSource().getPlayerNames();
				if(context.getSource().isExecutedByPlayer()){
					var player = context.getSource().getPlayer();
					//StateSaverAndLoader.getPlayerState(player).isVampire
					context.getSource().sendMessage(Text.of("placeholder."));
					//player.addExperienceLevels(1);



				} else{
					context.getSource().sendMessage(Text.of("Error when trying to run this command."));
				}

				return 1;
					} )));
		});



	}

	public static Identifier id(String path) {
		return new Identifier(MOD_ID, path);
	}
}
